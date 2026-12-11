// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s66 implements tk7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ am3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ ce h;

    public /* synthetic */ s66(LaunchActivity launchActivity, int i, am3 am3Var, boolean z, ArrayList arrayList, Uri uri, ce ceVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = am3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = ceVar;
    }

    @Override // tk7
    public final void run(long j) {
        ce ceVar = this.h;
        String str = LaunchActivity.D1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle k = ku2.k("scrollToTopOnResume", true);
            if (!am.R1()) {
                ru7.f(this.b).k(ru7.s, new Object[0]);
            }
            if (fi3.D(j)) {
                k.putLong("user_id", j);
            } else {
                k.putLong("chat_id", -j);
            }
            hw1 hw1Var = new hw1(k);
            hw1Var.Q9 = true;
            iq5 N = launchActivity.N();
            am3 am3Var = this.c;
            ((ActionBarLayout) N).T(hw1Var, am3Var != null || this.d, am3Var == null);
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
            ceVar.dismiss();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
