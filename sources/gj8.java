// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gj8 extends pn9 {
    public final /* synthetic */ boolean i3;
    public final /* synthetic */ qj8 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public gj8(qj8 qj8Var, Context context, bqd bqdVar, int i) {
        super(context, bqdVar);
        this.j3 = qj8Var;
        this.i3 = i;
    }

    @Override // pn9
    public final Integer d1(int i) {
        qj8 qj8Var = this.j3;
        if ((i < qj8Var.f0 || i >= qj8Var.g0) && (i < qj8Var.h0 || i >= qj8Var.i0)) {
            return super.d1(i);
        }
        return 0;
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        qj8 qj8Var = this.j3;
        wj8 wj8Var = qj8Var.I;
        if (!qj8Var.K || wj8Var == null || qj8Var.J == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(wj8Var.getLeft() + qj8Var.J.getLeft(), qj8Var.J.getTop());
        wj8Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        qj8 qj8Var = this.j3;
        qj8Var.h();
        if (qj8Var.O != null) {
            if (qj8Var.N == null || !qj8Var.b()) {
                return;
            }
            qj8Var.N.q(false);
            return;
        }
        xj8 xj8Var = qj8Var.t0;
        kfb kfbVar = this.i3 ? xj8Var.c : xj8Var.b;
        if (kfbVar == null || !qj8Var.b()) {
            return;
        }
        kfbVar.a();
    }
}
