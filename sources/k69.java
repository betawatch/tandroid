// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k69 extends rh3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public k69(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // rh3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // rh3
    public final void N() {
        cn.g3(new uo8(this, (byte) 29));
    }

    @Override // rh3
    public final void P(vo9 vo9Var) {
        RectF rectF = ProfileActivity.o7;
        this.G.g4();
    }

    @Override // rh3, eo9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new j69(this, (byte) 0));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
