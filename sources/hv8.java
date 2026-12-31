// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hv8 extends ad3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public hv8(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // ad3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // ad3
    public final void N() {
        pm.h3(new ke8(this, (byte) 29));
    }

    @Override // ad3
    public final void P(rc9 rc9Var) {
        RectF rectF = ProfileActivity.o7;
        this.G.g4();
    }

    @Override // ad3, ac9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new gv8(this, (byte) 0));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
