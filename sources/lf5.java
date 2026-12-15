// default package

import android.animation.ValueAnimator;
import java.util.HashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lf5 extends ve3 {
    public float F;
    public ValueAnimator G;
    public final HashSet H = new HashSet();
    public final HashSet I = new HashSet();
    public float J;
    public float K;
    public final /* synthetic */ vf5 L;

    public lf5(vf5 vf5Var) {
        this.L = vf5Var;
    }

    @Override // ve3, og9
    public final void g() {
        super.g();
        this.I.clear();
        this.H.clear();
        this.K = Float.MAX_VALUE;
        this.L.F1.invalidate();
    }

    @Override // ve3, og9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.q.isEmpty();
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        if (!isEmpty || !isEmpty2 || !isEmpty3) {
            this.F = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.G = ofFloat;
            ofFloat.addUpdateListener(new nd4(this, (byte) 16));
            this.G.addListener(new qx4(this, (byte) 6));
            this.G.setDuration(350L);
            this.G.setInterpolator(f73.f);
            this.G.start();
            vf5 vf5Var = this.L;
            vf5Var.F1.invalidate();
            vf5Var.P3.invalidate();
        }
        super.m();
    }
}
