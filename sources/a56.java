// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a56 implements ij7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ rl3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ pd h;

    public /* synthetic */ a56(LaunchActivity launchActivity, int i, rl3 rl3Var, boolean z, ArrayList arrayList, Uri uri, pd pdVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = rl3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = pdVar;
    }

    @Override // ij7
    public final void run(long j) {
        pd pdVar = this.h;
        String str = LaunchActivity.C1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle l = wt2.l("scrollToTopOnResume", true);
            if (!ol.P1()) {
                ds7.f(this.b).k(ds7.s, new Object[0]);
            }
            if (uh3.D(j)) {
                l.putLong("user_id", j);
            } else {
                l.putLong("chat_id", -j);
            }
            bw1 bw1Var = new bw1(l);
            bw1Var.Q9 = true;
            qo5 N = launchActivity.N();
            rl3 rl3Var = this.c;
            ((ActionBarLayout) N).U(bw1Var, rl3Var != null || this.d, rl3Var == null);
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
            pdVar.dismiss();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
