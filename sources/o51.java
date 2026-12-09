// default package

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class o51 extends f32 {
    public final /* synthetic */ byte N4;
    public final /* synthetic */ Object O4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o51(Context context, e eVar, iwb iwbVar, wj1 wj1Var) {
        super(context, eVar, false, false, true, iwbVar);
        this.N4 = (byte) 2;
        this.O4 = wj1Var;
    }

    @Override // f32, iz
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
                kw1 kw1Var = (kw1) obj;
                o51 o51Var2 = kw1Var.Y1;
                if (o51Var2 != null && (o51Var2.isShowing() || this.D1)) {
                    Activity parentActivity2 = kw1Var.getParentActivity();
                    i2 = ((e) kw1Var).classGuid;
                    bm.Y2(parentActivity2, i2);
                }
                super.d();
                kw1Var.ia(false, true);
                yu1 yu1Var = kw1Var.m1;
                if (yu1Var != null) {
                    WeakHashMap weakHashMap = aqc.a;
                    qpc.c(yu1Var);
                    break;
                }
                break;
            case 2:
                super.d();
                wj1 wj1Var = (wj1) obj;
                if (wj1Var != null) {
                    wj1Var.run();
                    break;
                }
                break;
            default:
                super.d();
                break;
        }
    }

    @Override // iz
    public final void p() {
        int i;
        int i2;
        ys1 ys1Var;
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
                kw1 kw1Var = (kw1) obj;
                boolean z = this.D1;
                boolean Y = this.H1.Y();
                if (!Y) {
                    kw1Var.S3 = false;
                    ys1 ys1Var2 = kw1Var.a0;
                    if (ys1Var2 != null) {
                        if (!z) {
                            ys1Var2.V();
                        }
                        if (kw1Var.a0.getEditField() != null) {
                            kw1Var.a0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    o51 o51Var3 = kw1Var.Y1;
                    if (o51Var3 != null) {
                        o51Var3.v(false, false);
                    }
                    if (Y && (ys1Var = kw1Var.a0) != null && ys1Var.getEditField() != null) {
                        kw1Var.a0.getEditField().requestFocus();
                    }
                    o51 o51Var4 = kw1Var.Y1;
                    if (o51Var4 != null && o51Var4.isShowing()) {
                        Activity parentActivity2 = kw1Var.getParentActivity();
                        i2 = ((e) kw1Var).classGuid;
                        bm.Y2(parentActivity2, i2);
                    }
                    kw1Var.ia(false, false);
                    yu1 yu1Var = kw1Var.m1;
                    if (yu1Var != null) {
                        WeakHashMap weakHashMap = aqc.a;
                        qpc.c(yu1Var);
                        break;
                    }
                }
                break;
            case 3:
                ie8 ie8Var = (ie8) obj;
                o51 o51Var5 = ie8Var.i2;
                if (o51Var5 != null) {
                    o51Var5.v(false, false);
                }
                bd8 bd8Var = ie8Var.B1;
                if (bd8Var != null && bd8Var.getEditField() != null) {
                    ie8Var.B1.getEditField().requestFocus();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o51(e eVar, Activity activity, e eVar2, iwb iwbVar, byte b) {
        super(activity, eVar2, false, false, true, iwbVar);
        this.N4 = b;
        this.O4 = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o51(ie8 ie8Var, Context context, g83 g83Var) {
        super(context, null, false, false, true, g83Var);
        this.N4 = (byte) 3;
        this.O4 = ie8Var;
    }
}
