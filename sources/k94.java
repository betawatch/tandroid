// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k94 extends yg0 {
    public final /* synthetic */ l94 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k94(l94 l94Var, Context context) {
        super(context);
        this.K = l94Var;
    }

    @Override // yg0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        l94 l94Var = this.K;
        n94 n94Var = l94Var.d;
        boolean z = l94Var.c;
        if (z) {
            return;
        }
        if (!i57.e0(n94Var.g1).y0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || n94Var.w1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - cn.M(8.0f), cn.M(14.0f), cn.M(3.0f), n94Var.w1);
    }
}
