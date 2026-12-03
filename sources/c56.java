// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c56 implements jj7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ sl3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ qd h;

    public /* synthetic */ c56(LaunchActivity launchActivity, int i, sl3 sl3Var, boolean z, ArrayList arrayList, Uri uri, qd qdVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = sl3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = qdVar;
    }

    @Override // jj7
    public final void run(long j) {
        qd qdVar = this.h;
        String str = LaunchActivity.C1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle k = zt2.k("scrollToTopOnResume", true);
            if (!pl.Q1()) {
                es7.f(this.b).k(es7.s, new Object[0]);
            }
            if (vh3.D(j)) {
                k.putLong("user_id", j);
            } else {
                k.putLong("chat_id", -j);
            }
            cw1 cw1Var = new cw1(k);
            cw1Var.Q9 = true;
            so5 N = launchActivity.N();
            sl3 sl3Var = this.c;
            ((ActionBarLayout) N).U(cw1Var, sl3Var != null || this.d, sl3Var == null);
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
            ve4.g(e, true);
        }
    }
}
