// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky0[] b;
    public final /* synthetic */ Context c;

    public /* synthetic */ o3b(Context context, ky0[] ky0VarArr) {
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
                owa owaVar = new owa(context);
                if (!ol.P1() && !ol.t1(ky0VarArr[0].f1) && (ky0Var = ky0VarArr[0]) != null && (eVar = ky0Var.f1) != null) {
                    owaVar.U(eVar);
                }
                owaVar.show();
                break;
            case 1:
                ky0VarArr[0].dismiss();
                k11.u(context, pf6.M0(2131751992, null));
                break;
            case 2:
                ky0VarArr[0].dismiss();
                k11.w(context, pf6.M0(2131751987, null), false);
                break;
            default:
                ky0VarArr[0].dismiss();
                k11.u(context, pf6.M0(2131751984, null));
                break;
        }
    }

    public /* synthetic */ o3b(ky0[] ky0VarArr, Context context, byte b) {
        this.a = b;
        this.b = ky0VarArr;
        this.c = context;
    }
}
