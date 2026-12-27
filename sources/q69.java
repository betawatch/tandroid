// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q69 extends dn {
    public final /* synthetic */ ProfileActivity Z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q69(ProfileActivity profileActivity, Context context) {
        super(context);
        this.Z0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.o7;
        this.Z0.V1();
    }

    @Override // j4b
    public final void setTextColor(int i) {
        int q1;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.V5 = i;
        int f = fr2.f(profileActivity.R5, i, fqd.u0(fqd.s6, profileActivity.D0));
        super.setTextColor(f);
        o89 o89Var = profileActivity.U6;
        if (o89Var == null || o89Var.c == (q1 = fqd.q1(1.4f, fqd.a(-0.02f, 0.15f, f)))) {
            return;
        }
        o89Var.c = q1;
        o89Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.B2();
        tdb tdbVar = profileActivity.W;
        if (tdbVar != null) {
            tdbVar.setTranslationX(f - profileActivity.B2());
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
        tdb tdbVar = profileActivity.W;
        if (tdbVar != null) {
            tdbVar.setTranslationY(f - an.M(7.0f));
        }
    }
}
