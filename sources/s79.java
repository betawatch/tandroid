// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class s79 extends fn {
    public final /* synthetic */ ProfileActivity Z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s79(ProfileActivity profileActivity, Context context) {
        super(context);
        this.Z0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.o7;
        this.Z0.V1();
    }

    @Override // p5b
    public final void setTextColor(int i) {
        int q1;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.V5 = i;
        int f = or2.f(profileActivity.R5, i, l8c.u0(l8c.s6, profileActivity.D0));
        super.setTextColor(f);
        r99 r99Var = profileActivity.U6;
        if (r99Var == null || r99Var.c == (q1 = l8c.q1(1.4f, l8c.a(-0.02f, 0.15f, f)))) {
            return;
        }
        r99Var.c = q1;
        r99Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.B2();
        yeb yebVar = profileActivity.W;
        if (yebVar != null) {
            yebVar.setTranslationX(f - profileActivity.B2());
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.Z0;
        if (profileActivity.W != null) {
            cn.M(3.0f);
            profileActivity.W.getVisibilityFactor();
        }
        yeb yebVar = profileActivity.W;
        if (yebVar != null) {
            yebVar.setTranslationY(f - cn.M(7.0f));
        }
    }
}
