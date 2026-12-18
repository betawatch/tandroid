// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f69 extends fm {
    public final /* synthetic */ ProfileActivity Z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f69(ProfileActivity profileActivity, Context context) {
        super(context);
        this.Z0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.v7;
        this.Z0.V1();
    }

    @Override // t3b
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.b6 = i;
        float n2 = profileActivity.n2() * profileActivity.N5;
        if (n2 > 0.0f) {
            i = lq2.f(n2, i, profileActivity.N0[0] ? -1 : -855638017);
        }
        int f = lq2.f(profileActivity.X5, i, profileActivity.q2(j6c.s6));
        super.setTextColor(f);
        f89 f89Var = profileActivity.b7;
        if (f89Var == null || f89Var.c == (p1 = j6c.p1(1.4f, j6c.a(-0.02f, 0.15f, f)))) {
            return;
        }
        f89Var.c = p1;
        f89Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.v7;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.C2();
        bdb bdbVar = profileActivity.W;
        if (bdbVar != null) {
            bdbVar.setTranslationX(f - profileActivity.C2());
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.v7;
        ProfileActivity profileActivity = this.Z0;
        if (profileActivity.W != null) {
            cm.M(3.0f);
            profileActivity.W.getVisibilityFactor();
        }
        bdb bdbVar = profileActivity.W;
        if (bdbVar != null) {
            bdbVar.setTranslationY(f - cm.M(7.0f));
        }
    }
}
