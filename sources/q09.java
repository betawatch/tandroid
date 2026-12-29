// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class q09 extends qm {
    public final /* synthetic */ ProfileActivity Z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q09(ProfileActivity profileActivity, Context context) {
        super(context);
        this.Z0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.o7;
        this.Z0.V1();
    }

    @Override // bwa
    public final void setTextColor(int i) {
        int q1;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.V5 = i;
        int f = so2.f(profileActivity.R5, i, yle.u0(yle.s6, profileActivity.D0));
        super.setTextColor(f);
        k29 k29Var = profileActivity.U6;
        if (k29Var == null || k29Var.c == (q1 = yle.q1(1.4f, yle.a(-0.02f, 0.15f, f)))) {
            return;
        }
        k29Var.c = q1;
        k29Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.Z0;
        profileActivity.B2();
        h5b h5bVar = profileActivity.W;
        if (h5bVar != null) {
            h5bVar.setTranslationX(f - profileActivity.B2());
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.Z0;
        if (profileActivity.W != null) {
            nm.M(3.0f);
            profileActivity.W.getVisibilityFactor();
        }
        h5b h5bVar = profileActivity.W;
        if (h5bVar != null) {
            h5bVar.setTranslationY(f - nm.M(7.0f));
        }
    }
}
