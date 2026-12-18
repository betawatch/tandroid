// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class r59 implements itb {
    public final /* synthetic */ ProfileActivity a;

    public r59(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // itb
    public final mtb b(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.i0.setRoundRadiusForExpand((int) cm.U1(profileActivity.D2(), 0.0f, profileActivity.o2));
        d69 d69Var = profileActivity.i0;
        boolean c0 = dg2.c0(profileActivity.I2);
        if (d69Var == null || d69Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) d69Var.getParent()).getScaleX();
        float f = d69Var.getImageReceiver().Q0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        ktb ktbVar = new ktb(d69Var, (byte) 0);
        float[] fArr = new float[2];
        d69Var.getRootView().getLocationOnScreen(new int[2]);
        cm.s1(d69Var, (ViewGroup) d69Var.getRootView(), fArr);
        float f3 = (d69Var.getImageReceiver().O0 * scaleX) + r4[0] + fArr[0];
        float f4 = (d69Var.getImageReceiver().P0 * scaleX) + r4[1] + fArr[1];
        ktbVar.c.set(f3, f4, f3 + f, f + f4);
        ktbVar.e = d69Var.getImageReceiver();
        ktbVar.b = f2;
        return ktbVar;
    }

    @Override // itb
    public final void i(long j, hw9 hw9Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.i0.setHasStories(profileActivity.f3());
        if (j == profileActivity.a() && profileActivity.s2 && profileActivity.o2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.v2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new wh6(profileActivity, (byte) 16));
        }
        cm.g3(hw9Var, 30L);
    }
}
