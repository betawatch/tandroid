// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f84 extends xf0 {
    public final /* synthetic */ g84 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f84(g84 g84Var, Context context) {
        super(context);
        this.K = g84Var;
    }

    @Override // xf0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        g84 g84Var = this.K;
        i84 i84Var = g84Var.d;
        boolean z = g84Var.c;
        if (z) {
            return;
        }
        if (!l47.d0(i84Var.g1).y0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || i84Var.w1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - cm.M(8.0f), cm.M(14.0f), cm.M(3.0f), i84Var.w1);
    }
}
