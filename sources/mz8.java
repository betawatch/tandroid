// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mz8 extends em {
    public final /* synthetic */ ProfileActivity W0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.W0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.s7;
        this.W0.O1();
    }

    @Override // yva
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.W0;
        profileActivity.Y5 = i;
        float g2 = profileActivity.g2() * profileActivity.K5;
        if (g2 > 0.0f) {
            i = hp2.f(g2, i, profileActivity.K0[0] ? -1 : -855638017);
        }
        int f = hp2.f(profileActivity.U5, i, profileActivity.j2(gyb.s6));
        super.setTextColor(f);
        n19 n19Var = profileActivity.Y6;
        if (n19Var == null || n19Var.c == (p1 = gyb.p1(1.4f, gyb.a(-0.02f, 0.15f, f)))) {
            return;
        }
        n19Var.c = p1;
        n19Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.s7;
        ProfileActivity profileActivity = this.W0;
        profileActivity.v2();
        h5b h5bVar = profileActivity.T;
        if (h5bVar != null) {
            h5bVar.setTranslationX(f - profileActivity.v2());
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
        h5b h5bVar = profileActivity.T;
        if (h5bVar != null) {
            h5bVar.setTranslationY(f - bm.M(7.0f));
        }
    }
}
