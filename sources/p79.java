// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p79 extends dn {
    public final /* synthetic */ ProfileActivity Z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p79(ProfileActivity profileActivity, Context context) {
        super(context);
        this.Z0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.o7;
        this.Z0.V1();
    }

    @Override // i5b
    public final void setTextColor(int i) {
        int q1;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.V5 = i;
        int f = gr2.f(profileActivity.R5, i, ord.u0(ord.s6, profileActivity.D0));
        super.setTextColor(f);
        n99 n99Var = profileActivity.U6;
        if (n99Var == null || n99Var.c == (q1 = ord.q1(1.4f, ord.a(-0.02f, 0.15f, f)))) {
            return;
        }
        n99Var.c = q1;
        n99Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.B2();
        seb sebVar = profileActivity.W;
        if (sebVar != null) {
            sebVar.setTranslationX(f - profileActivity.B2());
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.Z0;
        if (profileActivity.W != null) {
            an.M(3.0f);
            profileActivity.W.getVisibilityFactor();
        }
        seb sebVar = profileActivity.W;
        if (sebVar != null) {
            sebVar.setTranslationY(f - an.M(7.0f));
        }
    }
}
