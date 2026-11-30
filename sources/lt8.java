// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lt8 implements aeb {
    public final /* synthetic */ ProfileActivity a;

    public lt8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // aeb
    public final eeb b(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.f0.setRoundRadiusForExpand((int) gl.S1(profileActivity.l2(), 0.0f, profileActivity.l2));
        ns8 ns8Var = profileActivity.f0;
        boolean c0 = fd2.c0(profileActivity.F2);
        if (ns8Var == null || ns8Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) ns8Var.getParent()).getScaleX();
        float f = ns8Var.getImageReceiver().N0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        ceb cebVar = new ceb(ns8Var, (byte) 0);
        float[] fArr = new float[2];
        ns8Var.getRootView().getLocationOnScreen(new int[2]);
        gl.q1(ns8Var, (ViewGroup) ns8Var.getRootView(), fArr);
        float f3 = (ns8Var.getImageReceiver().L0 * scaleX) + r4[0] + fArr[0];
        float f4 = (ns8Var.getImageReceiver().M0 * scaleX) + r4[1] + fArr[1];
        cebVar.c.set(f3, f4, f3 + f, f + f4);
        cebVar.e = ns8Var.getImageReceiver();
        cebVar.b = f2;
        return cebVar;
    }

    @Override // aeb
    public final void c(long j, bta btaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.M2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.c2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new b76(profileActivity, (byte) 15));
        }
        gl.e3(btaVar, 30L);
    }
}
