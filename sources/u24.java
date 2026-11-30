// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class u24 extends de0 {
    public final /* synthetic */ v24 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u24(v24 v24Var, Context context) {
        super(context);
        this.H = v24Var;
    }

    @Override // de0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        v24 v24Var = this.H;
        x24 x24Var = v24Var.d;
        boolean z = v24Var.c;
        if (z) {
            return;
        }
        if (!ot6.d0(x24Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || x24Var.t1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - gl.M(8.0f), gl.M(14.0f), gl.M(3.0f), x24Var.t1);
    }
}
