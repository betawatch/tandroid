// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class jv8 extends yd3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public jv8(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // yd3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // yd3
    public final void N() {
        ol.d3(new rj8(this, (byte) 10));
    }

    @Override // yd3
    public final void P(pd9 pd9Var) {
        RectF rectF = ProfileActivity.Z6;
        this.G.J3();
    }

    @Override // yd3, xc9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new mt7(this, (byte) 19));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
