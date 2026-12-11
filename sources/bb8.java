// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bb8 extends ye9 {
    public final /* synthetic */ boolean g3;
    public final /* synthetic */ lb8 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public bb8(lb8 lb8Var, Context context, ewb ewbVar, int i) {
        super(context, ewbVar);
        this.h3 = lb8Var;
        this.g3 = i;
    }

    @Override // ye9
    public final Integer b1(int i) {
        lb8 lb8Var = this.h3;
        if ((i < lb8Var.c0 || i >= lb8Var.d0) && (i < lb8Var.e0 || i >= lb8Var.f0)) {
            return super.b1(i);
        }
        return 0;
    }

    @Override // ye9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        lb8 lb8Var = this.h3;
        rb8 rb8Var = lb8Var.F;
        if (!lb8Var.H || rb8Var == null || lb8Var.G == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(rb8Var.getLeft() + lb8Var.G.getLeft(), lb8Var.G.getTop());
        rb8Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // ye9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        lb8 lb8Var = this.h3;
        lb8Var.h();
        if (lb8Var.L != null) {
            if (lb8Var.K == null || !lb8Var.b()) {
                return;
            }
            lb8Var.K.p(false);
            return;
        }
        sb8 sb8Var = lb8Var.q0;
        f5b f5bVar = this.g3 ? sb8Var.c : sb8Var.b;
        if (f5bVar == null || !lb8Var.b()) {
            return;
        }
        f5bVar.a();
    }
}
