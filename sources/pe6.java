// default package

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pe6 implements lp7 {
    public final /* synthetic */ fc6 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ e c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Integer e;
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ LaunchActivity h;

    public pe6(LaunchActivity launchActivity, fc6 fc6Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = fc6Var;
        this.b = str;
        this.c = eVar;
        this.d = j;
        this.e = num;
        this.f = bundle;
    }

    @Override // lp7
    public final void a() {
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            dl.r0((e) w50.g(1, launchActivity.h0), null, oo6.M0(2131748717, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // lp7
    public final void b() {
        try {
            this.a.run();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (launchActivity.isFinishing()) {
            return;
        }
        String str = this.b;
        long j = this.d;
        e eVar = this.c;
        if (str == null || !(eVar instanceof qx1) || ((qx1) eVar).a() != j) {
            if (eVar instanceof qx1) {
                qx1 qx1Var = (qx1) eVar;
                if (qx1Var.a() == j && this.e == null) {
                    an.F3(5.0f, qx1Var.E0, null);
                    oz0.H.a();
                    du1 du1Var = qx1Var.e0;
                    for (int i = 0; i < du1Var.getChildCount(); i++) {
                        an.F3(5.0f, du1Var.getChildAt(i), null);
                    }
                    a actionBar = qx1Var.getActionBar();
                    for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                        an.F3(5.0f, actionBar.getChildAt(i2), null);
                    }
                }
            }
            eVar = new qx1(this.f);
            ((ActionBarLayout) launchActivity.O()).S(eVar);
        }
        an.i3(new dn7(this, this.b, this.d, eVar, (byte) 13), 150L);
    }
}
