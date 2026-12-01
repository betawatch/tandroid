// default package

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class r41 extends j22 {
    public final /* synthetic */ byte N4;
    public final /* synthetic */ Object O4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r41(Context context, e eVar, ysb ysbVar, no1 no1Var) {
        super(context, eVar, false, false, true, ysbVar);
        this.N4 = (byte) 2;
        this.O4 = no1Var;
    }

    @Override // j22, jy
    public final void d() {
        int i;
        int i2;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                s41 s41Var = (s41) obj;
                r41 r41Var = s41Var.M;
                if (r41Var != null && r41Var.isShowing()) {
                    Activity parentActivity = s41Var.getParentActivity();
                    i = ((e) s41Var).classGuid;
                    gl.W2(parentActivity, i);
                }
                super.d();
                break;
            case 1:
                ov1 ov1Var = (ov1) obj;
                r41 r41Var2 = ov1Var.Y1;
                if (r41Var2 != null && (r41Var2.isShowing() || this.D1)) {
                    Activity parentActivity2 = ov1Var.getParentActivity();
                    i2 = ((e) ov1Var).classGuid;
                    gl.W2(parentActivity2, i2);
                }
                super.d();
                ov1Var.ha(false, true);
                cu1 cu1Var = ov1Var.m1;
                if (cu1Var != null) {
                    WeakHashMap weakHashMap = lmc.a;
                    bmc.c(cu1Var);
                    break;
                }
                break;
            case 2:
                super.d();
                no1 no1Var = (no1) obj;
                if (no1Var != null) {
                    no1Var.run();
                    break;
                }
                break;
            default:
                super.d();
                break;
        }
    }

    @Override // jy
    public final void p() {
        int i;
        int i2;
        as1 as1Var;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                s41 s41Var = (s41) obj;
                r41 r41Var = s41Var.M;
                if (r41Var != null) {
                    r41Var.u(false, false);
                }
                r41 r41Var2 = s41Var.M;
                if (r41Var2 != null && r41Var2.isShowing()) {
                    Activity parentActivity = s41Var.getParentActivity();
                    i = ((e) s41Var).classGuid;
                    gl.W2(parentActivity, i);
                    break;
                }
                break;
            case 1:
                ov1 ov1Var = (ov1) obj;
                boolean z = this.D1;
                boolean Y = this.H1.Y();
                if (!Y) {
                    ov1Var.S3 = false;
                    as1 as1Var2 = ov1Var.a0;
                    if (as1Var2 != null) {
                        if (!z) {
                            as1Var2.V();
                        }
                        if (ov1Var.a0.getEditField() != null) {
                            ov1Var.a0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    r41 r41Var3 = ov1Var.Y1;
                    if (r41Var3 != null) {
                        r41Var3.u(false, false);
                    }
                    if (Y && (as1Var = ov1Var.a0) != null && as1Var.getEditField() != null) {
                        ov1Var.a0.getEditField().requestFocus();
                    }
                    r41 r41Var4 = ov1Var.Y1;
                    if (r41Var4 != null && r41Var4.isShowing()) {
                        Activity parentActivity2 = ov1Var.getParentActivity();
                        i2 = ((e) ov1Var).classGuid;
                        gl.W2(parentActivity2, i2);
                    }
                    ov1Var.ha(false, false);
                    cu1 cu1Var = ov1Var.m1;
                    if (cu1Var != null) {
                        WeakHashMap weakHashMap = lmc.a;
                        bmc.c(cu1Var);
                        break;
                    }
                }
                break;
            case 3:
                xa8 xa8Var = (xa8) obj;
                r41 r41Var5 = xa8Var.y2;
                if (r41Var5 != null) {
                    r41Var5.u(false, false);
                }
                p98 p98Var = xa8Var.R1;
                if (p98Var != null && p98Var.getEditField() != null) {
                    xa8Var.R1.getEditField().requestFocus();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r41(e eVar, Activity activity, e eVar2, ysb ysbVar, byte b) {
        super(activity, eVar2, false, false, true, ysbVar);
        this.N4 = b;
        this.O4 = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r41(xa8 xa8Var, Context context, d73 d73Var) {
        super(context, null, false, false, true, d73Var);
        this.N4 = (byte) 3;
        this.O4 = xa8Var;
    }
}
