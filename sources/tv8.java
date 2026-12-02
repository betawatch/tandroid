// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class tv8 extends rl {
    public final /* synthetic */ ProfileActivity V0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.V0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.Z6;
        this.V0.I1();
    }

    @Override // ura
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.V0;
        profileActivity.K5 = i;
        int f = lo2.f(profileActivity.G5, i, xtb.v0(xtb.y6, profileActivity.A0));
        super.setTextColor(f);
        qx8 qx8Var = profileActivity.F6;
        if (qx8Var == null || qx8Var.c == (p1 = xtb.p1(1.4f, xtb.a(-0.02f, 0.15f, f)))) {
            return;
        }
        qx8Var.c = p1;
        qx8Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.Z6;
        ProfileActivity profileActivity = this.V0;
        profileActivity.l2();
        c1b c1bVar = profileActivity.T;
        if (c1bVar != null) {
            c1bVar.setTranslationX(f - profileActivity.l2());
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
        c1b c1bVar = profileActivity.T;
        if (c1bVar != null) {
            c1bVar.setTranslationY(f - ol.M(5.0f));
        }
    }
}
