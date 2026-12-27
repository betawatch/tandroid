// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class a5b extends z4b {
    public final w4b H;
    public final pi0 I;
    public float J;
    public float K;
    public float L;
    public View M;
    public boolean N;

    public a5b(w4b w4bVar, wi0 wi0Var, krd krdVar, pi0 pi0Var) {
        super(w4bVar, wi0Var, krdVar);
        this.H = w4bVar;
        this.I = pi0Var;
    }

    @Override // z4b, qf7
    public final boolean c(t7 t7Var, RectF rectF) {
        float width = this.M.getWidth() / 2.0f;
        float M = an.M(40.0f) / 2.0f;
        float height = this.N ? 0.0f : this.M.getHeight() - an.M(40.0f);
        rectF.set(width - M, height, width + M, an.M(40.0f) + height);
        return true;
    }

    @Override // z4b, qf7
    public final int getMenuExtraBelow() {
        return -an.M(46.0f);
    }

    @Override // z4b, qf7
    public final int getMenuLiftedClipTop() {
        return ((pxe) this.I.b).Q0().intValue();
    }

    @Override // z4b, qf7
    public final View getMenuLiftedView() {
        return this.M;
    }

    @Override // z4b, qf7
    public final int getMenuShiftY() {
        return an.M(46.0f);
    }

    @Override // z4b, qf7
    public final View getMenuView() {
        return null;
    }

    @Override // z4b, qf7
    public final float j(RectF rectF) {
        rectF.set(this.J, this.K, this.M.getWidth() - this.J, this.M.getHeight() - this.K);
        return this.L;
    }

    @Override // z4b, qf7
    public final boolean k() {
        return this.N;
    }

    @Override // z4b
    public final void e(View view, boolean z) {
    }
}
