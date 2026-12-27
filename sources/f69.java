// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f69 extends kh3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public f69(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // kh3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // kh3
    public final void N() {
        an.h3(new vo8(this, (byte) 27));
    }

    @Override // kh3
    public final void P(qo9 qo9Var) {
        RectF rectF = ProfileActivity.o7;
        this.G.g4();
    }

    @Override // kh3, zn9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new e69(this, (byte) 0));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
