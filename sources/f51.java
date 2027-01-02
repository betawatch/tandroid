// default package

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f51 extends f12 {
    public final /* synthetic */ byte Q4;
    public final /* synthetic */ Object R4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f51(Context context, e eVar, ave aveVar, ko1 ko1Var) {
        super(context, eVar, false, false, true, aveVar);
        this.Q4 = (byte) 2;
        this.R4 = ko1Var;
    }

    @Override // f12, sz
    public final void d() {
        int i;
        int i2;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                g51 g51Var = (g51) obj;
                f51 f51Var = g51Var.P;
                if (f51Var != null && f51Var.isShowing()) {
                    Activity parentActivity = g51Var.getParentActivity();
                    i = ((e) g51Var).classGuid;
                    pm.a3(parentActivity, i);
                }
                super.d();
                break;
            case 1:
                ku1 ku1Var = (ku1) obj;
                f51 f51Var2 = ku1Var.c2;
                if (f51Var2 != null && (f51Var2.isShowing() || this.G1)) {
                    Activity parentActivity2 = ku1Var.getParentActivity();
                    i2 = ((e) ku1Var).classGuid;
                    pm.a3(parentActivity2, i2);
                }
                super.d();
                ku1Var.ta(false, true);
                it1 it1Var = ku1Var.q1;
                if (it1Var != null) {
                    WeakHashMap weakHashMap = eqf.a;
                    upf.c(it1Var);
                    break;
                }
                break;
            case 2:
                super.d();
                ko1 ko1Var = (ko1) obj;
                if (ko1Var != null) {
                    ko1Var.run();
                    break;
                }
                break;
            default:
                super.d();
                break;
        }
    }

    @Override // sz
    public final void p() {
        int i;
        int i2;
        pr1 pr1Var;
        byte b = this.Q4;
        Object obj = this.R4;
        switch (b) {
            case 0:
                g51 g51Var = (g51) obj;
                f51 f51Var = g51Var.P;
                if (f51Var != null) {
                    f51Var.u(false, false);
                }
                f51 f51Var2 = g51Var.P;
                if (f51Var2 != null && f51Var2.isShowing()) {
                    Activity parentActivity = g51Var.getParentActivity();
                    i = ((e) g51Var).classGuid;
                    pm.a3(parentActivity, i);
                    break;
                }
                break;
            case 1:
                ku1 ku1Var = (ku1) obj;
                boolean z = this.G1;
                boolean Y = this.K1.Y();
                if (!Y) {
                    ku1Var.W3 = false;
                    pr1 pr1Var2 = ku1Var.e0;
                    if (pr1Var2 != null) {
                        if (!z) {
                            pr1Var2.W();
                        }
                        if (ku1Var.e0.getEditField() != null) {
                            ku1Var.e0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    f51 f51Var3 = ku1Var.c2;
                    if (f51Var3 != null) {
                        f51Var3.u(false, false);
                    }
                    if (Y && (pr1Var = ku1Var.e0) != null && pr1Var.getEditField() != null) {
                        ku1Var.e0.getEditField().requestFocus();
                    }
                    f51 f51Var4 = ku1Var.c2;
                    if (f51Var4 != null && f51Var4.isShowing()) {
                        Activity parentActivity2 = ku1Var.getParentActivity();
                        i2 = ((e) ku1Var).classGuid;
                        pm.a3(parentActivity2, i2);
                    }
                    ku1Var.ta(false, false);
                    it1 it1Var = ku1Var.q1;
                    if (it1Var != null) {
                        WeakHashMap weakHashMap = eqf.a;
                        upf.c(it1Var);
                        break;
                    }
                }
                break;
            case 3:
                f98 f98Var = (f98) obj;
                f51 f51Var5 = f98Var.m2;
                if (f51Var5 != null) {
                    f51Var5.u(false, false);
                }
                d88 d88Var = f98Var.F1;
                if (d88Var != null && d88Var.getEditField() != null) {
                    f98Var.F1.getEditField().requestFocus();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f51(e eVar, Activity activity, e eVar2, ave aveVar, byte b) {
        super(activity, eVar2, false, false, true, aveVar);
        this.Q4 = b;
        this.R4 = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f51(f98 f98Var, Context context, e53 e53Var) {
        super(context, null, false, false, true, e53Var);
        this.Q4 = (byte) 3;
        this.R4 = f98Var;
    }
}
