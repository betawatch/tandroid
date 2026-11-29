// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ut8 implements jeb {
    public final /* synthetic */ ProfileActivity a;

    public ut8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // jeb
    public final neb b(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.f0.setRoundRadiusForExpand((int) hm.R1(profileActivity.n2(), 0.0f, profileActivity.l2));
        xs8 xs8Var = profileActivity.f0;
        boolean c0 = de2.c0(profileActivity.F2);
        if (xs8Var == null || xs8Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) xs8Var.getParent()).getScaleX();
        float f = xs8Var.getImageReceiver().N0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        leb lebVar = new leb(xs8Var, (byte) 0);
        float[] fArr = new float[2];
        xs8Var.getRootView().getLocationOnScreen(new int[2]);
        hm.p1(xs8Var, (ViewGroup) xs8Var.getRootView(), fArr);
        float f3 = (xs8Var.getImageReceiver().L0 * scaleX) + r4[0] + fArr[0];
        float f4 = (xs8Var.getImageReceiver().M0 * scaleX) + r4[1] + fArr[1];
        lebVar.c.set(f3, f4, f3 + f, f + f4);
        lebVar.e = xs8Var.getImageReceiver();
        lebVar.b = f2;
        return lebVar;
    }

    @Override // jeb
    public final void c(long j, kta ktaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.P2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.e2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new w76(profileActivity, (byte) 16));
        }
        hm.d3(ktaVar, 30L);
    }
}
