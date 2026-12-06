// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uw8 implements bjb {
    public final /* synthetic */ ProfileActivity a;

    public uw8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // bjb
    public final fjb a(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.f0.setRoundRadiusForExpand((int) ul.T1(profileActivity.v2(), 0.0f, profileActivity.l2));
        gx8 gx8Var = profileActivity.f0;
        boolean c0 = se2.c0(profileActivity.F2);
        if (gx8Var == null || gx8Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) gx8Var.getParent()).getScaleX();
        float f = gx8Var.getImageReceiver().N0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        djb djbVar = new djb(gx8Var, (byte) 0);
        float[] fArr = new float[2];
        gx8Var.getRootView().getLocationOnScreen(new int[2]);
        ul.r1(gx8Var, (ViewGroup) gx8Var.getRootView(), fArr);
        float f3 = (gx8Var.getImageReceiver().L0 * scaleX) + r4[0] + fArr[0];
        float f4 = (gx8Var.getImageReceiver().M0 * scaleX) + r4[1] + fArr[1];
        djbVar.c.set(f3, f4, f3 + f, f + f4);
        djbVar.e = gx8Var.getImageReceiver();
        djbVar.b = f2;
        return djbVar;
    }

    @Override // bjb
    public final void b(long j, dya dyaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.X2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.n2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new ma6(profileActivity, (byte) 16));
        }
        ul.f3(dyaVar, 30L);
    }
}
