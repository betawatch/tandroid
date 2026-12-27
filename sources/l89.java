// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class l89 implements dvb {
    public final /* synthetic */ ProfileActivity a;

    public l89(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // dvb
    public final hvb b(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.i0.setRoundRadiusForExpand((int) an.V1(profileActivity.C2(), 0.0f, profileActivity.o2));
        n79 n79Var = profileActivity.i0;
        boolean c0 = yg2.c0(profileActivity.I2);
        if (n79Var == null || n79Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) n79Var.getParent()).getScaleX();
        float f = n79Var.getImageReceiver().Q0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        fvb fvbVar = new fvb(n79Var, (byte) 0);
        float[] fArr = new float[2];
        n79Var.getRootView().getLocationOnScreen(new int[2]);
        an.t1(n79Var, (ViewGroup) n79Var.getRootView(), fArr);
        float f3 = (n79Var.getImageReceiver().O0 * scaleX) + r4[0] + fArr[0];
        float f4 = (n79Var.getImageReceiver().P0 * scaleX) + r4[1] + fArr[1];
        fvbVar.c.set(f3, f4, f3 + f, f + f4);
        fvbVar.e = n79Var.getImageReceiver();
        fvbVar.b = f2;
        return fvbVar;
    }

    @Override // dvb
    public final void i(long j, l6a l6aVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.i0.setHasStories(profileActivity.j3());
        if (j == profileActivity.a() && profileActivity.s2 && profileActivity.o2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.r2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new zi6(profileActivity, (byte) 17));
        }
        an.i3(l6aVar, 30L);
    }
}
