// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kz8 extends em {
    public final /* synthetic */ ProfileActivity W0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.W0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.s7;
        this.W0.O1();
    }

    @Override // wva
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.W0;
        profileActivity.Y5 = i;
        float g2 = profileActivity.g2() * profileActivity.K5;
        if (g2 > 0.0f) {
            i = hp2.f(g2, i, profileActivity.K0[0] ? -1 : -855638017);
        }
        int f = hp2.f(profileActivity.U5, i, profileActivity.j2(eyb.s6));
        super.setTextColor(f);
        l19 l19Var = profileActivity.Y6;
        if (l19Var == null || l19Var.c == (p1 = eyb.p1(1.4f, eyb.a(-0.02f, 0.15f, f)))) {
            return;
        }
        l19Var.c = p1;
        l19Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        profileActivity.v2();
        f5b f5bVar = profileActivity.T;
        if (f5bVar != null) {
            f5bVar.setTranslationX(f - profileActivity.v2());
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        if (profileActivity.T != null) {
            bm.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        f5b f5bVar = profileActivity.T;
        if (f5bVar != null) {
            f5bVar.setTranslationY(f - bm.M(7.0f));
        }
    }
}
