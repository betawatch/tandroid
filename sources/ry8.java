// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ry8 extends qe3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public ry8(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // qe3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // qe3
    public final void N() {
        nm.h3(new qy8(this, (byte) 0));
    }

    @Override // qe3
    public final void P(kg9 kg9Var) {
        RectF rectF = ProfileActivity.o7;
        this.G.g4();
    }

    @Override // qe3, tf9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new py8(this, (byte) 0));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
