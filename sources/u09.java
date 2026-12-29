// default package

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class u09 implements do8, jlb {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ u09(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // do8
    public final TextureView M() {
        return null;
    }

    @Override // jlb
    public final nlb a(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.i0.setRoundRadiusForExpand((int) nm.V1(profileActivity.C2(), 0.0f, profileActivity.o2));
        p09 p09Var = profileActivity.i0;
        boolean c0 = qe2.c0(profileActivity.I2);
        if (p09Var == null || p09Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) p09Var.getParent()).getScaleX();
        float f = p09Var.getImageReceiver().Q0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        llb llbVar = new llb(p09Var, (byte) 0);
        float[] fArr = new float[2];
        p09Var.getRootView().getLocationOnScreen(new int[2]);
        nm.t1(p09Var, (ViewGroup) p09Var.getRootView(), fArr);
        float f3 = (p09Var.getImageReceiver().O0 * scaleX) + r4[0] + fArr[0];
        float f4 = (p09Var.getImageReceiver().P0 * scaleX) + r4[1] + fArr[1];
        llbVar.c.set(f3, f4, f3 + f, f + f4);
        llbVar.e = p09Var.getImageReceiver();
        llbVar.b = f2;
        return llbVar;
    }

    @Override // jlb
    public final void b(long j, xy9 xy9Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.i0.setHasStories(profileActivity.j3());
        if (j == profileActivity.a() && profileActivity.s2 && profileActivity.o2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.r2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new zc6(profileActivity, (byte) 17));
        }
        nm.i3(xy9Var, 30L);
    }

    @Override // do8
    public final void f0(dc7 dc7Var) {
        a39 a39Var = this.a.q0;
        if (a39Var == null || !a39Var.a) {
            return;
        }
        a39Var.O.f(true, 0.0f);
        a39Var.invalidate();
    }

    @Override // do8
    public final void i(dc7 dc7Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.a.P0(true);
        e09 e09Var = profileActivity.R;
        if (e09Var != null && e09Var.getCurrentListView() != null) {
            profileActivity.R.getCurrentListView().P0(true);
        }
        profileActivity.g1.setBackgroundColor(so2.f(0.1f, profileActivity.l2(profileActivity.h5.f), yle.u0(yle.U6, profileActivity.D0)));
    }
}
