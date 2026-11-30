// default package

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g41 extends s12 {
    public final /* synthetic */ byte H4;
    public final /* synthetic */ Object I4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g41(Context context, e eVar, trb trbVar, io1 io1Var) {
        super(context, eVar, false, false, true, trbVar);
        this.H4 = (byte) 2;
        this.I4 = io1Var;
    }

    @Override // s12, nx0
    public final void H() {
        int i;
        int i2;
        byte b = this.H4;
        Object obj = this.I4;
        switch (b) {
            case 0:
                h41 h41Var = (h41) obj;
                g41 g41Var = h41Var.M;
                if (g41Var != null && g41Var.isShowing()) {
                    Activity parentActivity = h41Var.getParentActivity();
                    i = ((e) h41Var).classGuid;
                    hl.W2(parentActivity, i);
                }
                super.H();
                break;
            case 1:
                cv1 cv1Var = (cv1) obj;
                g41 g41Var2 = cv1Var.Y1;
                if (g41Var2 != null && (g41Var2.isShowing() || this.r2)) {
                    Activity parentActivity2 = cv1Var.getParentActivity();
                    i2 = ((e) cv1Var).classGuid;
                    hl.W2(parentActivity2, i2);
                }
                super.H();
                cv1Var.ha(false, true);
                qt1 qt1Var = cv1Var.m1;
                if (qt1Var != null) {
                    WeakHashMap weakHashMap = hlc.a;
                    xkc.c(qt1Var);
                    break;
                }
                break;
            case 2:
                super.H();
                io1 io1Var = (io1) obj;
                if (io1Var != null) {
                    io1Var.run();
                    break;
                }
                break;
            default:
                super.H();
                break;
        }
    }

    @Override // nx0
    public final void l0() {
        int i;
        int i2;
        pr1 pr1Var;
        byte b = this.H4;
        Object obj = this.I4;
        switch (b) {
            case 0:
                h41 h41Var = (h41) obj;
                g41 g41Var = h41Var.M;
                if (g41Var != null) {
                    g41Var.w0(false);
                }
                g41 g41Var2 = h41Var.M;
                if (g41Var2 != null && g41Var2.isShowing()) {
                    Activity parentActivity = h41Var.getParentActivity();
                    i = ((e) h41Var).classGuid;
                    hl.W2(parentActivity, i);
                    break;
                }
                break;
            case 1:
                cv1 cv1Var = (cv1) obj;
                boolean z = this.r2;
                boolean N = this.v2.N();
                if (!N) {
                    cv1Var.S3 = false;
                    pr1 pr1Var2 = cv1Var.a0;
                    if (pr1Var2 != null) {
                        if (!z) {
                            pr1Var2.U();
                        }
                        if (cv1Var.a0.getEditField() != null) {
                            cv1Var.a0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    g41 g41Var3 = cv1Var.Y1;
                    if (g41Var3 != null) {
                        g41Var3.w0(false);
                    }
                    if (N && (pr1Var = cv1Var.a0) != null && pr1Var.getEditField() != null) {
                        cv1Var.a0.getEditField().requestFocus();
                    }
                    g41 g41Var4 = cv1Var.Y1;
                    if (g41Var4 != null && g41Var4.isShowing()) {
                        Activity parentActivity2 = cv1Var.getParentActivity();
                        i2 = ((e) cv1Var).classGuid;
                        hl.W2(parentActivity2, i2);
                    }
                    cv1Var.ha(false, false);
                    qt1 qt1Var = cv1Var.m1;
                    if (qt1Var != null) {
                        WeakHashMap weakHashMap = hlc.a;
                        xkc.c(qt1Var);
                        break;
                    }
                }
                break;
            case 3:
                t98 t98Var = (t98) obj;
                g41 g41Var5 = t98Var.y2;
                if (g41Var5 != null) {
                    g41Var5.w0(false);
                }
                m88 m88Var = t98Var.R1;
                if (m88Var != null && m88Var.getEditField() != null) {
                    t98Var.R1.getEditField().requestFocus();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g41(e eVar, Activity activity, e eVar2, trb trbVar, byte b) {
        super(activity, eVar2, false, false, true, trbVar);
        this.H4 = b;
        this.I4 = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g41(t98 t98Var, Context context, j63 j63Var) {
        super(context, null, false, false, true, j63Var);
        this.H4 = (byte) 3;
        this.I4 = t98Var;
    }
}
