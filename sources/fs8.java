// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fs8 extends ic3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public fs8(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // ic3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // ic3
    public final void N() {
        gl.d3(new om8(this, (byte) 7));
    }

    @Override // ic3
    public final void P(na9 na9Var) {
        RectF rectF = ProfileActivity.Z6;
        this.G.I3();
    }

    @Override // ic3, w99
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new i08(this, (byte) 15));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
