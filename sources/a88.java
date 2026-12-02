// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class a88 extends ub9 {
    public final /* synthetic */ boolean f3;
    public final /* synthetic */ k88 g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a88(k88 k88Var, Context context, atb atbVar, int i) {
        super(context, atbVar);
        this.g3 = k88Var;
        this.f3 = i;
    }

    @Override // ub9
    public final Integer a1(int i) {
        k88 k88Var = this.g3;
        if ((i < k88Var.c0 || i >= k88Var.d0) && (i < k88Var.e0 || i >= k88Var.f0)) {
            return super.a1(i);
        }
        return 0;
    }

    @Override // ub9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        k88 k88Var = this.g3;
        q88 q88Var = k88Var.F;
        if (!k88Var.H || q88Var == null || k88Var.G == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(q88Var.getLeft() + k88Var.G.getLeft(), k88Var.G.getTop());
        q88Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k88 k88Var = this.g3;
        k88Var.h();
        if (k88Var.L != null) {
            if (k88Var.K == null || !k88Var.b()) {
                return;
            }
            k88Var.K.o(false);
            return;
        }
        r88 r88Var = k88Var.q0;
        a2b a2bVar = this.f3 ? r88Var.c : r88Var.b;
        if (a2bVar == null || !k88Var.b()) {
            return;
        }
        a2bVar.a();
    }
}
