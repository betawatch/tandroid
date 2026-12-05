// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l56 implements uj7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ rl3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ qd h;

    public /* synthetic */ l56(LaunchActivity launchActivity, int i, rl3 rl3Var, boolean z, ArrayList arrayList, Uri uri, qd qdVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = rl3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = qdVar;
    }

    @Override // uj7
    public final void run(long j) {
        qd qdVar = this.h;
        String str = LaunchActivity.C1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle l = zt2.l("scrollToTopOnResume", true);
            if (!pl.Q1()) {
                rt7.f(this.b).k(rt7.s, new Object[0]);
            }
            if (uh3.D(j)) {
                l.putLong("user_id", j);
            } else {
                l.putLong("chat_id", -j);
            }
            bw1 bw1Var = new bw1(l);
            bw1Var.Q9 = true;
            zo5 N = launchActivity.N();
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
            qdVar.dismiss();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
