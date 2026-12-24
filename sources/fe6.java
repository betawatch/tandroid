// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe6 implements ys7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ gq3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ ef h;

    public /* synthetic */ fe6(LaunchActivity launchActivity, int i, gq3 gq3Var, boolean z, ArrayList arrayList, Uri uri, ef efVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = gq3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = efVar;
    }

    @Override // ys7
    public final void run(long j) {
        ef efVar = this.h;
        String str = LaunchActivity.J1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle m = ax2.m("scrollToTopOnResume", true);
            if (!cn.S1()) {
                j38.f(this.b).k(j38.s, new Object[0]);
            }
            if (km3.D(j)) {
                m.putLong("user_id", j);
            } else {
                m.putLong("chat_id", -j);
            }
            yx1 yx1Var = new yx1(m);
            yx1Var.W9 = true;
            hx5 O = launchActivity.O();
            gq3 gq3Var = this.c;
            ((ActionBarLayout) O).U(yx1Var, gq3Var != null || this.d, gq3Var == null);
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
            tk4.g(e, true);
        }
    }
}
