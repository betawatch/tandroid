// default package

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class o51 extends b32 {
    public final /* synthetic */ byte N4;
    public final /* synthetic */ Object O4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o51(Context context, e eVar, yxb yxbVar, hp1 hp1Var) {
        super(context, eVar, false, false, true, yxbVar);
        this.N4 = (byte) 2;
        this.O4 = hp1Var;
    }

    @Override // b32, hz
    public final void d() {
        int i;
        int i2;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                p51 p51Var = (p51) obj;
                o51 o51Var = p51Var.M;
                if (o51Var != null && o51Var.isShowing()) {
                    Activity parentActivity = p51Var.getParentActivity();
                    i = ((e) p51Var).classGuid;
                    bm.Y2(parentActivity, i);
                }
                super.d();
                break;
            case 1:
                gw1 gw1Var = (gw1) obj;
                o51 o51Var2 = gw1Var.Y1;
                if (o51Var2 != null && (o51Var2.isShowing() || this.D1)) {
                    Activity parentActivity2 = gw1Var.getParentActivity();
                    i2 = ((e) gw1Var).classGuid;
                    bm.Y2(parentActivity2, i2);
                }
                super.d();
                gw1Var.fa(false, true);
                uu1 uu1Var = gw1Var.m1;
                if (uu1Var != null) {
                    WeakHashMap weakHashMap = rrc.a;
                    hrc.c(uu1Var);
                    break;
                }
                break;
            case 2:
                super.d();
                hp1 hp1Var = (hp1) obj;
                if (hp1Var != null) {
                    hp1Var.run();
                    break;
                }
                break;
            default:
                super.d();
                break;
        }
    }

    @Override // hz
    public final void p() {
        int i;
        int i2;
        ws1 ws1Var;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                p51 p51Var = (p51) obj;
                o51 o51Var = p51Var.M;
                if (o51Var != null) {
                    o51Var.v(false, false);
                }
                o51 o51Var2 = p51Var.M;
                if (o51Var2 != null && o51Var2.isShowing()) {
                    Activity parentActivity = p51Var.getParentActivity();
                    i = ((e) p51Var).classGuid;
                    bm.Y2(parentActivity, i);
                    break;
                }
                break;
            case 1:
                gw1 gw1Var = (gw1) obj;
                boolean z = this.D1;
                boolean Z = this.H1.Z();
                if (!Z) {
                    gw1Var.S3 = false;
                    ws1 ws1Var2 = gw1Var.a0;
                    if (ws1Var2 != null) {
                        if (!z) {
                            ws1Var2.V();
                        }
                        if (gw1Var.a0.getEditField() != null) {
                            gw1Var.a0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    o51 o51Var3 = gw1Var.Y1;
                    if (o51Var3 != null) {
                        o51Var3.v(false, false);
                    }
                    if (Z && (ws1Var = gw1Var.a0) != null && ws1Var.getEditField() != null) {
                        gw1Var.a0.getEditField().requestFocus();
                    }
                    o51 o51Var4 = gw1Var.Y1;
                    if (o51Var4 != null && o51Var4.isShowing()) {
                        Activity parentActivity2 = gw1Var.getParentActivity();
                        i2 = ((e) gw1Var).classGuid;
                        bm.Y2(parentActivity2, i2);
                    }
                    gw1Var.fa(false, false);
                    uu1 uu1Var = gw1Var.m1;
                    if (uu1Var != null) {
                        WeakHashMap weakHashMap = rrc.a;
                        hrc.c(uu1Var);
                        break;
                    }
                }
                break;
            case 3:
                ef8 ef8Var = (ef8) obj;
                o51 o51Var5 = ef8Var.j2;
                if (o51Var5 != null) {
                    o51Var5.v(false, false);
                }
                xd8 xd8Var = ef8Var.C1;
                if (xd8Var != null && xd8Var.getEditField() != null) {
                    ef8Var.C1.getEditField().requestFocus();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o51(e eVar, Activity activity, e eVar2, yxb yxbVar, byte b) {
        super(activity, eVar2, false, false, true, yxbVar);
        this.N4 = b;
        this.O4 = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o51(ef8 ef8Var, Context context, s83 s83Var) {
        super(context, null, false, false, true, s83Var);
        this.N4 = (byte) 3;
        this.O4 = ef8Var;
    }
}
