// default package

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class u46 implements qi7 {
    public final /* synthetic */ LaunchActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ jl3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ Uri f;
    public final /* synthetic */ bf h;

    public /* synthetic */ u46(LaunchActivity launchActivity, int i, jl3 jl3Var, boolean z, ArrayList arrayList, Uri uri, bf bfVar) {
        this.a = launchActivity;
        this.b = i;
        this.c = jl3Var;
        this.d = z;
        this.e = arrayList;
        this.f = uri;
        this.h = bfVar;
    }

    @Override // qi7
    public final void run(long j) {
        bf bfVar = this.h;
        String str = LaunchActivity.I1;
        LaunchActivity launchActivity = this.a;
        if (j != 0) {
            Bundle m = os2.m("scrollToTopOnResume", true);
            if (!pm.S1()) {
                ws7.f(this.b).k(ws7.s, new Object[0]);
            }
            if (nth.D(j)) {
                m.putLong("user_id", j);
            } else {
                m.putLong("chat_id", -j);
            }
            wu1 wu1Var = new wu1(m);
            wu1Var.X9 = true;
            fo5 O = launchActivity.O();
            jl3 jl3Var = this.c;
            ((ActionBarLayout) O).U(wu1Var, jl3Var != null || this.d, jl3Var == null);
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
            bfVar.dismiss();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
