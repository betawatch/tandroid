// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sv8 extends rl {
    public final /* synthetic */ ProfileActivity V0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.V0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.Z6;
        this.V0.I1();
    }

    @Override // tra
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.V0;
        profileActivity.K5 = i;
        int f = lo2.f(profileActivity.G5, i, wtb.v0(wtb.y6, profileActivity.A0));
        super.setTextColor(f);
        px8 px8Var = profileActivity.F6;
        if (px8Var == null || px8Var.c == (p1 = wtb.p1(1.4f, wtb.a(-0.02f, 0.15f, f)))) {
            return;
        }
        px8Var.c = p1;
        px8Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        profileActivity.l2();
        b1b b1bVar = profileActivity.T;
        if (b1bVar != null) {
            b1bVar.setTranslationX(f - profileActivity.l2());
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        if (profileActivity.T != null) {
            ol.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        b1b b1bVar = profileActivity.T;
        if (b1bVar != null) {
            b1bVar.setTranslationY(f - ol.M(5.0f));
        }
    }
}
