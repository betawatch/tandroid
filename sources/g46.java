// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g46 implements pi7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ yk3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ hd h;

    public /* synthetic */ g46(LaunchActivity launchActivity, int i, yk3 yk3Var, boolean z, ArrayList arrayList, Uri uri, hd hdVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = yk3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = hdVar;
    }

    @Override // pi7
    public final void run(long j) {
        hd hdVar = this.h;
        String str = LaunchActivity.C1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle l = et2.l("scrollToTopOnResume", true);
            if (!gl.P1()) {
                or7.f(this.b).k(or7.s, new Object[0]);
            }
            if (bh3.D(j)) {
                l.putLong("user_id", j);
            } else {
                l.putLong("chat_id", -j);
            }
            ov1 ov1Var = new ov1(l);
            ov1Var.Q9 = true;
            wn5 N = launchActivity.N();
            yk3 yk3Var = this.c;
            ((ActionBarLayout) N).U(ov1Var, yk3Var != null || this.d, yk3Var == null);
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
            hdVar.dismiss();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
