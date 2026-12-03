// default package

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class d51 extends w22 {
    public final /* synthetic */ byte N4;
    public final /* synthetic */ Object O4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d51(Context context, e eVar, stb stbVar, ap1 ap1Var) {
        super(context, eVar, false, false, true, stbVar);
        this.N4 = (byte) 2;
        this.O4 = ap1Var;
    }

    @Override // w22, wy
    public final void d() {
        int i;
        int i2;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                e51 e51Var = (e51) obj;
                d51 d51Var = e51Var.M;
                if (d51Var != null && d51Var.isShowing()) {
                    Activity parentActivity = e51Var.getParentActivity();
                    i = ((e) e51Var).classGuid;
                    ol.W2(parentActivity, i);
                }
                super.d();
                break;
            case 1:
                bw1 bw1Var = (bw1) obj;
                d51 d51Var2 = bw1Var.Y1;
                if (d51Var2 != null && (d51Var2.isShowing() || this.D1)) {
                    Activity parentActivity2 = bw1Var.getParentActivity();
                    i2 = ((e) bw1Var).classGuid;
                    ol.W2(parentActivity2, i2);
                }
                super.d();
                bw1Var.ia(false, true);
                pu1 pu1Var = bw1Var.m1;
                if (pu1Var != null) {
                    WeakHashMap weakHashMap = knc.a;
                    anc.c(pu1Var);
                    break;
                }
                break;
            case 2:
                super.d();
                ap1 ap1Var = (ap1) obj;
                if (ap1Var != null) {
                    ap1Var.run();
                    break;
                }
                break;
            default:
                super.d();
                break;
        }
    }

    @Override // wy
    public final void p() {
        int i;
        int i2;
        ns1 ns1Var;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                e51 e51Var = (e51) obj;
                d51 d51Var = e51Var.M;
                if (d51Var != null) {
                    d51Var.u(false, false);
                }
                d51 d51Var2 = e51Var.M;
                if (d51Var2 != null && d51Var2.isShowing()) {
                    Activity parentActivity = e51Var.getParentActivity();
                    i = ((e) e51Var).classGuid;
                    ol.W2(parentActivity, i);
                    break;
                }
                break;
            case 1:
                bw1 bw1Var = (bw1) obj;
                boolean z = this.D1;
                boolean Y = this.H1.Y();
                if (!Y) {
                    bw1Var.S3 = false;
                    ns1 ns1Var2 = bw1Var.a0;
                    if (ns1Var2 != null) {
                        if (!z) {
                            ns1Var2.V();
                        }
                        if (bw1Var.a0.getEditField() != null) {
                            bw1Var.a0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    d51 d51Var3 = bw1Var.Y1;
                    if (d51Var3 != null) {
                        d51Var3.u(false, false);
                    }
                    if (Y && (ns1Var = bw1Var.a0) != null && ns1Var.getEditField() != null) {
                        bw1Var.a0.getEditField().requestFocus();
                    }
                    d51 d51Var4 = bw1Var.Y1;
                    if (d51Var4 != null && d51Var4.isShowing()) {
                        Activity parentActivity2 = bw1Var.getParentActivity();
                        i2 = ((e) bw1Var).classGuid;
                        ol.W2(parentActivity2, i2);
                    }
                    bw1Var.ia(false, false);
                    pu1 pu1Var = bw1Var.m1;
                    if (pu1Var != null) {
                        WeakHashMap weakHashMap = knc.a;
                        anc.c(pu1Var);
                        break;
                    }
                }
                break;
            case 3:
                ob8 ob8Var = (ob8) obj;
                d51 d51Var5 = ob8Var.C2;
                if (d51Var5 != null) {
                    d51Var5.u(false, false);
                }
                ga8 ga8Var = ob8Var.V1;
                if (ga8Var != null && ga8Var.getEditField() != null) {
                    ob8Var.V1.getEditField().requestFocus();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d51(e eVar, Activity activity, e eVar2, stb stbVar, byte b) {
        super(activity, eVar2, false, false, true, stbVar);
        this.N4 = b;
        this.O4 = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d51(ob8 ob8Var, Context context, w73 w73Var) {
        super(context, null, false, false, true, w73Var);
        this.N4 = (byte) 3;
        this.O4 = ob8Var;
    }
}
