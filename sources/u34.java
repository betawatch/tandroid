// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u34 extends ne0 {
    public final /* synthetic */ v34 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u34(v34 v34Var, Context context) {
        super(context);
        this.H = v34Var;
    }

    @Override // ne0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        v34 v34Var = this.H;
        x34 x34Var = v34Var.d;
        boolean z = v34Var.c;
        if (z) {
            return;
        }
        if (!ov6.d0(x34Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || x34Var.t1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - gl.M(8.0f), gl.M(14.0f), gl.M(3.0f), x34Var.t1);
    }
}
