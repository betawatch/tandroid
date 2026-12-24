// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class m94 extends yg0 {
    public final /* synthetic */ n94 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m94(n94 n94Var, Context context) {
        super(context);
        this.K = n94Var;
    }

    @Override // yg0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        n94 n94Var = this.K;
        p94 p94Var = n94Var.d;
        boolean z = n94Var.c;
        if (z) {
            return;
        }
        if (!x57.e0(p94Var.g1).y0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || p94Var.w1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - cn.M(8.0f), cn.M(14.0f), cn.M(3.0f), p94Var.w1);
    }
}
