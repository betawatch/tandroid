// default package

import android.os.Bundle;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class o76 implements mi7 {
    public final /* synthetic */ g76 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ e c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Integer e;
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ LaunchActivity h;

    public o76(LaunchActivity launchActivity, g76 g76Var, String str, e eVar, long j, Integer num, Bundle bundle) {
        this.h = launchActivity;
        this.a = g76Var;
        this.b = str;
        this.c = eVar;
        this.d = j;
        this.e = num;
        this.f = bundle;
    }

    @Override // mi7
    public final void a() {
        LaunchActivity launchActivity = this.h;
        if (!launchActivity.isFinishing()) {
            dk.r0((e) k10.g(1, launchActivity.e0), null, kh6.M0(2131748813, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // mi7
    public final void m(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            mf4.g(e, true);
        }
        LaunchActivity launchActivity = this.h;
        if (launchActivity.isFinishing()) {
            return;
        }
        String str = this.b;
        long j = this.d;
        e eVar = this.c;
        if (str == null || !(eVar instanceof kw1) || ((kw1) eVar).a() != j) {
            if (eVar instanceof kw1) {
                kw1 kw1Var = (kw1) eVar;
                if (kw1Var.a() == j && this.e == null) {
                    bm.D3(5.0f, kw1Var.A0, null);
                    gy0.E.a();
                    ys1 ys1Var = kw1Var.a0;
                    for (int i = 0; i < ys1Var.getChildCount(); i++) {
                        bm.D3(5.0f, ys1Var.getChildAt(i), null);
                    }
                    a actionBar = kw1Var.getActionBar();
                    for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                        bm.D3(5.0f, actionBar.getChildAt(i2), null);
                    }
                }
            }
            eVar = new kw1(this.f);
            ((ActionBarLayout) launchActivity.N()).S(eVar);
        }
        bm.g3(new eg7(this, this.b, this.d, eVar, (byte) 13), 150L);
    }
}
