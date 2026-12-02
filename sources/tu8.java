// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class tu8 extends fd3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public tu8(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // fd3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // fd3
    public final void N() {
        gl.d3(new bj8(this, (byte) 11));
    }

    @Override // fd3
    public final void P(zc9 zc9Var) {
        RectF rectF = ProfileActivity.Z6;
        this.G.J3();
    }

    @Override // fd3, hc9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new ws7(this, (byte) 19));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
