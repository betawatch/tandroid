// default package

import android.animation.ValueAnimator;
import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class kf5 extends ve3 {
    public float F;
    public ValueAnimator G;
    public final HashSet H = new HashSet();
    public final HashSet I = new HashSet();
    public float J;
    public float K;
    public final /* synthetic */ uf5 L;

    public kf5(uf5 uf5Var) {
        this.L = uf5Var;
    }

    @Override // ve3, ng9
    public final void g() {
        super.g();
        this.I.clear();
        this.H.clear();
        this.K = Float.MAX_VALUE;
        this.L.F1.invalidate();
    }

    @Override // ve3, ng9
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
            ofFloat.addUpdateListener(new md4(this, (byte) 16));
            this.G.addListener(new px4(this, (byte) 6));
            this.G.setDuration(350L);
            this.G.setInterpolator(f73.f);
            this.G.start();
            uf5 uf5Var = this.L;
            uf5Var.F1.invalidate();
            uf5Var.P3.invalidate();
        }
        super.m();
    }
}
