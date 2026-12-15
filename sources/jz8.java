// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jz8 extends em {
    public final /* synthetic */ ProfileActivity W0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.W0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.s7;
        this.W0.O1();
    }

    @Override // vva
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.W0;
        profileActivity.Y5 = i;
        float g2 = profileActivity.g2() * profileActivity.K5;
        if (g2 > 0.0f) {
            i = hp2.f(g2, i, profileActivity.K0[0] ? -1 : -855638017);
        }
        int f = hp2.f(profileActivity.U5, i, profileActivity.j2(cyb.s6));
        super.setTextColor(f);
        k19 k19Var = profileActivity.Y6;
        if (k19Var == null || k19Var.c == (p1 = cyb.p1(1.4f, cyb.a(-0.02f, 0.15f, f)))) {
            return;
        }
        k19Var.c = p1;
        k19Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        profileActivity.v2();
        e5b e5bVar = profileActivity.T;
        if (e5bVar != null) {
            e5bVar.setTranslationX(f - profileActivity.v2());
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
        e5b e5bVar = profileActivity.T;
        if (e5bVar != null) {
            e5bVar.setTranslationY(f - bm.M(7.0f));
        }
    }
}
