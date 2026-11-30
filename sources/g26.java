// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g26 implements mg7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ dk3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ hd h;

    public /* synthetic */ g26(LaunchActivity launchActivity, int i, dk3 dk3Var, boolean z, ArrayList arrayList, Uri uri, hd hdVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = dk3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = hdVar;
    }

    @Override // mg7
    public final void run(long j) {
        hd hdVar = this.h;
        String str = LaunchActivity.C1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle l = ks2.l("scrollToTopOnResume", true);
            if (!gl.P1()) {
                ep7.f(this.b).k(ep7.s, new Object[0]);
            }
            if (fg3.D(j)) {
                l.putLong("user_id", j);
            } else {
                l.putLong("chat_id", -j);
            }
            cv1 cv1Var = new cv1(l);
            cv1Var.P9 = true;
            vl5 N = launchActivity.N();
            dk3 dk3Var = this.c;
            ((ActionBarLayout) N).U(cv1Var, dk3Var != null || this.d, dk3Var == null);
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
            yc4.g(e, true);
        }
    }
}
