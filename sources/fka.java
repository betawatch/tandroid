// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class fka extends eka {
    public final bka H;
    public final ph0 I;
    public float J;
    public float K;
    public float L;
    public View M;
    public boolean N;

    public fka(bka bkaVar, wh0 wh0Var, ave aveVar, ph0 ph0Var) {
        super(bkaVar, wh0Var, aveVar);
        this.H = bkaVar;
        this.I = ph0Var;
    }

    @Override // eka, o37
    public final boolean c(t7 t7Var, RectF rectF) {
        float width = this.M.getWidth() / 2.0f;
        float M = pm.M(40.0f) / 2.0f;
        float height = this.N ? 0.0f : this.M.getHeight() - pm.M(40.0f);
        rectF.set(width - M, height, width + M, pm.M(40.0f) + height);
        return true;
    }

    @Override // eka, o37
    public final int getMenuExtraBelow() {
        return -pm.M(46.0f);
    }

    @Override // eka, o37
    public final int getMenuLiftedClipTop() {
        return ((szf) this.I.b).Q0().intValue();
    }

    @Override // eka, o37
    public final View getMenuLiftedView() {
        return this.M;
    }

    @Override // eka, o37
    public final int getMenuShiftY() {
        return pm.M(46.0f);
    }

    @Override // eka, o37
    public final View getMenuView() {
        return null;
    }

    @Override // eka, o37
    public final float j(RectF rectF) {
        rectF.set(this.J, this.K, this.M.getWidth() - this.J, this.M.getHeight() - this.K);
        return this.L;
    }

    @Override // eka, o37
    public final boolean k() {
        return this.N;
    }

    @Override // eka
    public final void e(View view, boolean z) {
    }
}
