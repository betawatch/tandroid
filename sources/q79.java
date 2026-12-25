// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class q79 implements lub {
    public final /* synthetic */ ProfileActivity a;

    public q79(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // lub
    public final pub b(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.i0.setRoundRadiusForExpand((int) cn.V1(profileActivity.C2(), 0.0f, profileActivity.o2));
        t69 t69Var = profileActivity.i0;
        boolean c0 = fh2.c0(profileActivity.I2);
        if (t69Var == null || t69Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) t69Var.getParent()).getScaleX();
        float f = t69Var.getImageReceiver().Q0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        nub nubVar = new nub(t69Var, (byte) 0);
        float[] fArr = new float[2];
        t69Var.getRootView().getLocationOnScreen(new int[2]);
        cn.t1(t69Var, (ViewGroup) t69Var.getRootView(), fArr);
        float f3 = (t69Var.getImageReceiver().O0 * scaleX) + r4[0] + fArr[0];
        float f4 = (t69Var.getImageReceiver().P0 * scaleX) + r4[1] + fArr[1];
        nubVar.c.set(f3, f4, f3 + f, f + f4);
        nubVar.e = t69Var.getImageReceiver();
        nubVar.b = f2;
        return nubVar;
    }

    @Override // lub
    public final void f(long j, t5a t5aVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.i0.setHasStories(profileActivity.j3());
        if (j == profileActivity.a() && profileActivity.s2 && profileActivity.o2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.r2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new dj6(profileActivity, (byte) 17));
        }
        cn.h3(t5aVar, 30L);
    }
}
