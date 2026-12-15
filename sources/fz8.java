// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fz8 extends em {
    public final /* synthetic */ ProfileActivity W0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.W0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.s7;
        this.W0.O1();
    }

    @Override // sva
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.W0;
        profileActivity.Y5 = i;
        float g2 = profileActivity.g2() * profileActivity.K5;
        if (g2 > 0.0f) {
            i = hp2.f(g2, i, profileActivity.K0[0] ? -1 : -855638017);
        }
        int f = hp2.f(profileActivity.U5, i, profileActivity.j2(vxb.s6));
        super.setTextColor(f);
        h19 h19Var = profileActivity.Y6;
        if (h19Var == null || h19Var.c == (p1 = vxb.p1(1.4f, vxb.a(-0.02f, 0.15f, f)))) {
            return;
        }
        h19Var.c = p1;
        h19Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        profileActivity.v2();
        b5b b5bVar = profileActivity.T;
        if (b5bVar != null) {
            b5bVar.setTranslationX(f - profileActivity.v2());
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
        b5b b5bVar = profileActivity.T;
        if (b5bVar != null) {
            b5bVar.setTranslationY(f - bm.M(7.0f));
        }
    }
}
