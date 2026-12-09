// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ey8 extends je3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public ey8(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // je3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // je3
    public final void N() {
        bm.f3(new mk8(this, (byte) 21));
    }

    @Override // je3
    public final void P(ig9 ig9Var) {
        RectF rectF = ProfileActivity.s7;
        this.G.T3();
    }

    @Override // je3, rf9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new oe6(this, (byte) 28));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
