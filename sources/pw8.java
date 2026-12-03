// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class pw8 implements fhb {
    public final /* synthetic */ ProfileActivity a;

    public pw8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // fhb
    public final jhb b(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.f0.setRoundRadiusForExpand((int) ol.S1(profileActivity.m2(), 0.0f, profileActivity.l2));
        rv8 rv8Var = profileActivity.f0;
        boolean c0 = ne2.c0(profileActivity.F2);
        if (rv8Var == null || rv8Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) rv8Var.getParent()).getScaleX();
        float f = rv8Var.getImageReceiver().N0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        hhb hhbVar = new hhb(rv8Var, (byte) 0);
        float[] fArr = new float[2];
        rv8Var.getRootView().getLocationOnScreen(new int[2]);
        ol.q1(rv8Var, (ViewGroup) rv8Var.getRootView(), fArr);
        float f3 = (rv8Var.getImageReceiver().L0 * scaleX) + r4[0] + fArr[0];
        float f4 = (rv8Var.getImageReceiver().M0 * scaleX) + r4[1] + fArr[1];
        hhbVar.c.set(f3, f4, f3 + f, f + f4);
        hhbVar.e = rv8Var.getImageReceiver();
        hhbVar.b = f2;
        return hhbVar;
    }

    @Override // fhb
    public final void c(long j, hwa hwaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.N2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.d2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new w96(profileActivity, (byte) 15));
        }
        ol.e3(hwaVar, 30L);
    }
}
