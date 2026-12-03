// default package

import android.app.Activity;
import android.content.Context;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class e51 extends x22 {
    public final /* synthetic */ byte N4;
    public final /* synthetic */ Object O4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e51(Context context, e eVar, stb stbVar, cp1 cp1Var) {
        super(context, eVar, false, false, true, stbVar);
        this.N4 = (byte) 2;
        this.O4 = cp1Var;
    }

    @Override // x22, xy
    public final void d() {
        int i;
        int i2;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                f51 f51Var = (f51) obj;
                e51 e51Var = f51Var.M;
                if (e51Var != null && e51Var.isShowing()) {
                    Activity parentActivity = f51Var.getParentActivity();
                    i = ((e) f51Var).classGuid;
                    pl.X2(parentActivity, i);
                }
                super.d();
                break;
            case 1:
                cw1 cw1Var = (cw1) obj;
                e51 e51Var2 = cw1Var.Y1;
                if (e51Var2 != null && (e51Var2.isShowing() || this.D1)) {
                    Activity parentActivity2 = cw1Var.getParentActivity();
                    i2 = ((e) cw1Var).classGuid;
                    pl.X2(parentActivity2, i2);
                }
                super.d();
                cw1Var.ia(false, true);
                qu1 qu1Var = cw1Var.m1;
                if (qu1Var != null) {
                    WeakHashMap weakHashMap = knc.a;
                    anc.c(qu1Var);
                    break;
                }
                break;
            case 2:
                super.d();
                cp1 cp1Var = (cp1) obj;
                if (cp1Var != null) {
                    cp1Var.run();
                    break;
                }
                break;
            default:
                super.d();
                break;
        }
    }

    @Override // xy
    public final void p() {
        int i;
        int i2;
        os1 os1Var;
        byte b = this.N4;
        Object obj = this.O4;
        switch (b) {
            case 0:
                f51 f51Var = (f51) obj;
                e51 e51Var = f51Var.M;
                if (e51Var != null) {
                    e51Var.u(false, false);
                }
                e51 e51Var2 = f51Var.M;
                if (e51Var2 != null && e51Var2.isShowing()) {
                    Activity parentActivity = f51Var.getParentActivity();
                    i = ((e) f51Var).classGuid;
                    pl.X2(parentActivity, i);
                    break;
                }
                break;
            case 1:
                cw1 cw1Var = (cw1) obj;
                boolean z = this.D1;
                boolean Y = this.H1.Y();
                if (!Y) {
                    cw1Var.S3 = false;
                    os1 os1Var2 = cw1Var.a0;
                    if (os1Var2 != null) {
                        if (!z) {
                            os1Var2.V();
                        }
                        if (cw1Var.a0.getEditField() != null) {
                            cw1Var.a0.getEditField().clearFocus();
                        }
                    }
                }
                if (!z) {
                    e51 e51Var3 = cw1Var.Y1;
                    if (e51Var3 != null) {
                        e51Var3.u(false, false);
                    }
                    if (Y && (os1Var = cw1Var.a0) != null && os1Var.getEditField() != null) {
                        cw1Var.a0.getEditField().requestFocus();
                    }
                    e51 e51Var4 = cw1Var.Y1;
                    if (e51Var4 != null && e51Var4.isShowing()) {
                        Activity parentActivity2 = cw1Var.getParentActivity();
                        i2 = ((e) cw1Var).classGuid;
                        pl.X2(parentActivity2, i2);
                    }
                    cw1Var.ia(false, false);
                    qu1 qu1Var = cw1Var.m1;
                    if (qu1Var != null) {
                        WeakHashMap weakHashMap = knc.a;
                        anc.c(qu1Var);
                        break;
                    }
                }
                break;
            case 3:
                ob8 ob8Var = (ob8) obj;
                e51 e51Var5 = ob8Var.C2;
                if (e51Var5 != null) {
                    e51Var5.u(false, false);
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
    public /* synthetic */ e51(e eVar, Activity activity, e eVar2, stb stbVar, byte b) {
        super(activity, eVar2, false, false, true, stbVar);
        this.N4 = b;
        this.O4 = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e51(ob8 ob8Var, Context context, x73 x73Var) {
        super(context, null, false, false, true, x73Var);
        this.N4 = (byte) 3;
        this.O4 = ob8Var;
    }
}
