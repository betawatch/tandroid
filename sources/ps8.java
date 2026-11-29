// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ps8 extends hd3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public ps8(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // hd3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // hd3
    public final void N() {
        hm.c3(new aj8(this, (byte) 8));
    }

    @Override // hd3
    public final void P(xa9 xa9Var) {
        RectF rectF = ProfileActivity.e7;
        this.G.M3();
    }

    @Override // hd3, fa9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new fx7(this, (byte) 17));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
