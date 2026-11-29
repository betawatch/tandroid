// default package

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r36 implements ne7 {
    public final /* synthetic */ hi5 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ e c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Integer e;
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ LaunchActivity h;

    public r36(LaunchActivity launchActivity, hi5 hi5Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = hi5Var;
        this.b = str;
        this.c = eVar;
        this.d = j;
        this.e = num;
        this.f = bundle;
    }

    @Override // ne7
    public final void a() {
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            jk.r0((e) b10.g(1, launchActivity.e0), null, nd6.M0(2131748797, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // ne7
    public final void l(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (launchActivity.isFinishing()) {
            return;
        }
        String str = this.b;
        long j = this.d;
        e eVar = this.c;
        if (str == null || !(eVar instanceof zv1) || ((zv1) eVar).a() != j) {
            if (eVar instanceof zv1) {
                zv1 zv1Var = (zv1) eVar;
                if (zv1Var.a() == j && this.e == null) {
                    hm.A3(5.0f, zv1Var.A0, null);
                    xx0.E.a();
                    ns1 ns1Var = zv1Var.a0;
                    for (int i = 0; i < ns1Var.getChildCount(); i++) {
                        hm.A3(5.0f, ns1Var.getChildAt(i), null);
                    }
                    a actionBar = zv1Var.getActionBar();
                    for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                        hm.A3(5.0f, actionBar.getChildAt(i2), null);
                    }
                }
            }
            eVar = new zv1(this.f);
            ((ActionBarLayout) launchActivity.N()).S(eVar);
        }
        hm.d3(new gc7(this, this.b, this.d, eVar, (byte) 13), 150L);
    }
}
