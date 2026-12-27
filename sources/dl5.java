// default package

import android.animation.ValueAnimator;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dl5 extends kh3 {
    public float F;
    public ValueAnimator G;
    public final HashSet H = new HashSet();
    public final HashSet I = new HashSet();
    public float J;
    public float K;
    public final /* synthetic */ nl5 L;

    public dl5(nl5 nl5Var) {
        this.L = nl5Var;
    }

    @Override // kh3, zn9
    public final void g() {
        super.g();
        this.I.clear();
        this.H.clear();
        this.K = Float.MAX_VALUE;
        this.L.I1.invalidate();
    }

    @Override // kh3, zn9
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
            ofFloat.addUpdateListener(new fh4(this, (byte) 19));
            this.G.addListener(new io4(this, (byte) 9));
            this.G.setDuration(350L);
            this.G.setInterpolator(c93.f);
            this.G.start();
            nl5 nl5Var = this.L;
            nl5Var.I1.invalidate();
            nl5Var.S3.invalidate();
        }
        super.m();
    }
}
