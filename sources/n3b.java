// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky0[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ n3b(Context context, ky0[] ky0VarArr) {
        this.a = (byte) 0;
        this.c = context;
        this.b = ky0VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ky0 ky0Var;
        e eVar;
        byte b = this.a;
        Context context = this.c;
        ky0[] ky0VarArr = this.b;
        switch (b) {
            case 0:
                nwa nwaVar = new nwa(context);
                if (!ol.P1() && !ol.t1(ky0VarArr[0].f1) && (ky0Var = ky0VarArr[0]) != null && (eVar = ky0Var.f1) != null) {
                    nwaVar.U(eVar);
                }
                nwaVar.show();
                break;
            case 1:
                ky0VarArr[0].dismiss();
                k11.u(context, of6.M0(2131751992, null));
                break;
            case 2:
                ky0VarArr[0].dismiss();
                k11.w(context, of6.M0(2131751987, null), false);
                break;
            default:
                ky0VarArr[0].dismiss();
                k11.u(context, of6.M0(2131751984, null));
                break;
        }
    }

    public /* synthetic */ n3b(ky0[] ky0VarArr, Context context, byte b) {
        this.a = b;
        this.b = ky0VarArr;
        this.c = context;
    }
}
