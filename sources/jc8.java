// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jc8 extends gg9 {
    public final /* synthetic */ boolean g3;
    public final /* synthetic */ tc8 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public jc8(tc8 tc8Var, Context context, cyb cybVar, int i) {
        super(context, cybVar);
        this.h3 = tc8Var;
        this.g3 = i;
    }

    @Override // gg9
    public final Integer c1(int i) {
        tc8 tc8Var = this.h3;
        if ((i < tc8Var.c0 || i >= tc8Var.d0) && (i < tc8Var.e0 || i >= tc8Var.f0)) {
            return super.c1(i);
        }
        return 0;
    }

    @Override // gg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        tc8 tc8Var = this.h3;
        zc8 zc8Var = tc8Var.F;
        if (!tc8Var.H || zc8Var == null || tc8Var.G == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(zc8Var.getLeft() + tc8Var.G.getLeft(), tc8Var.G.getTop());
        zc8Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        tc8 tc8Var = this.h3;
        tc8Var.h();
        if (tc8Var.L != null) {
            if (tc8Var.K == null || !tc8Var.b()) {
                return;
            }
            tc8Var.K.q(false);
            return;
        }
        ad8 ad8Var = tc8Var.q0;
        x6b x6bVar = this.g3 ? ad8Var.c : ad8Var.b;
        if (x6bVar == null || !tc8Var.b()) {
            return;
        }
        x6bVar.a();
    }
}
