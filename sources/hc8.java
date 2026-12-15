// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hc8 extends eg9 {
    public final /* synthetic */ boolean g3;
    public final /* synthetic */ rc8 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public hc8(rc8 rc8Var, Context context, ayb aybVar, int i) {
        super(context, aybVar);
        this.h3 = rc8Var;
        this.g3 = i;
    }

    @Override // eg9
    public final Integer c1(int i) {
        rc8 rc8Var = this.h3;
        if ((i < rc8Var.c0 || i >= rc8Var.d0) && (i < rc8Var.e0 || i >= rc8Var.f0)) {
            return super.c1(i);
        }
        return 0;
    }

    @Override // eg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        rc8 rc8Var = this.h3;
        xc8 xc8Var = rc8Var.F;
        if (!rc8Var.H || xc8Var == null || rc8Var.G == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(xc8Var.getLeft() + rc8Var.G.getLeft(), rc8Var.G.getTop());
        xc8Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // eg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        rc8 rc8Var = this.h3;
        rc8Var.h();
        if (rc8Var.L != null) {
            if (rc8Var.K == null || !rc8Var.b()) {
                return;
            }
            rc8Var.K.q(false);
            return;
        }
        yc8 yc8Var = rc8Var.q0;
        v6b v6bVar = this.g3 ? yc8Var.c : yc8Var.b;
        if (v6bVar == null || !rc8Var.b()) {
            return;
        }
        v6bVar.a();
    }
}
