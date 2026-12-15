// default package

import android.view.TextureView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rz8 implements xm8, jm0 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ rz8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // jm0
    public final int A0() {
        eva evaVar;
        eva evaVar2;
        jm0 a = a();
        if (a == null) {
            return 0;
        }
        ProfileActivity profileActivity = this.a;
        evaVar = ((e) profileActivity).simpleActionBar;
        if (evaVar == null) {
            return 0;
        }
        evaVar2 = ((e) profileActivity).simpleActionBar;
        if (evaVar2.A0) {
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
        return a != null ? a.K1() : gyb.u0(gyb.A8, this.a.A0);
    }

    @Override // jm0
    public final int M() {
        eva evaVar;
        eva evaVar2;
        jm0 a = a();
        if (a == null) {
            return 0;
        }
        ProfileActivity profileActivity = this.a;
        evaVar = ((e) profileActivity).simpleActionBar;
        if (evaVar == null) {
            return 0;
        }
        evaVar2 = ((e) profileActivity).simpleActionBar;
        if (evaVar2.A0) {
            return a.M();
        }
        return 0;
    }

    public final jm0 a() {
        eva evaVar;
        eva evaVar2;
        ProfileActivity profileActivity = this.a;
        evaVar = ((e) profileActivity).simpleActionBar;
        if (evaVar == null) {
            return null;
        }
        evaVar2 = ((e) profileActivity).simpleActionBar;
        return evaVar2.getMenuGlassColorProvider();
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

    @Override // xm8
    public final void h(db7 db7Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.a.O0(true);
        zy8 zy8Var = profileActivity.O;
        if (zy8Var != null && zy8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().O0(true);
        }
        profileActivity.d1.setBackgroundColor(hp2.f(0.1f, profileActivity.f2(profileActivity.Z4.f), gyb.u0(gyb.U6, profileActivity.A0)));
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

    @Override // xm8
    public final TextureView m0() {
        return null;
    }

    @Override // xm8
    public final void w0(db7 db7Var) {
        e29 e29Var = this.a.n0;
        if (e29Var == null || !e29Var.a) {
            return;
        }
        e29Var.L.e(true, 0.0f);
        e29Var.invalidate();
    }
}
