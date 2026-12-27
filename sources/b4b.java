// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class b4b extends a4b {
    public final x3b H;
    public final pi0 I;
    public float J;
    public float K;
    public float L;
    public View M;
    public boolean N;

    public b4b(x3b x3bVar, wi0 wi0Var, bqd bqdVar, pi0 pi0Var) {
        super(x3bVar, wi0Var, bqdVar);
        this.H = x3bVar;
        this.I = pi0Var;
    }

    @Override // a4b, cf7
    public final boolean c(t7 t7Var, RectF rectF) {
        float width = this.M.getWidth() / 2.0f;
        float M = an.M(40.0f) / 2.0f;
        float height = this.N ? 0.0f : this.M.getHeight() - an.M(40.0f);
        rectF.set(width - M, height, width + M, an.M(40.0f) + height);
        return true;
    }

    @Override // a4b, cf7
    public final int getMenuExtraBelow() {
        return -an.M(46.0f);
    }

    @Override // a4b, cf7
    public final int getMenuLiftedClipTop() {
        return ((bwe) this.I.b).Q0().intValue();
    }

    @Override // a4b, cf7
    public final View getMenuLiftedView() {
        return this.M;
    }

    @Override // a4b, cf7
    public final int getMenuShiftY() {
        return an.M(46.0f);
    }

    @Override // a4b, cf7
    public final View getMenuView() {
        return null;
    }

    @Override // a4b, cf7
    public final float j(RectF rectF) {
        rectF.set(this.J, this.K, this.M.getWidth() - this.J, this.M.getHeight() - this.K);
        return this.L;
    }

    @Override // a4b, cf7
    public final boolean k() {
        return this.N;
    }

    @Override // a4b
    public final void e(View view, boolean z) {
    }
}
