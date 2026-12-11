// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fy8 extends dm {
    public final /* synthetic */ ProfileActivity W0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.W0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.s7;
        this.W0.O1();
    }

    @Override // kua
    public final void setTextColor(int i) {
        int r1;
        ProfileActivity profileActivity = this.W0;
        profileActivity.Y5 = i;
        float g2 = profileActivity.g2() * profileActivity.K5;
        if (g2 > 0.0f) {
            i = vo2.f(g2, i, profileActivity.K0[0] ? -1 : -855638017);
        }
        int f = vo2.f(profileActivity.U5, i, profileActivity.j2(jwb.y6));
        super.setTextColor(f);
        f09 f09Var = profileActivity.Y6;
        if (f09Var == null || f09Var.c == (r1 = jwb.r1(1.4f, jwb.a(-0.02f, 0.15f, f)))) {
            return;
        }
        f09Var.c = r1;
        f09Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        profileActivity.v2();
        p3b p3bVar = profileActivity.T;
        if (p3bVar != null) {
            p3bVar.setTranslationX(f - profileActivity.v2());
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        if (profileActivity.T != null) {
            am.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        p3b p3bVar = profileActivity.T;
        if (p3bVar != null) {
            p3bVar.setTranslationY(f - am.M(7.0f));
        }
    }
}
