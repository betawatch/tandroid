// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qz8 implements um0 {
    public final /* synthetic */ ProfileActivity a;

    public qz8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // jm0
    public final int A0() {
        int A0 = a().A0();
        RectF rectF = ProfileActivity.s7;
        return hp2.f(this.a.g2(), A0, 352321535);
    }

    @Override // jm0
    public final float J0() {
        return -1.0f;
    }

    @Override // jm0
    public final float K0() {
        return -1.0f;
    }

    @Override // jm0
    public final int K1() {
        xm0 xm0Var = (xm0) a();
        int a = xm0Var.a(xm0Var.e);
        RectF rectF = ProfileActivity.s7;
        return cyb.p1(1.0f - this.a.g2(), a);
    }

    @Override // jm0
    public final int M() {
        int M = a().M();
        RectF rectF = ProfileActivity.s7;
        return hp2.f(this.a.g2(), M, 553648127);
    }

    @Override // um0
    public final float O() {
        return ((xm0) a()).h;
    }

    @Override // um0
    public final float T() {
        ((xm0) a()).getClass();
        return 0.0f;
    }

    @Override // um0
    public final float W0() {
        return a().W0();
    }

    public final um0 a() {
        ProfileActivity profileActivity = this.a;
        xm0 xm0Var = profileActivity.d6;
        if (xm0Var != null) {
            return xm0Var;
        }
        xm0 l = q4e.l(profileActivity.A0);
        profileActivity.d6 = l;
        return l;
    }

    @Override // jm0
    public final float c1() {
        return 0.0f;
    }

    @Override // jm0
    public final int g1() {
        return 0;
    }

    @Override // jm0
    public final int h1() {
        int h1 = a().h1();
        RectF rectF = ProfileActivity.s7;
        return cyb.p1(1.0f - this.a.g2(), h1);
    }

    @Override // um0
    public final float i0() {
        return ((xm0) a()).f;
    }

    @Override // jm0
    public final int j0() {
        return 0;
    }

    @Override // um0
    public final float r0() {
        return a().r0();
    }
}
