// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class uu8 implements hfb {
    public final /* synthetic */ ProfileActivity a;

    public uu8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // hfb
    public final lfb b(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.f0.setRoundRadiusForExpand((int) hl.S1(profileActivity.l2(), 0.0f, profileActivity.l2));
        wt8 wt8Var = profileActivity.f0;
        boolean c0 = gd2.c0(profileActivity.F2);
        if (wt8Var == null || wt8Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) wt8Var.getParent()).getScaleX();
        float f = wt8Var.getImageReceiver().N0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        jfb jfbVar = new jfb(wt8Var, (byte) 0);
        float[] fArr = new float[2];
        wt8Var.getRootView().getLocationOnScreen(new int[2]);
        hl.q1(wt8Var, (ViewGroup) wt8Var.getRootView(), fArr);
        float f3 = (wt8Var.getImageReceiver().L0 * scaleX) + r4[0] + fArr[0];
        float f4 = (wt8Var.getImageReceiver().M0 * scaleX) + r4[1] + fArr[1];
        jfbVar.c.set(f3, f4, f3 + f, f + f4);
        jfbVar.e = wt8Var.getImageReceiver();
        jfbVar.b = f2;
        return jfbVar;
    }

    @Override // hfb
    public final void c(long j, jua juaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.M2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.c2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new f86(profileActivity, (byte) 15));
        }
        hl.e3(juaVar, 30L);
    }
}
