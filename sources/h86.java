// default package

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class h86 implements wi7 {
    public final /* synthetic */ x76 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ e c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Integer e;
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ LaunchActivity h;

    public h86(LaunchActivity launchActivity, x76 x76Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = x76Var;
        this.b = str;
        this.c = eVar;
        this.d = j;
        this.e = num;
        this.f = bundle;
    }

    @Override // wi7
    public final void a() {
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            dk.r0((e) o40.h(1, launchActivity.e0), null, fi6.M0(2131748796, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // wi7
    public final void m(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (launchActivity.isFinishing()) {
            return;
        }
        String str = this.b;
        long j = this.d;
        e eVar = this.c;
        if (str == null || !(eVar instanceof gw1) || ((gw1) eVar).a() != j) {
            if (eVar instanceof gw1) {
                gw1 gw1Var = (gw1) eVar;
                if (gw1Var.a() == j && this.e == null) {
                    bm.D3(5.0f, gw1Var.A0, null);
                    gy0.E.a();
                    ws1 ws1Var = gw1Var.a0;
                    for (int i = 0; i < ws1Var.getChildCount(); i++) {
                        bm.D3(5.0f, ws1Var.getChildAt(i), null);
                    }
                    a actionBar = gw1Var.getActionBar();
                    for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                        bm.D3(5.0f, actionBar.getChildAt(i2), null);
                    }
                }
            }
            eVar = new gw1(this.f);
            ((ActionBarLayout) launchActivity.N()).R(eVar);
        }
        bm.g3(new og7(this, this.b, this.d, eVar, (byte) 13), 150L);
    }
}
