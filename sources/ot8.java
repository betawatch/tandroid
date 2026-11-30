// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ot8 extends lc3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public ot8(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // lc3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // lc3
    public final void N() {
        hl.d3(new hk8(this, (byte) 7));
    }

    @Override // lc3
    public final void P(ub9 ub9Var) {
        RectF rectF = ProfileActivity.Z6;
        this.G.I3();
    }

    @Override // lc3, cb9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new p18(this, (byte) 15));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
