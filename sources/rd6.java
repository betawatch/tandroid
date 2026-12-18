// default package

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rd6 implements to7 {
    public final /* synthetic */ xb6 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ e c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Integer e;
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ LaunchActivity h;

    public rd6(LaunchActivity launchActivity, xb6 xb6Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = xb6Var;
        this.b = str;
        this.c = eVar;
        this.d = j;
        this.e = num;
        this.f = bundle;
    }

    @Override // to7
    public final void a() {
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            ek.r0((e) y40.g(1, launchActivity.h0), null, on6.M0(2131748760, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // to7
    public final void i(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (launchActivity.isFinishing()) {
            return;
        }
        String str = this.b;
        long j = this.d;
        e eVar = this.c;
        if (str == null || !(eVar instanceof zw1) || ((zw1) eVar).a() != j) {
            if (eVar instanceof zw1) {
                zw1 zw1Var = (zw1) eVar;
                if (zw1Var.a() == j && this.e == null) {
                    cm.D3(5.0f, zw1Var.D0, null);
                    uy0.H.a();
                    ot1 ot1Var = zw1Var.d0;
                    for (int i = 0; i < ot1Var.getChildCount(); i++) {
                        cm.D3(5.0f, ot1Var.getChildAt(i), null);
                    }
                    a actionBar = zw1Var.getActionBar();
                    for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                        cm.D3(5.0f, actionBar.getChildAt(i2), null);
                    }
                }
            }
            eVar = new zw1(this.f);
            ((ActionBarLayout) launchActivity.N()).R(eVar);
        }
        cm.g3(new jm7(this, this.b, this.d, eVar, (byte) 13), 150L);
    }
}
