// default package

import android.view.TextureView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pz8 implements vm8, jm0 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ pz8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // jm0
    public final int A0() {
        cva cvaVar;
        cva cvaVar2;
        jm0 a = a();
        if (a == null) {
            return 0;
        }
        ProfileActivity profileActivity = this.a;
        cvaVar = ((e) profileActivity).simpleActionBar;
        if (cvaVar == null) {
            return 0;
        }
        cvaVar2 = ((e) profileActivity).simpleActionBar;
        if (cvaVar2.A0) {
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
        return a != null ? a.K1() : eyb.u0(eyb.A8, this.a.A0);
    }

    @Override // jm0
    public final int M() {
        cva cvaVar;
        cva cvaVar2;
        jm0 a = a();
        if (a == null) {
            return 0;
        }
        ProfileActivity profileActivity = this.a;
        cvaVar = ((e) profileActivity).simpleActionBar;
        if (cvaVar == null) {
            return 0;
        }
        cvaVar2 = ((e) profileActivity).simpleActionBar;
        if (cvaVar2.A0) {
            return a.M();
        }
        return 0;
    }

    public final jm0 a() {
        cva cvaVar;
        cva cvaVar2;
        ProfileActivity profileActivity = this.a;
        cvaVar = ((e) profileActivity).simpleActionBar;
        if (cvaVar == null) {
            return null;
        }
        cvaVar2 = ((e) profileActivity).simpleActionBar;
        return cvaVar2.getMenuGlassColorProvider();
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

    @Override // vm8
    public final void h(bb7 bb7Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.a.O0(true);
        xy8 xy8Var = profileActivity.O;
        if (xy8Var != null && xy8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().O0(true);
        }
        profileActivity.d1.setBackgroundColor(hp2.f(0.1f, profileActivity.f2(profileActivity.Z4.f), eyb.u0(eyb.U6, profileActivity.A0)));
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

    @Override // vm8
    public final TextureView m0() {
        return null;
    }

    @Override // vm8
    public final void w0(bb7 bb7Var) {
        c29 c29Var = this.a.n0;
        if (c29Var == null || !c29Var.a) {
            return;
        }
        c29Var.L.e(true, 0.0f);
        c29Var.invalidate();
    }
}
