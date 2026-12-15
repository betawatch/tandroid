// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dc8 extends ag9 {
    public final /* synthetic */ boolean g3;
    public final /* synthetic */ nc8 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public dc8(nc8 nc8Var, Context context, rxb rxbVar, int i) {
        super(context, rxbVar);
        this.h3 = nc8Var;
        this.g3 = i;
    }

    @Override // ag9
    public final Integer c1(int i) {
        nc8 nc8Var = this.h3;
        if ((i < nc8Var.c0 || i >= nc8Var.d0) && (i < nc8Var.e0 || i >= nc8Var.f0)) {
            return super.c1(i);
        }
        return 0;
    }

    @Override // ag9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        nc8 nc8Var = this.h3;
        tc8 tc8Var = nc8Var.F;
        if (!nc8Var.H || tc8Var == null || nc8Var.G == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(tc8Var.getLeft() + nc8Var.G.getLeft(), nc8Var.G.getTop());
        tc8Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // ag9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        nc8 nc8Var = this.h3;
        nc8Var.h();
        if (nc8Var.L != null) {
            if (nc8Var.K == null || !nc8Var.b()) {
                return;
            }
            nc8Var.K.q(false);
            return;
        }
        uc8 uc8Var = nc8Var.q0;
        r6b r6bVar = this.g3 ? uc8Var.c : uc8Var.b;
        if (r6bVar == null || !nc8Var.b()) {
            return;
        }
        r6bVar.a();
    }
}
