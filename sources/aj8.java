// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class aj8 extends bn9 {
    public final /* synthetic */ boolean j3;
    public final /* synthetic */ jj8 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public aj8(jj8 jj8Var, Context context, f6c f6cVar, int i) {
        super(context, f6cVar);
        this.k3 = jj8Var;
        this.j3 = i;
    }

    @Override // bn9
    public final Integer c1(int i) {
        jj8 jj8Var = this.k3;
        if ((i < jj8Var.f0 || i >= jj8Var.g0) && (i < jj8Var.h0 || i >= jj8Var.i0)) {
            return super.c1(i);
        }
        return 0;
    }

    @Override // bn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        jj8 jj8Var = this.k3;
        pj8 pj8Var = jj8Var.I;
        if (!jj8Var.K || pj8Var == null || jj8Var.J == null) {
            return;
        }
        int save = canvas.save();
        canvas.translate(pj8Var.getLeft() + jj8Var.J.getLeft(), jj8Var.J.getTop());
        pj8Var.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        jj8 jj8Var = this.k3;
        jj8Var.h();
        if (jj8Var.O != null) {
            if (jj8Var.N == null || !jj8Var.b()) {
                return;
            }
            jj8Var.N.q(false);
            return;
        }
        qj8 qj8Var = jj8Var.t0;
        reb rebVar = this.j3 ? qj8Var.c : qj8Var.b;
        if (rebVar == null || !jj8Var.b()) {
            return;
        }
        rebVar.a();
    }
}
