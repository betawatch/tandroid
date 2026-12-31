// default package

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l51 extends s12 {
    public final /* synthetic */ byte Q4;
    public final /* synthetic */ Object R4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l51(Context context, e eVar, wue wueVar, ro1 ro1Var) {
        super(context, eVar, false, false, true, wueVar);
        this.Q4 = (byte) 2;
        this.R4 = ro1Var;
    }

    @Override // s12, tz
    public final void d() {
        int i;
        int i2;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                m51 m51Var = (m51) obj;
                l51 l51Var = m51Var.P;
                if (l51Var != null && l51Var.isShowing()) {
                    Activity parentActivity = m51Var.getParentActivity();
                    i = ((e) m51Var).classGuid;
                    pm.a3(parentActivity, i);
                }
                super.d();
                break;
            case 1:
                wu1 wu1Var = (wu1) obj;
                l51 l51Var2 = wu1Var.c2;
                if (l51Var2 != null && (l51Var2.isShowing() || this.G1)) {
                    Activity parentActivity2 = wu1Var.getParentActivity();
                    i2 = ((e) wu1Var).classGuid;
                    pm.a3(parentActivity2, i2);
                }
                super.d();
                wu1Var.ta(false, true);
                st1 st1Var = wu1Var.q1;
                if (st1Var != null) {
                    WeakHashMap weakHashMap = fqf.a;
                    vpf.c(st1Var);
                    break;
                }
                break;
            case 2:
                super.d();
                ro1 ro1Var = (ro1) obj;
                if (ro1Var != null) {
                    ro1Var.run();
                    break;
                }
                break;
            default:
                super.d();
                break;
        }
    }

    @Override // tz
    public final void p() {
        int i;
        int i2;
        xr1 xr1Var;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                m51 m51Var = (m51) obj;
                l51 l51Var = m51Var.P;
                if (l51Var != null) {
                    l51Var.u(false, false);
                }
                l51 l51Var2 = m51Var.P;
                if (l51Var2 != null && l51Var2.isShowing()) {
                    Activity parentActivity = m51Var.getParentActivity();
                    i = ((e) m51Var).classGuid;
                    pm.a3(parentActivity, i);
                    break;
                }
                break;
            case 1:
                wu1 wu1Var = (wu1) obj;
                boolean z = this.G1;
                boolean Y = this.K1.Y();
                if (!Y) {
                    wu1Var.W3 = false;
                    xr1 xr1Var2 = wu1Var.e0;
                    if (xr1Var2 != null) {
                        if (!z) {
                            xr1Var2.W();
                        }
                        if (wu1Var.e0.getEditField() != null) {
                            wu1Var.e0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    l51 l51Var3 = wu1Var.c2;
                    if (l51Var3 != null) {
                        l51Var3.u(false, false);
                    }
                    if (Y && (xr1Var = wu1Var.e0) != null && xr1Var.getEditField() != null) {
                        wu1Var.e0.getEditField().requestFocus();
                    }
                    l51 l51Var4 = wu1Var.c2;
                    if (l51Var4 != null && l51Var4.isShowing()) {
                        Activity parentActivity2 = wu1Var.getParentActivity();
                        i2 = ((e) wu1Var).classGuid;
                        pm.a3(parentActivity2, i2);
                    }
                    wu1Var.ta(false, false);
                    st1 st1Var = wu1Var.q1;
                    if (st1Var != null) {
                        WeakHashMap weakHashMap = fqf.a;
                        vpf.c(st1Var);
                        break;
                    }
                }
                break;
            case 3:
                xb8 xb8Var = (xb8) obj;
                l51 l51Var5 = xb8Var.m2;
                if (l51Var5 != null) {
                    l51Var5.u(false, false);
                }
                wa8 wa8Var = xb8Var.F1;
                if (wa8Var != null && wa8Var.getEditField() != null) {
                    xb8Var.F1.getEditField().requestFocus();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l51(e eVar, Activity activity, e eVar2, wue wueVar, byte b) {
        super(activity, eVar2, false, false, true, wueVar);
        this.Q4 = b;
        this.R4 = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l51(xb8 xb8Var, Context context, j63 j63Var) {
        super(context, null, false, false, true, j63Var);
        this.Q4 = (byte) 3;
        this.R4 = xb8Var;
    }
}
