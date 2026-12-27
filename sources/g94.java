// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g94 extends vg0 {
    public final /* synthetic */ h94 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g94(h94 h94Var, Context context) {
        super(context);
        this.K = h94Var;
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        h94 h94Var = this.K;
        j94 j94Var = h94Var.d;
        boolean z = h94Var.c;
        if (z) {
            return;
        }
        if (!q57.e0(j94Var.g1).y0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || j94Var.w1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - an.M(8.0f), an.M(14.0f), an.M(3.0f), j94Var.w1);
    }
}
