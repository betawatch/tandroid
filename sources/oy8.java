// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oy8 extends em {
    public final /* synthetic */ ProfileActivity W0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.W0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.s7;
        this.W0.N1();
    }

    @Override // qua
    public final void setTextColor(int i) {
        int r1;
        ProfileActivity profileActivity = this.W0;
        profileActivity.Y5 = i;
        float f2 = profileActivity.f2() * profileActivity.K5;
        if (f2 > 0.0f) {
            i = vo2.f(f2, i, profileActivity.K0[0] ? -1 : -855638017);
        }
        int f = vo2.f(profileActivity.U5, i, profileActivity.i2(nwb.y6));
        super.setTextColor(f);
        p09 p09Var = profileActivity.Y6;
        if (p09Var == null || p09Var.c == (r1 = nwb.r1(1.4f, nwb.a(-0.02f, 0.15f, f)))) {
            return;
        }
        p09Var.c = r1;
        p09Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        profileActivity.u2();
        t3b t3bVar = profileActivity.T;
        if (t3bVar != null) {
            t3bVar.setTranslationX(f - profileActivity.u2());
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        if (profileActivity.T != null) {
            bm.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        t3b t3bVar = profileActivity.T;
        if (t3bVar != null) {
            t3bVar.setTranslationY(f - bm.M(7.0f));
        }
    }
}
