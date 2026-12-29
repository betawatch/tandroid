// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class e86 implements wm7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ an3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ ze h;

    public /* synthetic */ e86(LaunchActivity launchActivity, int i, an3 an3Var, boolean z, ArrayList arrayList, Uri uri, ze zeVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = an3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = zeVar;
    }

    @Override // wm7
    public final void run(long j) {
        ze zeVar = this.h;
        String str = LaunchActivity.I1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle m = eu2.m("scrollToTopOnResume", true);
            if (!nm.S1()) {
                ex7.f(this.b).k(ex7.s, new Object[0]);
            }
            if (gj3.D(j)) {
                m.putLong("user_id", j);
            } else {
                m.putLong("chat_id", -j);
            }
            yv1 yv1Var = new yv1(m);
            yv1Var.X9 = true;
            lr5 O = launchActivity.O();
            an3 an3Var = this.c;
            ((ActionBarLayout) O).U(yv1Var, an3Var != null || this.d, an3Var == null);
        } else {
            ArrayList arrayList = this.e;
            launchActivity.a0 = arrayList;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.a0 = arrayList;
            }
            arrayList.add(0, this.f);
            launchActivity.k0(true);
        }
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
