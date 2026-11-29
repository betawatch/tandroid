// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b36 implements ih7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ bl3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ ie h;

    public /* synthetic */ b36(LaunchActivity launchActivity, int i, bl3 bl3Var, boolean z, ArrayList arrayList, Uri uri, ie ieVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = bl3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = ieVar;
    }

    @Override // ih7
    public final void run(long j) {
        ie ieVar = this.h;
        String str = LaunchActivity.C1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle l = ht2.l("scrollToTopOnResume", true);
            if (!hm.O1()) {
                op7.f(this.b).k(op7.s, new Object[0]);
            }
            if (fh3.D(j)) {
                l.putLong("user_id", j);
            } else {
                l.putLong("chat_id", -j);
            }
            zv1 zv1Var = new zv1(l);
            zv1Var.P9 = true;
            qm5 N = launchActivity.N();
            bl3 bl3Var = this.c;
            ((ActionBarLayout) N).U(zv1Var, bl3Var != null || this.d, bl3Var == null);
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
            ieVar.dismiss();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
