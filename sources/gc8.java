// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class gc8 extends dg9 {
    public final /* synthetic */ boolean g3;
    public final /* synthetic */ qc8 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public gc8(qc8 qc8Var, Context context, yxb yxbVar, int i) {
        super(context, yxbVar);
        this.h3 = qc8Var;
        this.g3 = i;
    }

    @Override // dg9
    public final Integer c1(int i) {
        qc8 qc8Var = this.h3;
        if ((i < qc8Var.c0 || i >= qc8Var.d0) && (i < qc8Var.e0 || i >= qc8Var.f0)) {
            return super.c1(i);
        }
        return 0;
    }

    @Override // dg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        qc8 qc8Var = this.h3;
        wc8 wc8Var = qc8Var.F;
        if (!qc8Var.H || wc8Var == null || qc8Var.G == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(wc8Var.getLeft() + qc8Var.G.getLeft(), qc8Var.G.getTop());
        wc8Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        qc8 qc8Var = this.h3;
        qc8Var.h();
        if (qc8Var.L != null) {
            if (qc8Var.K == null || !qc8Var.b()) {
                return;
            }
            qc8Var.K.q(false);
            return;
        }
        xc8 xc8Var = qc8Var.q0;
        u6b u6bVar = this.g3 ? xc8Var.c : xc8Var.b;
        if (u6bVar == null || !qc8Var.b()) {
            return;
        }
        u6bVar.a();
    }
}
