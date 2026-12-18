// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mrd extends xrd {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mrd(nrd nrdVar, wrd wrdVar, sw2 sw2Var) {
        super(wrdVar);
        this.c = sw2Var;
        this.d = nrdVar;
    }

    @Override // xrd
    public final void a() {
        au5 k4gVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((nrd) obj).c.h((sw2) obj2);
                break;
            default:
                qrd qrdVar = (qrd) obj2;
                jtd jtdVar = (jtd) obj;
                if (qrdVar.j(0)) {
                    sw2 sw2Var = jtdVar.b;
                    if (!sw2Var.c()) {
                        if (qrdVar.x && !sw2Var.b()) {
                            qrdVar.g();
                            qrdVar.c();
                            break;
                        } else {
                            qrdVar.h(sw2Var);
                            break;
                        }
                    } else {
                        utd utdVar = jtdVar.c;
                        mif.h(utdVar);
                        sw2 sw2Var2 = utdVar.c;
                        if (!sw2Var2.c()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(sw2Var2)), new Exception());
                            qrdVar.h(sw2Var2);
                            break;
                        } else {
                            qrdVar.H = true;
                            IBinder iBinder = utdVar.b;
                            if (iBinder == null) {
                                k4gVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                k4gVar = queryLocalInterface instanceof au5 ? (au5) queryLocalInterface : new k4g(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            mif.h(k4gVar);
                            qrdVar.I = k4gVar;
                            qrdVar.J = utdVar.d;
                            qrdVar.K = utdVar.e;
                            qrdVar.c();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mrd(ord ordVar, qrd qrdVar, qrd qrdVar2, jtd jtdVar) {
        super(qrdVar);
        this.c = qrdVar2;
        this.d = jtdVar;
    }
}
