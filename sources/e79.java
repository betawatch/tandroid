// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class e79 extends lh3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public e79(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // lh3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // lh3
    public final void N() {
        an.h3(new vp8(this, (byte) 27));
    }

    @Override // lh3
    public final void P(pp9 pp9Var) {
        RectF rectF = ProfileActivity.o7;
        this.G.g4();
    }

    @Override // lh3, yo9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new d79(this, (byte) 0));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
