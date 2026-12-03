// default package

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q56 implements ng7 {
    public final /* synthetic */ nk5 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ e c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Integer e;
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ LaunchActivity h;

    public q56(LaunchActivity launchActivity, nk5 nk5Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = nk5Var;
        this.b = str;
        this.c = eVar;
        this.d = j;
        this.e = num;
        this.f = bundle;
    }

    @Override // ng7
    public final void a() {
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            qj.r0((e) z00.g(1, launchActivity.e0), null, of6.M0(2131748821, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // ng7
    public final void m(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            ue4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (launchActivity.isFinishing()) {
            return;
        }
        String str = this.b;
        long j = this.d;
        e eVar = this.c;
        if (str == null || !(eVar instanceof bw1) || ((bw1) eVar).a() != j) {
            if (eVar instanceof bw1) {
                bw1 bw1Var = (bw1) eVar;
                if (bw1Var.a() == j && this.e == null) {
                    ol.B3(5.0f, bw1Var.A0, null);
                    vx0.E.a();
                    ns1 ns1Var = bw1Var.a0;
                    for (int i = 0; i < ns1Var.getChildCount(); i++) {
                        ol.B3(5.0f, ns1Var.getChildAt(i), null);
                    }
                    a actionBar = bw1Var.getActionBar();
                    for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                        ol.B3(5.0f, actionBar.getChildAt(i2), null);
                    }
                }
            }
            eVar = new bw1(this.f);
            ((ActionBarLayout) launchActivity.N()).S(eVar);
        }
        ol.e3(new ee7(this, this.b, this.d, eVar, (byte) 13), 150L);
    }
}
