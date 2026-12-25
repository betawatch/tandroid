// default package

import android.animation.ValueAnimator;
import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kl5 extends rh3 {
    public float F;
    public ValueAnimator G;
    public final HashSet H = new HashSet();
    public final HashSet I = new HashSet();
    public float J;
    public float K;
    public final /* synthetic */ ul5 L;

    public kl5(ul5 ul5Var) {
        this.L = ul5Var;
    }

    @Override // rh3, eo9
    public final void g() {
        super.g();
        this.I.clear();
        this.H.clear();
        this.K = Float.MAX_VALUE;
        this.L.I1.invalidate();
    }

    @Override // rh3, eo9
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
            ofFloat.addUpdateListener(new lh4(this, (byte) 19));
            this.G.addListener(new qo4(this, (byte) 9));
            this.G.setDuration(350L);
            this.G.setInterpolator(k93.f);
            this.G.start();
            ul5 ul5Var = this.L;
            ul5Var.I1.invalidate();
            ul5Var.S3.invalidate();
        }
        super.m();
    }
}
