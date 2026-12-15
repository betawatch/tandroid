// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cz8 extends ve3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public cz8(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // ve3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // ve3
    public final void N() {
        bm.f3(new il8(this, (byte) 22));
    }

    @Override // ve3
    public final void P(hh9 hh9Var) {
        RectF rectF = ProfileActivity.s7;
        this.G.U3();
    }

    @Override // ve3, qg9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new vf6(this, (byte) 27));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
