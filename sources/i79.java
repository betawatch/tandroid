// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class i79 extends th3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public i79(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // th3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // th3
    public final void N() {
        cn.g3(new aq8(this, (byte) 27));
    }

    @Override // th3
    public final void P(vp9 vp9Var) {
        RectF rectF = ProfileActivity.o7;
        this.G.g4();
    }

    @Override // th3, ep9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new bm6(this, (byte) 29));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
