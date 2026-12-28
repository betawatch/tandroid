// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q54 extends cg0 {
    public final /* synthetic */ r54 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q54(r54 r54Var, Context context) {
        super(context);
        this.K = r54Var;
    }

    @Override // cg0, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        r54 r54Var = this.K;
        t54 t54Var = r54Var.d;
        boolean z = r54Var.c;
        if (z) {
            return;
        }
        if (!sy6.e0(t54Var.g1).y0[z ? 1 : 0].contains(Long.valueOf(((rrc) getTag()).set.id)) || t54Var.w1 == null) {
            return;
        }
        canvas.drawCircle(canvas.getWidth() - nm.M(8.0f), nm.M(14.0f), nm.M(3.0f), t54Var.w1);
    }
}
