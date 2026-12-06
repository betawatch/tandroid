// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class t44 extends gf0 {
    public final /* synthetic */ u44 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t44(u44 u44Var, Context context) {
        super(context);
        this.H = u44Var;
    }

    @Override // gf0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        u44 u44Var = this.H;
        w44 w44Var = u44Var.d;
        boolean z = u44Var.c;
        if (z) {
            return;
        }
        if (!yw6.d0(w44Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || w44Var.t1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - ul.M(8.0f), ul.M(14.0f), ul.M(3.0f), w44Var.t1);
    }
}
