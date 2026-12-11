// default package

import android.view.TextureView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ky8 implements rl8, jm0 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ ky8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // rl8
    public final void B(ca7 ca7Var) {
        w09 w09Var = this.a.n0;
        if (w09Var == null || !w09Var.a) {
            return;
        }
        w09Var.L.e(true, 0.0f);
        w09Var.invalidate();
    }

    @Override // jm0
    public final int F0() {
        qta qtaVar;
        qta qtaVar2;
        jm0 a = a();
        if (a == null) {
            return 0;
        }
        ProfileActivity profileActivity = this.a;
        qtaVar = ((e) profileActivity).simpleActionBar;
        if (qtaVar == null) {
            return 0;
        }
        qtaVar2 = ((e) profileActivity).simpleActionBar;
        if (qtaVar2.A0) {
            return a.F0();
        }
        return 0;
    }

    @Override // jm0
    public final int F1() {
        jm0 a = a();
        if (a != null) {
            return a.F1();
        }
        return 0;
    }

    @Override // jm0
    public final float H0() {
        jm0 a = a();
        if (a != null) {
            return a.H0();
        }
        return -1.0f;
    }

    @Override // jm0
    public final float J0() {
        jm0 a = a();
        if (a != null) {
            return a.J0();
        }
        return -1.0f;
    }

    @Override // jm0
    public final int U() {
        qta qtaVar;
        qta qtaVar2;
        jm0 a = a();
        if (a == null) {
            return 0;
        }
        ProfileActivity profileActivity = this.a;
        qtaVar = ((e) profileActivity).simpleActionBar;
        if (qtaVar == null) {
            return 0;
        }
        qtaVar2 = ((e) profileActivity).simpleActionBar;
        if (qtaVar2.A0) {
            return a.U();
        }
        return 0;
    }

    public final jm0 a() {
        qta qtaVar;
        qta qtaVar2;
        ProfileActivity profileActivity = this.a;
        qtaVar = ((e) profileActivity).simpleActionBar;
        if (qtaVar == null) {
            return null;
        }
        qtaVar2 = ((e) profileActivity).simpleActionBar;
        return qtaVar2.getMenuGlassColorProvider();
    }

    @Override // jm0
    public final int b2() {
        jm0 a = a();
        return a != null ? a.b2() : jwb.w0(jwb.G8, this.a.A0);
    }

    @Override // rl8
    public final void l(ca7 ca7Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.a.N0(true);
        sx8 sx8Var = profileActivity.O;
        if (sx8Var != null && sx8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().N0(true);
        }
        profileActivity.d1.setBackgroundColor(vo2.f(0.1f, profileActivity.f2(profileActivity.Z4.f), jwb.w0(jwb.a7, profileActivity.A0)));
    }

    @Override // jm0
    public final float r1() {
        jm0 a = a();
        if (a != null) {
            return a.r1();
        }
        return 0.0f;
    }

    @Override // jm0
    public final int s1() {
        jm0 a = a();
        if (a != null) {
            return a.s1();
        }
        return 0;
    }

    @Override // jm0
    public final int t0() {
        jm0 a = a();
        if (a != null) {
            return a.t0();
        }
        return 0;
    }

    @Override // rl8
    public final TextureView v() {
        return null;
    }
}
