// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class t34 extends ne0 {
    public final /* synthetic */ u34 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t34(u34 u34Var, Context context) {
        super(context);
        this.H = u34Var;
    }

    @Override // ne0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        u34 u34Var = this.H;
        w34 w34Var = u34Var.d;
        boolean z = u34Var.c;
        if (z) {
            return;
        }
        if (!nv6.d0(w34Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || w34Var.t1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - gl.M(8.0f), gl.M(14.0f), gl.M(3.0f), w34Var.t1);
    }
}
