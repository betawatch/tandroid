// default package

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class re6 implements zp7 {
    public final /* synthetic */ hc6 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ e c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Integer e;
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ LaunchActivity h;

    public re6(LaunchActivity launchActivity, hc6 hc6Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = hc6Var;
        this.b = str;
        this.c = eVar;
        this.d = j;
        this.e = num;
        this.f = bundle;
    }

    @Override // zp7
    public final void a() {
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            dl.r0((e) w50.g(1, launchActivity.h0), null, qo6.M0(2131748717, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // zp7
    public final void b() {
        try {
            this.a.run();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (launchActivity.isFinishing()) {
            return;
        }
        String str = this.b;
        long j = this.d;
        e eVar = this.c;
        if (str == null || !(eVar instanceof rx1) || ((rx1) eVar).a() != j) {
            if (eVar instanceof rx1) {
                rx1 rx1Var = (rx1) eVar;
                if (rx1Var.a() == j && this.e == null) {
                    an.F3(5.0f, rx1Var.E0, null);
                    oz0.H.a();
                    eu1 eu1Var = rx1Var.e0;
                    for (int i = 0; i < eu1Var.getChildCount(); i++) {
                        an.F3(5.0f, eu1Var.getChildAt(i), null);
                    }
                    a actionBar = rx1Var.getActionBar();
                    for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                        an.F3(5.0f, actionBar.getChildAt(i2), null);
                    }
                }
            }
            eVar = new rx1(this.f);
            ((ActionBarLayout) launchActivity.O()).S(eVar);
        }
        an.i3(new sn7(this, this.b, this.d, eVar, (byte) 13), 150L);
    }
}
