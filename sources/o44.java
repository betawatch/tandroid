// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class o44 extends af0 {
    public final /* synthetic */ p44 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o44(p44 p44Var, Context context) {
        super(context);
        this.H = p44Var;
    }

    @Override // af0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        p44 p44Var = this.H;
        r44 r44Var = p44Var.d;
        boolean z = p44Var.c;
        if (z) {
            return;
        }
        if (!hw6.d0(r44Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || r44Var.t1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - ol.M(8.0f), ol.M(14.0f), ol.M(3.0f), r44Var.t1);
    }
}
