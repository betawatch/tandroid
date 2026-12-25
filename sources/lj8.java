// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lj8 extends un9 {
    public final /* synthetic */ boolean i3;
    public final /* synthetic */ vj8 j3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public lj8(vj8 vj8Var, Context context, z6c z6cVar, int i) {
        super(context, z6cVar);
        this.j3 = vj8Var;
        this.i3 = i;
    }

    @Override // un9
    public final Integer d1(int i) {
        vj8 vj8Var = this.j3;
        if ((i < vj8Var.f0 || i >= vj8Var.g0) && (i < vj8Var.h0 || i >= vj8Var.i0)) {
            return super.d1(i);
        }
        return 0;
    }

    @Override // un9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        vj8 vj8Var = this.j3;
        bk8 bk8Var = vj8Var.I;
        if (!vj8Var.K || bk8Var == null || vj8Var.J == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(bk8Var.getLeft() + vj8Var.J.getLeft(), vj8Var.J.getTop());
        bk8Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        vj8 vj8Var = this.j3;
        vj8Var.h();
        if (vj8Var.O != null) {
            if (vj8Var.N == null || !vj8Var.b()) {
                return;
            }
            vj8Var.N.q(false);
            return;
        }
        ck8 ck8Var = vj8Var.t0;
        qfb qfbVar = this.i3 ? ck8Var.c : ck8Var.b;
        if (qfbVar == null || !vj8Var.b()) {
            return;
        }
        qfbVar.a();
    }
}
