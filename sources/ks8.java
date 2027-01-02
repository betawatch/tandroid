// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ks8 extends sm {
    public final /* synthetic */ ProfileActivity Z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.Z0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.o7;
        this.Z0.V1();
    }

    @Override // nka
    public final void setTextColor(int i) {
        int q1;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.V5 = i;
        int f = im2.f(profileActivity.R5, i, eve.u0(eve.s6, profileActivity.D0));
        super.setTextColor(f);
        bu8 bu8Var = profileActivity.U6;
        if (bu8Var == null || bu8Var.c == (q1 = eve.q1(1.4f, eve.a(-0.02f, 0.15f, f)))) {
            return;
        }
        bu8Var.c = q1;
        bu8Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.B2();
        nta ntaVar = profileActivity.W;
        if (ntaVar != null) {
            ntaVar.setTranslationX(f - profileActivity.B2());
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.Z0;
        if (profileActivity.W != null) {
            pm.M(3.0f);
            profileActivity.W.getVisibilityFactor();
        }
        nta ntaVar = profileActivity.W;
        if (ntaVar != null) {
            ntaVar.setTranslationY(f - pm.M(7.0f));
        }
    }
}
