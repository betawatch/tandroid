// default package

import android.view.TextureView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class oz8 implements um8, jm0 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ oz8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // jm0
    public final int A0() {
        bva bvaVar;
        bva bvaVar2;
        jm0 a = a();
        if (a == null) {
            return 0;
        }
        ProfileActivity profileActivity = this.a;
        bvaVar = ((e) profileActivity).simpleActionBar;
        if (bvaVar == null) {
            return 0;
        }
        bvaVar2 = ((e) profileActivity).simpleActionBar;
        if (bvaVar2.A0) {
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
        return a != null ? a.K1() : cyb.u0(cyb.A8, this.a.A0);
    }

    @Override // jm0
    public final int M() {
        bva bvaVar;
        bva bvaVar2;
        jm0 a = a();
        if (a == null) {
            return 0;
        }
        ProfileActivity profileActivity = this.a;
        bvaVar = ((e) profileActivity).simpleActionBar;
        if (bvaVar == null) {
            return 0;
        }
        bvaVar2 = ((e) profileActivity).simpleActionBar;
        if (bvaVar2.A0) {
            return a.M();
        }
        return 0;
    }

    public final jm0 a() {
        bva bvaVar;
        bva bvaVar2;
        ProfileActivity profileActivity = this.a;
        bvaVar = ((e) profileActivity).simpleActionBar;
        if (bvaVar == null) {
            return null;
        }
        bvaVar2 = ((e) profileActivity).simpleActionBar;
        return bvaVar2.getMenuGlassColorProvider();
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

    @Override // um8
    public final void h(ab7 ab7Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.a.O0(true);
        wy8 wy8Var = profileActivity.O;
        if (wy8Var != null && wy8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().O0(true);
        }
        profileActivity.d1.setBackgroundColor(hp2.f(0.1f, profileActivity.f2(profileActivity.Z4.f), cyb.u0(cyb.U6, profileActivity.A0)));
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

    @Override // um8
    public final TextureView m0() {
        return null;
    }

    @Override // um8
    public final void w0(ab7 ab7Var) {
        b29 b29Var = this.a.n0;
        if (b29Var == null || !b29Var.a) {
            return;
        }
        b29Var.L.e(true, 0.0f);
        b29Var.invalidate();
    }
}
