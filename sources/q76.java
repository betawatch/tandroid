// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q76 implements tl7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ om3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ de h;

    public /* synthetic */ q76(LaunchActivity launchActivity, int i, om3 om3Var, boolean z, ArrayList arrayList, Uri uri, de deVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = om3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = deVar;
    }

    @Override // tl7
    public final void run(long j) {
        de deVar = this.h;
        String str = LaunchActivity.D1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle j2 = zu2.j("scrollToTopOnResume", true);
            if (!bm.R1()) {
                rv7.f(this.b).k(rv7.s, new Object[0]);
            }
            if (si3.D(j)) {
                j2.putLong("user_id", j);
            } else {
                j2.putLong("chat_id", -j);
            }
            gw1 gw1Var = new gw1(j2);
            gw1Var.Q9 = true;
            fr5 N = launchActivity.N();
            om3 om3Var = this.c;
            ((ActionBarLayout) N).T(gw1Var, om3Var != null || this.d, om3Var == null);
        } else {
            ArrayList arrayList = this.e;
            launchActivity.X = arrayList;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.X = arrayList;
            }
            arrayList.add(0, this.f);
            launchActivity.j0(true);
        }
        try {
            deVar.dismiss();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
