// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class l54 extends mf0 {
    public final /* synthetic */ m54 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l54(m54 m54Var, Context context) {
        super(context);
        this.H = m54Var;
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m54 m54Var = this.H;
        o54 o54Var = m54Var.d;
        boolean z = m54Var.c;
        if (z) {
            return;
        }
        if (!py6.d0(o54Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) || o54Var.t1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - bm.M(8.0f), bm.M(14.0f), bm.M(3.0f), o54Var.t1);
    }
}
