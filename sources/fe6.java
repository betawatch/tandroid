// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe6 implements ks7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ eq3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ ef h;

    public /* synthetic */ fe6(LaunchActivity launchActivity, int i, eq3 eq3Var, boolean z, ArrayList arrayList, Uri uri, ef efVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = eq3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = efVar;
    }

    @Override // ks7
    public final void run(long j) {
        ef efVar = this.h;
        String str = LaunchActivity.I1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle m = yw2.m("scrollToTopOnResume", true);
            if (!cn.S1()) {
                v28.f(this.b).k(v28.s, new Object[0]);
            }
            if (im3.D(j)) {
                m.putLong("user_id", j);
            } else {
                m.putLong("chat_id", -j);
            }
            wx1 wx1Var = new wx1(m);
            wx1Var.W9 = true;
            dx5 O = launchActivity.O();
            eq3 eq3Var = this.c;
            ((ActionBarLayout) O).U(wx1Var, eq3Var != null || this.d, eq3Var == null);
        } else {
            ArrayList arrayList = this.e;
            launchActivity.a0 = arrayList;
            if (arrayList == null) {
                arrayList = new ArrayList();
                launchActivity.a0 = arrayList;
            }
            arrayList.add(0, this.f);
            launchActivity.k0(true);
        }
        try {
            efVar.dismiss();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
