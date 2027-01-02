// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class es8 extends wb3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public es8(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // wb3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // wb3
    public final void N() {
        pm.h3(new rb8(this, (byte) 28));
    }

    @Override // wb3
    public final void P(z89 z89Var) {
        RectF rectF = ProfileActivity.o7;
        this.G.g4();
    }

    @Override // wb3, i89
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new ds8(this, (byte) 0));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
