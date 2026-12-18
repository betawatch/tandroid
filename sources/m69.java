// default package

import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class m69 implements kn0 {
    public final /* synthetic */ ProfileActivity a;

    public m69(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // kn0
    public final float C0() {
        return a().C0();
    }

    @Override // zm0
    public final int C1() {
        int C1 = a().C1();
        RectF rectF = ProfileActivity.v7;
        return j6c.p1(1.0f - this.a.n2(), C1);
    }

    @Override // zm0
    public final int G0() {
        int G0 = a().G0();
        RectF rectF = ProfileActivity.v7;
        return lq2.f(this.a.n2(), G0, 352321535);
    }

    @Override // zm0
    public final float J0() {
        return -1.0f;
    }

    @Override // zm0
    public final float K0() {
        return -1.0f;
    }

    @Override // zm0
    public final int O() {
        int O = a().O();
        RectF rectF = ProfileActivity.v7;
        return lq2.f(this.a.n2(), O, 553648127);
    }

    public final kn0 a() {
        ProfileActivity profileActivity = this.a;
        nn0 nn0Var = profileActivity.g6;
        if (nn0Var != null) {
            return nn0Var;
        }
        nn0 l = pfe.l(profileActivity.D0);
        profileActivity.g6 = l;
        return l;
    }

    @Override // kn0
    public final float b0() {
        return ((nn0) a()).h;
    }

    @Override // kn0
    public final float d1() {
        return a().d1();
    }

    @Override // zm0
    public final int j() {
        nn0 nn0Var = (nn0) a();
        int a = nn0Var.a(nn0Var.e);
        RectF rectF = ProfileActivity.v7;
        return j6c.p1(1.0f - this.a.n2(), a);
    }

    @Override // kn0
    public final float n0() {
        ((nn0) a()).getClass();
        return 0.0f;
    }

    @Override // zm0
    public final float n1() {
        return 0.0f;
    }

    @Override // zm0
    public final int o1() {
        return 0;
    }

    @Override // kn0
    public final float s0() {
        return ((nn0) a()).f;
    }

    @Override // zm0
    public final int z0() {
        return 0;
    }
}
