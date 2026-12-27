// default package

import android.animation.ValueAnimator;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fl5 extends lh3 {
    public float F;
    public ValueAnimator G;
    public final HashSet H = new HashSet();
    public final HashSet I = new HashSet();
    public float J;
    public float K;
    public final /* synthetic */ pl5 L;

    public fl5(pl5 pl5Var) {
        this.L = pl5Var;
    }

    @Override // lh3, yo9
    public final void g() {
        super.g();
        this.I.clear();
        this.H.clear();
        this.K = Float.MAX_VALUE;
        this.L.I1.invalidate();
    }

    @Override // lh3, yo9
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
            ofFloat.addUpdateListener(new gh4(this, (byte) 19));
            this.G.addListener(new jo4(this, (byte) 9));
            this.G.setDuration(350L);
            this.G.setInterpolator(d93.f);
            this.G.start();
            pl5 pl5Var = this.L;
            pl5Var.I1.invalidate();
            pl5Var.S3.invalidate();
        }
        super.m();
    }
}
