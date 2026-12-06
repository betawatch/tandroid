// default package

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class j51 extends b32 {
    public final /* synthetic */ byte N4;
    public final /* synthetic */ Object O4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j51(Context context, e eVar, nvb nvbVar, hp1 hp1Var) {
        super(context, eVar, false, false, true, nvbVar);
        this.N4 = (byte) 2;
        this.O4 = hp1Var;
    }

    @Override // b32, cz
    public final void d() {
        int i;
        int i2;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                k51 k51Var = (k51) obj;
                j51 j51Var = k51Var.M;
                if (j51Var != null && j51Var.isShowing()) {
                    Activity parentActivity = k51Var.getParentActivity();
                    i = ((e) k51Var).classGuid;
                    ul.X2(parentActivity, i);
                }
                super.d();
                break;
            case 1:
                gw1 gw1Var = (gw1) obj;
                j51 j51Var2 = gw1Var.Y1;
                if (j51Var2 != null && (j51Var2.isShowing() || this.D1)) {
                    Activity parentActivity2 = gw1Var.getParentActivity();
                    i2 = ((e) gw1Var).classGuid;
                    ul.X2(parentActivity2, i2);
                }
                super.d();
                gw1Var.ia(false, true);
                uu1 uu1Var = gw1Var.m1;
                if (uu1Var != null) {
                    WeakHashMap weakHashMap = gpc.a;
                    woc.c(uu1Var);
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

    @Override // cz
    public final void p() {
        int i;
        int i2;
        ts1 ts1Var;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                k51 k51Var = (k51) obj;
                j51 j51Var = k51Var.M;
                if (j51Var != null) {
                    j51Var.v(false, false);
                }
                j51 j51Var2 = k51Var.M;
                if (j51Var2 != null && j51Var2.isShowing()) {
                    Activity parentActivity = k51Var.getParentActivity();
                    i = ((e) k51Var).classGuid;
                    ul.X2(parentActivity, i);
                    break;
                }
                break;
            case 1:
                gw1 gw1Var = (gw1) obj;
                boolean z = this.D1;
                boolean Y = this.H1.Y();
                if (!Y) {
                    gw1Var.S3 = false;
                    ts1 ts1Var2 = gw1Var.a0;
                    if (ts1Var2 != null) {
                        if (!z) {
                            ts1Var2.V();
                        }
                        if (gw1Var.a0.getEditField() != null) {
                            gw1Var.a0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    j51 j51Var3 = gw1Var.Y1;
                    if (j51Var3 != null) {
                        j51Var3.v(false, false);
                    }
                    if (Y && (ts1Var = gw1Var.a0) != null && ts1Var.getEditField() != null) {
                        gw1Var.a0.getEditField().requestFocus();
                    }
                    j51 j51Var4 = gw1Var.Y1;
                    if (j51Var4 != null && j51Var4.isShowing()) {
                        Activity parentActivity2 = gw1Var.getParentActivity();
                        i2 = ((e) gw1Var).classGuid;
                        ul.X2(parentActivity2, i2);
                    }
                    gw1Var.ia(false, false);
                    uu1 uu1Var = gw1Var.m1;
                    if (uu1Var != null) {
                        WeakHashMap weakHashMap = gpc.a;
                        woc.c(uu1Var);
                        break;
                    }
                }
                break;
            case 3:
                dd8 dd8Var = (dd8) obj;
                j51 j51Var5 = dd8Var.i2;
                if (j51Var5 != null) {
                    j51Var5.v(false, false);
                }
                wb8 wb8Var = dd8Var.B1;
                if (wb8Var != null && wb8Var.getEditField() != null) {
                    dd8Var.B1.getEditField().requestFocus();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j51(e eVar, Activity activity, e eVar2, nvb nvbVar, byte b) {
        super(activity, eVar2, false, false, true, nvbVar);
        this.N4 = b;
        this.O4 = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j51(dd8 dd8Var, Context context, b83 b83Var) {
        super(context, null, false, false, true, b83Var);
        this.N4 = (byte) 3;
        this.O4 = dd8Var;
    }
}
