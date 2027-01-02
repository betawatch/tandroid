// default package

import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class os8 implements pg8, w8b {
    public final /* synthetic */ ProfileActivity a;

    public /* synthetic */ os8(ProfileActivity profileActivity) {
        this.a = profileActivity;
    }

    @Override // w8b
    public final a9b a(long j) {
        ProfileActivity profileActivity = this.a;
        if (j != profileActivity.a()) {
            return null;
        }
        profileActivity.i0.setRoundRadiusForExpand((int) pm.V1(profileActivity.C2(), 0.0f, profileActivity.o2));
        js8 js8Var = profileActivity.i0;
        boolean c0 = lc2.c0(profileActivity.I2);
        if (js8Var == null || js8Var.getRootView() == null) {
            return null;
        }
        float scaleX = ((View) js8Var.getParent()).getScaleX();
        float f = js8Var.getImageReceiver().Q0 * scaleX;
        float f2 = c0 ? 0.32f * f : f;
        y8b y8bVar = new y8b(js8Var, (byte) 0);
        float[] fArr = new float[2];
        js8Var.getRootView().getLocationOnScreen(new int[2]);
        pm.t1(js8Var, (ViewGroup) js8Var.getRootView(), fArr);
        float f3 = (js8Var.getImageReceiver().O0 * scaleX) + r4[0] + fArr[0];
        float f4 = (js8Var.getImageReceiver().P0 * scaleX) + r4[1] + fArr[1];
        y8bVar.c.set(f3, f4, f3 + f, f + f4);
        y8bVar.e = js8Var.getImageReceiver();
        y8bVar.b = f2;
        return y8bVar;
    }

    @Override // w8b
    public final void b(long j, po9 po9Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.i0.setHasStories(profileActivity.j3());
        if (j == profileActivity.a() && profileActivity.s2 && profileActivity.o2 > 0.0f) {
            profileActivity.c.g1(0, profileActivity.r2() - profileActivity.a.getPaddingTop());
            profileActivity.a.post(new i76(profileActivity, (byte) 17));
        }
        pm.i3(po9Var, 30L);
    }

    @Override // pg8
    public final void d(n57 n57Var) {
        ProfileActivity profileActivity = this.a;
        profileActivity.a.P0(true);
        as8 as8Var = profileActivity.R;
        if (as8Var != null && as8Var.getCurrentListView() != null) {
            profileActivity.R.getCurrentListView().P0(true);
        }
        profileActivity.g1.setBackgroundColor(im2.f(0.1f, profileActivity.l2(profileActivity.h5.f), eve.u0(eve.U6, profileActivity.D0)));
    }

    @Override // pg8
    public final TextureView p() {
        return null;
    }

    @Override // pg8
    public final void s(n57 n57Var) {
        ou8 ou8Var = this.a.q0;
        if (ou8Var == null || !ou8Var.a) {
            return;
        }
        ou8Var.O.f(true, 0.0f);
        ou8Var.invalidate();
    }
}
