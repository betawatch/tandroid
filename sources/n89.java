// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n89 implements kvb {
    public final /* synthetic */ ProfileActivity a;

    public n89(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // kvb
    public final ovb b(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.i0.setRoundRadiusForExpand((int) cn.V1(profileActivity.C2(), 0.0f, profileActivity.o2));
        q79 q79Var = profileActivity.i0;
        boolean c0 = hh2.c0(profileActivity.I2);
        if (q79Var == null || q79Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) q79Var.getParent()).getScaleX();
        float f = q79Var.getImageReceiver().Q0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        mvb mvbVar = new mvb(q79Var, (byte) 0);
        float[] fArr = new float[2];
        q79Var.getRootView().getLocationOnScreen(new int[2]);
        cn.t1(q79Var, (ViewGroup) q79Var.getRootView(), fArr);
        float f3 = (q79Var.getImageReceiver().O0 * scaleX) + r4[0] + fArr[0];
        float f4 = (q79Var.getImageReceiver().P0 * scaleX) + r4[1] + fArr[1];
        mvbVar.c.set(f3, f4, f3 + f, f + f4);
        mvbVar.e = q79Var.getImageReceiver();
        mvbVar.b = f2;
        return mvbVar;
    }

    @Override // kvb
    public final void f(long j, yx9 yx9Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.i0.setHasStories(profileActivity.j3());
        if (j == profileActivity.a() && profileActivity.s2 && profileActivity.o2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.r2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new fj6(profileActivity, (byte) 17));
        }
        cn.h3(yx9Var, 30L);
    }
}
