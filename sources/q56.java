// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class q56 implements ak7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ xl3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ wd h;

    public /* synthetic */ q56(LaunchActivity launchActivity, int i, xl3 xl3Var, boolean z, ArrayList arrayList, Uri uri, wd wdVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = xl3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = wdVar;
    }

    @Override // ak7
    public final void run(long j) {
        wd wdVar = this.h;
        String str = LaunchActivity.C1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle k = gu2.k("scrollToTopOnResume", true);
            if (!ul.Q1()) {
                yt7.f(this.b).k(yt7.s, new Object[0]);
            }
            if (ai3.D(j)) {
                k.putLong("user_id", j);
            } else {
                k.putLong("chat_id", -j);
            }
            gw1 gw1Var = new gw1(k);
            gw1Var.Q9 = true;
            fp5 N = launchActivity.N();
            xl3 xl3Var = this.c;
            ((ActionBarLayout) N).U(gw1Var, xl3Var != null || this.d, xl3Var == null);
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
            wdVar.dismiss();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
