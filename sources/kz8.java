// default package

import android.view.TextureView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kz8 implements rm8, jm0 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ kz8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // jm0
    public final int A0() {
        yua yuaVar;
        yua yuaVar2;
        jm0 a = a();
        if (a == null) {
            return 0;
        }
        ProfileActivity profileActivity = this.a;
        yuaVar = ((e) profileActivity).simpleActionBar;
        if (yuaVar == null) {
            return 0;
        }
        yuaVar2 = ((e) profileActivity).simpleActionBar;
        if (yuaVar2.A0) {
            return a.A0();
        }
        return 0;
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
    public final float K0() {
        jm0 a = a();
        if (a != null) {
            return a.K0();
        }
        return -1.0f;
    }

    @Override // jm0
    public final int K1() {
        jm0 a = a();
        return a != null ? a.K1() : vxb.u0(vxb.A8, this.a.A0);
    }

    @Override // jm0
    public final int M() {
        yua yuaVar;
        yua yuaVar2;
        jm0 a = a();
        if (a == null) {
            return 0;
        }
        ProfileActivity profileActivity = this.a;
        yuaVar = ((e) profileActivity).simpleActionBar;
        if (yuaVar == null) {
            return 0;
        }
        yuaVar2 = ((e) profileActivity).simpleActionBar;
        if (yuaVar2.A0) {
            return a.M();
        }
        return 0;
    }

    public final jm0 a() {
        yua yuaVar;
        yua yuaVar2;
        ProfileActivity profileActivity = this.a;
        yuaVar = ((e) profileActivity).simpleActionBar;
        if (yuaVar == null) {
            return null;
        }
        yuaVar2 = ((e) profileActivity).simpleActionBar;
        return yuaVar2.getMenuGlassColorProvider();
    }

    @Override // jm0
    public final float c1() {
        jm0 a = a();
        if (a != null) {
            return a.c1();
        }
        return 0.0f;
    }

    @Override // jm0
    public final int g1() {
        jm0 a = a();
        if (a != null) {
            return a.g1();
        }
        return 0;
    }

    @Override // rm8
    public final void h(xa7 xa7Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.a.O0(true);
        sy8 sy8Var = profileActivity.O;
        if (sy8Var != null && sy8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().O0(true);
        }
        profileActivity.d1.setBackgroundColor(hp2.f(0.1f, profileActivity.f2(profileActivity.Z4.f), vxb.u0(vxb.U6, profileActivity.A0)));
    }

    @Override // jm0
    public final int h1() {
        jm0 a = a();
        if (a != null) {
            return a.h1();
        }
        return 0;
    }

    @Override // jm0
    public final int j0() {
        jm0 a = a();
        if (a != null) {
            return a.j0();
        }
        return 0;
    }

    @Override // rm8
    public final TextureView m0() {
        return null;
    }

    @Override // rm8
    public final void w0(xa7 xa7Var) {
        y19 y19Var = this.a.n0;
        if (y19Var == null || !y19Var.a) {
            return;
        }
        y19Var.L.e(true, 0.0f);
        y19Var.invalidate();
    }
}
