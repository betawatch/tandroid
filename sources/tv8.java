// default package

import android.content.Context;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class tv8 extends sl {
    public final /* synthetic */ ProfileActivity V0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv8(ProfileActivity profileActivity, Context context) {
        super(context);
        this.V0 = profileActivity;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        RectF rectF = ProfileActivity.a7;
        this.V0.I1();
    }

    @Override // ura
    public final void setTextColor(int i) {
        int p1;
        ProfileActivity profileActivity = this.V0;
        profileActivity.K5 = i;
        int f = mo2.f(profileActivity.G5, i, wtb.v0(wtb.y6, profileActivity.A0));
        super.setTextColor(f);
        rx8 rx8Var = profileActivity.G6;
        if (rx8Var == null || rx8Var.c == (p1 = wtb.p1(1.4f, wtb.a(-0.02f, 0.15f, f)))) {
            return;
        }
        rx8Var.c = p1;
        rx8Var.invalidateSelf();
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        super.setTranslationX(f);
        RectF rectF = ProfileActivity.a7;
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
        RectF rectF = ProfileActivity.a7;
        ProfileActivity profileActivity = this.V0;
        if (profileActivity.T != null) {
            pl.M(3.0f);
            profileActivity.T.getVisibilityFactor();
        }
        c1b c1bVar = profileActivity.T;
        if (c1bVar != null) {
            c1bVar.setTranslationY(f - pl.M(5.0f));
        }
    }
}
