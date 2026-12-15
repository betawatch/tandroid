// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o76 implements ql7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ nm3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ de h;

    public /* synthetic */ o76(LaunchActivity launchActivity, int i, nm3 nm3Var, boolean z, ArrayList arrayList, Uri uri, de deVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = nm3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = deVar;
    }

    @Override // ql7
    public final void run(long j) {
        de deVar = this.h;
        String str = LaunchActivity.D1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle j2 = zu2.j("scrollToTopOnResume", true);
            if (!bm.R1()) {
                ov7.f(this.b).k(ov7.s, new Object[0]);
            }
            if (ri3.D(j)) {
                j2.putLong("user_id", j);
            } else {
                j2.putLong("chat_id", -j);
            }
            gw1 gw1Var = new gw1(j2);
            gw1Var.Q9 = true;
            dr5 N = launchActivity.N();
            nm3 nm3Var = this.c;
            ((ActionBarLayout) N).T(gw1Var, nm3Var != null || this.d, nm3Var == null);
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
            zf4.g(e, true);
        }
    }
}
