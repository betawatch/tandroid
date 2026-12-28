// default package

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dz8 implements lm8, ojb {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ dz8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // lm8
    public final TextureView M() {
        return null;
    }

    @Override // ojb
    public final sjb a(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.i0.setRoundRadiusForExpand((int) nm.V1(profileActivity.C2(), 0.0f, profileActivity.o2));
        yy8 yy8Var = profileActivity.i0;
        boolean c0 = pe2.c0(profileActivity.I2);
        if (yy8Var == null || yy8Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) yy8Var.getParent()).getScaleX();
        float f = yy8Var.getImageReceiver().Q0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        qjb qjbVar = new qjb(yy8Var, (byte) 0);
        float[] fArr = new float[2];
        yy8Var.getRootView().getLocationOnScreen(new int[2]);
        nm.t1(yy8Var, (ViewGroup) yy8Var.getRootView(), fArr);
        float f3 = (yy8Var.getImageReceiver().O0 * scaleX) + r4[0] + fArr[0];
        float f4 = (yy8Var.getImageReceiver().P0 * scaleX) + r4[1] + fArr[1];
        qjbVar.c.set(f3, f4, f3 + f, f + f4);
        qjbVar.e = yy8Var.getImageReceiver();
        qjbVar.b = f2;
        return qjbVar;
    }

    @Override // lm8
    public final void a0(xa7 xa7Var) {
        j19 j19Var = this.a.q0;
        if (j19Var == null || !j19Var.a) {
            return;
        }
        j19Var.O.f(true, 0.0f);
        j19Var.invalidate();
    }

    @Override // ojb
    public final void b(long j, vx9 vx9Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.i0.setHasStories(profileActivity.j3());
        if (j == profileActivity.a() && profileActivity.s2 && profileActivity.o2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.r2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new vc6(profileActivity, (byte) 17));
        }
        nm.i3(vx9Var, 30L);
    }

    @Override // lm8
    public final void i(xa7 xa7Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.a.P0(true);
        my8 my8Var = profileActivity.R;
        if (my8Var != null && my8Var.getCurrentListView() != null) {
            profileActivity.R.getCurrentListView().P0(true);
        }
        profileActivity.g1.setBackgroundColor(ro2.f(0.1f, profileActivity.l2(profileActivity.h5.f), aje.u0(aje.U6, profileActivity.D0)));
    }
}
