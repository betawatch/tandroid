// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class r09 extends qe3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public r09(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // qe3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // qe3
    public final void N() {
        bm.g3(new zm8(this, (byte) 20));
    }

    @Override // qe3
    public final void P(cj9 cj9Var) {
        RectF rectF = ProfileActivity.g7;
        this.G.W3();
    }

    @Override // qe3, li9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new hg6(this, (byte) 27));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
