// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class tva extends sva {
    public final pva H;
    public final wh0 I;
    public float J;
    public float K;
    public float L;
    public View M;
    public boolean N;

    public tva(pva pvaVar, di0 di0Var, ule uleVar, wh0 wh0Var) {
        super(pvaVar, di0Var, uleVar);
        this.H = pvaVar;
        this.I = wh0Var;
    }

    @Override // sva, y97
    public final boolean c(r7 r7Var, RectF rectF) {
        float width = this.M.getWidth() / 2.0f;
        float M = nm.M(40.0f) / 2.0f;
        float height = this.N ? 0.0f : this.M.getHeight() - nm.M(40.0f);
        rectF.set(width - M, height, width + M, nm.M(40.0f) + height);
        return true;
    }

    @Override // sva, y97
    public final int getMenuExtraBelow() {
        return -nm.M(46.0f);
    }

    @Override // sva, y97
    public final int getMenuLiftedClipTop() {
        return ((wrf) this.I.b).Q0().intValue();
    }

    @Override // sva, y97
    public final View getMenuLiftedView() {
        return this.M;
    }

    @Override // sva, y97
    public final int getMenuShiftY() {
        return nm.M(46.0f);
    }

    @Override // sva, y97
    public final View getMenuView() {
        return null;
    }

    @Override // sva, y97
    public final float j(RectF rectF) {
        rectF.set(this.J, this.K, this.M.getWidth() - this.J, this.M.getHeight() - this.K);
        return this.L;
    }

    @Override // sva, y97
    public final boolean k() {
        return this.N;
    }

    @Override // sva
    public final void e(View view, boolean z) {
    }
}
