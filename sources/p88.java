// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class p88 extends lc9 {
    public final /* synthetic */ boolean f3;
    public final /* synthetic */ z88 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public p88(z88 z88Var, Context context, rtb rtbVar, int i) {
        super(context, rtbVar);
        this.g3 = z88Var;
        this.f3 = i;
    }

    @Override // lc9
    public final Integer a1(int i) {
        z88 z88Var = this.g3;
        if ((i < z88Var.c0 || i >= z88Var.d0) && (i < z88Var.e0 || i >= z88Var.f0)) {
            return super.a1(i);
        }
        return 0;
    }

    @Override // lc9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        z88 z88Var = this.g3;
        f98 f98Var = z88Var.F;
        if (!z88Var.H || f98Var == null || z88Var.G == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(f98Var.getLeft() + z88Var.G.getLeft(), z88Var.G.getTop());
        f98Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        z88 z88Var = this.g3;
        z88Var.h();
        if (z88Var.L != null) {
            if (z88Var.K == null || !z88Var.b()) {
                return;
            }
            z88Var.K.o(false);
            return;
        }
        g98 g98Var = z88Var.q0;
        s2b s2bVar = this.f3 ? g98Var.c : g98Var.b;
        if (s2bVar == null || !z88Var.b()) {
            return;
        }
        s2bVar.a();
    }
}
