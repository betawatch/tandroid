// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cv8 extends jl {
    public final /* synthetic */ ProfileActivity V0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.V0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.Z6;
        this.V0.H1();
    }

    @Override // dra
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.V0;
        profileActivity.K5 = i;
        int f = yn2.f(profileActivity.G5, i, ctb.v0(ctb.y6, profileActivity.A0));
        super.setTextColor(f);
        yw8 yw8Var = profileActivity.F6;
        if (yw8Var == null || yw8Var.c == (p1 = ctb.p1(1.4f, ctb.a(-0.02f, 0.15f, f)))) {
            return;
        }
        yw8Var.c = p1;
        yw8Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        profileActivity.k2();
        i0b i0bVar = profileActivity.T;
        if (i0bVar != null) {
            i0bVar.setTranslationX(f - profileActivity.k2());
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
        i0b i0bVar = profileActivity.T;
        if (i0bVar != null) {
            i0bVar.setTranslationY(f - gl.M(5.0f));
        }
    }
}
