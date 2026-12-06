// default package

import android.view.TextureView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nx8 implements uk8, dm0 {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ nx8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // dm0
    public final int D0() {
        ata ataVar;
        ata ataVar2;
        dm0 a = a();
        if (a == null) {
            return 0;
        }
        ProfileActivity profileActivity = this.a;
        ataVar = ((e) profileActivity).simpleActionBar;
        if (ataVar == null) {
            return 0;
        }
        ataVar2 = ((e) profileActivity).simpleActionBar;
        if (ataVar2.A0) {
            return a.D0();
        }
        return 0;
    }

    @Override // dm0
    public final int D1() {
        dm0 a = a();
        if (a != null) {
            return a.D1();
        }
        return 0;
    }

    @Override // dm0
    public final float E0() {
        dm0 a = a();
        if (a != null) {
            return a.E0();
        }
        return -1.0f;
    }

    @Override // dm0
    public final float G0() {
        dm0 a = a();
        if (a != null) {
            return a.G0();
        }
        return -1.0f;
    }

    @Override // dm0
    public final int U() {
        ata ataVar;
        ata ataVar2;
        dm0 a = a();
        if (a == null) {
            return 0;
        }
        ProfileActivity profileActivity = this.a;
        ataVar = ((e) profileActivity).simpleActionBar;
        if (ataVar == null) {
            return 0;
        }
        ataVar2 = ((e) profileActivity).simpleActionBar;
        if (ataVar2.A0) {
            return a.U();
        }
        return 0;
    }

    public final dm0 a() {
        ata ataVar;
        ata ataVar2;
        ProfileActivity profileActivity = this.a;
        ataVar = ((e) profileActivity).simpleActionBar;
        if (ataVar == null) {
            return null;
        }
        ataVar2 = ((e) profileActivity).simpleActionBar;
        return ataVar2.getMenuGlassColorProvider();
    }

    @Override // dm0
    public final int a2() {
        dm0 a = a();
        return a != null ? a.a2() : svb.w0(svb.G8, this.a.A0);
    }

    @Override // uk8
    public final void b(k97 k97Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.a.N0(true);
        vw8 vw8Var = profileActivity.O;
        if (vw8Var != null && vw8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().N0(true);
        }
        profileActivity.d1.setBackgroundColor(qo2.f(0.1f, profileActivity.e2(profileActivity.Z4.f), svb.w0(svb.a7, profileActivity.A0)));
    }

    @Override // uk8
    public final TextureView k() {
        return null;
    }

    @Override // uk8
    public final void m(k97 k97Var) {
        yz8 yz8Var = this.a.n0;
        if (yz8Var == null || !yz8Var.a) {
            return;
        }
        yz8Var.L.e(true, 0.0f);
        yz8Var.invalidate();
    }

    @Override // dm0
    public final float q1() {
        dm0 a = a();
        if (a != null) {
            return a.q1();
        }
        return 0.0f;
    }

    @Override // dm0
    public final int r1() {
        dm0 a = a();
        if (a != null) {
            return a.r1();
        }
        return 0;
    }

    @Override // dm0
    public final int s0() {
        dm0 a = a();
        if (a != null) {
            return a.s0();
        }
        return 0;
    }
}
