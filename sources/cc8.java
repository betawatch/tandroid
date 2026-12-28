// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cc8 extends kf9 {
    public final /* synthetic */ boolean i3;
    public final /* synthetic */ mc8 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public cc8(mc8 mc8Var, Context context, wie wieVar, int i) {
        super(context, wieVar);
        this.j3 = mc8Var;
        this.i3 = i;
    }

    @Override // kf9
    public final Integer d1(int i) {
        mc8 mc8Var = this.j3;
        if ((i < mc8Var.f0 || i >= mc8Var.g0) && (i < mc8Var.h0 || i >= mc8Var.i0)) {
            return super.d1(i);
        }
        return 0;
    }

    @Override // kf9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        mc8 mc8Var = this.j3;
        tc8 tc8Var = mc8Var.I;
        if (!mc8Var.K || tc8Var == null || mc8Var.J == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(tc8Var.getLeft() + mc8Var.J.getLeft(), mc8Var.J.getTop());
        tc8Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        mc8 mc8Var = this.j3;
        mc8Var.h();
        if (mc8Var.O != null) {
            if (mc8Var.N == null || !mc8Var.b()) {
                return;
            }
            mc8Var.N.q(false);
            return;
        }
        uc8 uc8Var = mc8Var.t0;
        f5b f5bVar = this.i3 ? uc8Var.c : uc8Var.b;
        if (f5bVar == null || !mc8Var.b()) {
            return;
        }
        f5bVar.a();
    }
}
