// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j36 implements ph7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ gk3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ id h;

    public /* synthetic */ j36(LaunchActivity launchActivity, int i, gk3 gk3Var, boolean z, ArrayList arrayList, Uri uri, id idVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = gk3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = idVar;
    }

    @Override // ph7
    public final void run(long j) {
        id idVar = this.h;
        String str = LaunchActivity.C1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle l = ls2.l("scrollToTopOnResume", true);
            if (!hl.P1()) {
                lq7.f(this.b).k(lq7.s, new Object[0]);
            }
            if (ig3.D(j)) {
                l.putLong("user_id", j);
            } else {
                l.putLong("chat_id", -j);
            }
            cv1 cv1Var = new cv1(l);
            cv1Var.Q9 = true;
            zm5 N = launchActivity.N();
            gk3 gk3Var = this.c;
            ((ActionBarLayout) N).U(cv1Var, gk3Var != null || this.d, gk3Var == null);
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
            idVar.dismiss();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
