// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f94 extends vg0 {
    public final /* synthetic */ g94 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f94(g94 g94Var, Context context) {
        super(context);
        this.K = g94Var;
    }

    @Override // vg0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        g94 g94Var = this.K;
        i94 i94Var = g94Var.d;
        boolean z = g94Var.c;
        if (z) {
            return;
        }
        if (!c57.e0(i94Var.g1).y0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || i94Var.w1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - an.M(8.0f), an.M(14.0f), an.M(3.0f), i94Var.w1);
    }
}
