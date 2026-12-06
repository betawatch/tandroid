// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ix8 extends xl {
    public final /* synthetic */ ProfileActivity W0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.W0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.s7;
        this.W0.N1();
    }

    @Override // tta
    public final void setTextColor(int i) {
        int r1;
        ProfileActivity profileActivity = this.W0;
        profileActivity.Y5 = i;
        float f2 = profileActivity.f2() * profileActivity.K5;
        if (f2 > 0.0f) {
            i = qo2.f(f2, i, profileActivity.K0[0] ? -1 : -855638017);
        }
        int f = qo2.f(profileActivity.U5, i, profileActivity.i2(svb.y6));
        super.setTextColor(f);
        hz8 hz8Var = profileActivity.Y6;
        if (hz8Var == null || hz8Var.c == (r1 = svb.r1(1.4f, svb.a(-0.02f, 0.15f, f)))) {
            return;
        }
        hz8Var.c = r1;
        hz8Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        profileActivity.u2();
        y2b y2bVar = profileActivity.T;
        if (y2bVar != null) {
            y2bVar.setTranslationX(f - profileActivity.u2());
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        if (profileActivity.T != null) {
            ul.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        y2b y2bVar = profileActivity.T;
        if (y2bVar != null) {
            y2bVar.setTranslationY(f - ul.M(7.0f));
        }
    }
}
