// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class az8 extends ve3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public az8(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // ve3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // ve3
    public final void N() {
        bm.f3(new hl8(this, (byte) 21));
    }

    @Override // ve3
    public final void P(fh9 fh9Var) {
        RectF rectF = ProfileActivity.s7;
        this.G.U3();
    }

    @Override // ve3, og9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new tf6(this, (byte) 27));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
