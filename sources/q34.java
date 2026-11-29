// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class q34 extends df0 {
    public final /* synthetic */ r34 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q34(r34 r34Var, Context context) {
        super(context);
        this.H = r34Var;
    }

    @Override // df0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        r34 r34Var = this.H;
        t34 t34Var = r34Var.d;
        boolean z = r34Var.c;
        if (z) {
            return;
        }
        if (!iu6.d0(t34Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || t34Var.t1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - hm.L(8.0f), hm.L(14.0f), hm.L(3.0f), t34Var.t1);
    }
}
