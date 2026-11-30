// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p58 extends l99 {
    public final /* synthetic */ boolean f3;
    public final /* synthetic */ z58 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public p58(z58 z58Var, Context context, kqb kqbVar, int i) {
        super(context, kqbVar);
        this.g3 = z58Var;
        this.f3 = i;
    }

    @Override // l99
    public final Integer Z0(int i) {
        z58 z58Var = this.g3;
        if ((i < z58Var.c0 || i >= z58Var.d0) && (i < z58Var.e0 || i >= z58Var.f0)) {
            return super.Z0(i);
        }
        return 0;
    }

    @Override // l99, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        z58 z58Var = this.g3;
        f68 f68Var = z58Var.F;
        if (!z58Var.H || f68Var == null || z58Var.G == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(f68Var.getLeft() + z58Var.G.getLeft(), z58Var.G.getTop());
        f68Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        z58 z58Var = this.g3;
        z58Var.h();
        if (z58Var.L != null) {
            if (z58Var.K == null || !z58Var.b()) {
                return;
            }
            z58Var.K.o(false);
            return;
        }
        g68 g68Var = z58Var.q0;
        nza nzaVar = this.f3 ? g68Var.c : g68Var.b;
        if (nzaVar == null || !z58Var.b()) {
            return;
        }
        nzaVar.a();
    }
}
