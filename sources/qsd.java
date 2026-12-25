// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qsd extends btd {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qsd(rsd rsdVar, atd atdVar, tx2 tx2Var) {
        super(atdVar);
        this.c = tx2Var;
        this.d = rsdVar;
    }

    @Override // btd
    public final void a() {
        dv5 n5gVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((rsd) obj).c.h((tx2) obj2);
                break;
            default:
                usd usdVar = (usd) obj2;
                nud nudVar = (nud) obj;
                if (usdVar.j(0)) {
                    tx2 tx2Var = nudVar.b;
                    if (!tx2Var.d()) {
                        if (usdVar.x && !tx2Var.b()) {
                            usdVar.g();
                            usdVar.a();
                            break;
                        } else {
                            usdVar.h(tx2Var);
                            break;
                        }
                    } else {
                        yud yudVar = nudVar.c;
                        rjf.h(yudVar);
                        tx2 tx2Var2 = yudVar.c;
                        if (!tx2Var2.d()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(tx2Var2)), new Exception());
                            usdVar.h(tx2Var2);
                            break;
                        } else {
                            usdVar.H = true;
                            IBinder iBinder = yudVar.b;
                            if (iBinder == null) {
                                n5gVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                n5gVar = queryLocalInterface instanceof dv5 ? (dv5) queryLocalInterface : new n5g(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            rjf.h(n5gVar);
                            usdVar.I = n5gVar;
                            usdVar.J = yudVar.d;
                            usdVar.K = yudVar.e;
                            usdVar.a();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qsd(ssd ssdVar, usd usdVar, usd usdVar2, nud nudVar) {
        super(usdVar);
        this.c = usdVar2;
        this.d = nudVar;
    }
}
