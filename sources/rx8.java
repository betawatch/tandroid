// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rx8 implements sjb {
    public final /* synthetic */ ProfileActivity a;

    public rx8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // sjb
    public final wjb a(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.f0.setRoundRadiusForExpand((int) am.U1(profileActivity.w2(), 0.0f, profileActivity.l2));
        dy8 dy8Var = profileActivity.f0;
        boolean c0 = ve2.c0(profileActivity.F2);
        if (dy8Var == null || dy8Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) dy8Var.getParent()).getScaleX();
        float f = dy8Var.getImageReceiver().N0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        ujb ujbVar = new ujb(dy8Var, (byte) 0);
        float[] fArr = new float[2];
        dy8Var.getRootView().getLocationOnScreen(new int[2]);
        am.s1(dy8Var, (ViewGroup) dy8Var.getRootView(), fArr);
        float f3 = (dy8Var.getImageReceiver().L0 * scaleX) + r4[0] + fArr[0];
        float f4 = (dy8Var.getImageReceiver().M0 * scaleX) + r4[1] + fArr[1];
        ujbVar.c.set(f3, f4, f3 + f, f + f4);
        ujbVar.e = dy8Var.getImageReceiver();
        ujbVar.b = f2;
        return ujbVar;
    }

    @Override // sjb
    public final void b(long j, tya tyaVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.Y2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.o2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new rb6(profileActivity, (byte) 16));
        }
        am.g3(tyaVar, 30L);
    }
}
