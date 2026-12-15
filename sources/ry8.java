// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ry8 implements elb {
    public final /* synthetic */ ProfileActivity a;

    public ry8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // elb
    public final ilb a(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.f0.setRoundRadiusForExpand((int) bm.U1(profileActivity.w2(), 0.0f, profileActivity.l2));
        dz8 dz8Var = profileActivity.f0;
        boolean c0 = bf2.c0(profileActivity.F2);
        if (dz8Var == null || dz8Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) dz8Var.getParent()).getScaleX();
        float f = dz8Var.getImageReceiver().N0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        glb glbVar = new glb(dz8Var, (byte) 0);
        float[] fArr = new float[2];
        dz8Var.getRootView().getLocationOnScreen(new int[2]);
        bm.s1(dz8Var, (ViewGroup) dz8Var.getRootView(), fArr);
        float f3 = (dz8Var.getImageReceiver().L0 * scaleX) + r4[0] + fArr[0];
        float f4 = (dz8Var.getImageReceiver().M0 * scaleX) + r4[1] + fArr[1];
        glbVar.c.set(f3, f4, f3 + f, f + f4);
        glbVar.e = dz8Var.getImageReceiver();
        glbVar.b = f2;
        return glbVar;
    }

    @Override // elb
    public final void b(long j, d0b d0bVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.f0.setHasStories(profileActivity.Y2());
        if (j == profileActivity.a() && profileActivity.p2 && profileActivity.l2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.o2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new nc6(profileActivity, (byte) 16));
        }
        bm.g3(d0bVar, 30L);
    }
}
