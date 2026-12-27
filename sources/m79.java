// default package

import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m79 implements eub {
    public final /* synthetic */ ProfileActivity a;

    public m79(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // eub
    public final iub b(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.i0.setRoundRadiusForExpand((int) an.V1(profileActivity.C2(), 0.0f, profileActivity.o2));
        o69 o69Var = profileActivity.i0;
        boolean c0 = xg2.c0(profileActivity.I2);
        if (o69Var == null || o69Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) o69Var.getParent()).getScaleX();
        float f = o69Var.getImageReceiver().Q0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        gub gubVar = new gub(o69Var, (byte) 0);
        float[] fArr = new float[2];
        o69Var.getRootView().getLocationOnScreen(new int[2]);
        an.t1(o69Var, (ViewGroup) o69Var.getRootView(), fArr);
        float f3 = (o69Var.getImageReceiver().O0 * scaleX) + r4[0] + fArr[0];
        float f4 = (o69Var.getImageReceiver().P0 * scaleX) + r4[1] + fArr[1];
        gubVar.c.set(f3, f4, f3 + f, f + f4);
        gubVar.e = o69Var.getImageReceiver();
        gubVar.b = f2;
        return gubVar;
    }

    @Override // eub
    public final void i(long j, f6a f6aVar) {
        ProfileActivity profileActivity = this.a;
        profileActivity.i0.setHasStories(profileActivity.j3());
        if (j == profileActivity.a() && profileActivity.s2 && profileActivity.o2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.r2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new xi6(profileActivity, (byte) 17));
        }
        an.i3(f6aVar, 30L);
    }
}
