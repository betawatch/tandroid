// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ow8 implements ehb {
    public final /* synthetic */ ProfileActivity a;

    public ow8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // ehb
    public final ihb b(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.f0.setRoundRadiusForExpand((int) ol.S1(profileActivity.m2(), 0.0f, profileActivity.l2));
        qv8 qv8Var = profileActivity.f0;
        boolean c0 = ne2.c0(profileActivity.F2);
        if (qv8Var == null || qv8Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) qv8Var.getParent()).getScaleX();
        float f = qv8Var.getImageReceiver().N0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        ghb ghbVar = new ghb(qv8Var, (byte) 0);
        float[] fArr = new float[2];
        qv8Var.getRootView().getLocationOnScreen(new int[2]);
        ol.q1(qv8Var, (ViewGroup) qv8Var.getRootView(), fArr);
        float f3 = (qv8Var.getImageReceiver().L0 * scaleX) + r4[0] + fArr[0];
        float f4 = (qv8Var.getImageReceiver().M0 * scaleX) + r4[1] + fArr[1];
        ghbVar.c.set(f3, f4, f3 + f, f + f4);
        ghbVar.e = qv8Var.getImageReceiver();
        ghbVar.b = f2;
        return ghbVar;
    }

    @Override // ehb
    public final void c(long j, gwa gwaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.N2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.d2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new v96(profileActivity, (byte) 15));
        }
        ol.e3(gwaVar, 30L);
    }
}
