// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class dv8 extends jl {
    public final /* synthetic */ ProfileActivity V0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.V0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.Z6;
        this.V0.I1();
    }

    @Override // era
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.V0;
        profileActivity.K5 = i;
        int f = yn2.f(profileActivity.G5, i, etb.v0(etb.y6, profileActivity.A0));
        super.setTextColor(f);
        zw8 zw8Var = profileActivity.F6;
        if (zw8Var == null || zw8Var.c == (p1 = etb.p1(1.4f, etb.a(-0.02f, 0.15f, f)))) {
            return;
        }
        zw8Var.c = p1;
        zw8Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        profileActivity.l2();
        j0b j0bVar = profileActivity.T;
        if (j0bVar != null) {
            j0bVar.setTranslationX(f - profileActivity.l2());
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        if (profileActivity.T != null) {
            gl.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        j0b j0bVar = profileActivity.T;
        if (j0bVar != null) {
            j0bVar.setTranslationY(f - gl.M(5.0f));
        }
    }
}
