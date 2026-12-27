// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ae6 implements us7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ zp3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ df h;

    public /* synthetic */ ae6(LaunchActivity launchActivity, int i, zp3 zp3Var, boolean z, ArrayList arrayList, Uri uri, df dfVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = zp3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = dfVar;
    }

    @Override // us7
    public final void run(long j) {
        df dfVar = this.h;
        String str = LaunchActivity.I1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle m = sw2.m("scrollToTopOnResume", true);
            if (!an.S1()) {
                e38.f(this.b).k(e38.s, new Object[0]);
            }
            if (dm3.D(j)) {
                m.putLong("user_id", j);
            } else {
                m.putLong("chat_id", -j);
            }
            rx1 rx1Var = new rx1(m);
            rx1Var.X9 = true;
            yw5 O = launchActivity.O();
            zp3 zp3Var = this.c;
            ((ActionBarLayout) O).U(rx1Var, zp3Var != null || this.d, zp3Var == null);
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
            dfVar.dismiss();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
