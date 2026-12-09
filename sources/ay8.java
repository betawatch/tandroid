// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ay8 implements xjb {
    public final /* synthetic */ ProfileActivity a;

    public ay8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // xjb
    public final bkb a(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.f0.setRoundRadiusForExpand((int) bm.U1(profileActivity.v2(), 0.0f, profileActivity.l2));
        my8 my8Var = profileActivity.f0;
        boolean c0 = we2.c0(profileActivity.F2);
        if (my8Var == null || my8Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) my8Var.getParent()).getScaleX();
        float f = my8Var.getImageReceiver().N0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        zjb zjbVar = new zjb(my8Var, (byte) 0);
        float[] fArr = new float[2];
        my8Var.getRootView().getLocationOnScreen(new int[2]);
        bm.s1(my8Var, (ViewGroup) my8Var.getRootView(), fArr);
        float f3 = (my8Var.getImageReceiver().L0 * scaleX) + r4[0] + fArr[0];
        float f4 = (my8Var.getImageReceiver().M0 * scaleX) + r4[1] + fArr[1];
        zjbVar.c.set(f3, f4, f3 + f, f + f4);
        zjbVar.e = my8Var.getImageReceiver();
        zjbVar.b = f2;
        return zjbVar;
    }

    @Override // xjb
    public final void b(long j, zya zyaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.X2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.n2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new sb6(profileActivity, (byte) 16));
        }
        bm.g3(zyaVar, 30L);
    }
}
