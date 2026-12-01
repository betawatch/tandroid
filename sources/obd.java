// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class obd extends zbd {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public obd(pbd pbdVar, ybd ybdVar, zt2 zt2Var) {
        super(ybdVar);
        this.c = zt2Var;
        this.d = pbdVar;
    }

    @Override // zbd
    public final void a() {
        xl5 rofVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((pbd) obj).c.g((zt2) obj2);
                break;
            default:
                sbd sbdVar = (sbd) obj2;
                ldd lddVar = (ldd) obj;
                if (sbdVar.i(0)) {
                    zt2 zt2Var = lddVar.b;
                    if (!zt2Var.c()) {
                        if (sbdVar.x && !zt2Var.b()) {
                            sbdVar.f();
                            sbdVar.b();
                            break;
                        } else {
                            sbdVar.g(zt2Var);
                            break;
                        }
                    } else {
                        udd uddVar = lddVar.c;
                        w1f.h(uddVar);
                        zt2 zt2Var2 = uddVar.c;
                        if (!zt2Var2.c()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(zt2Var2)), new Exception());
                            sbdVar.g(zt2Var2);
                            break;
                        } else {
                            sbdVar.E = true;
                            IBinder iBinder = uddVar.b;
                            if (iBinder == null) {
                                rofVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                rofVar = queryLocalInterface instanceof xl5 ? (xl5) queryLocalInterface : new rof(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            w1f.h(rofVar);
                            sbdVar.F = rofVar;
                            sbdVar.G = uddVar.d;
                            sbdVar.H = uddVar.e;
                            sbdVar.b();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public obd(qbd qbdVar, sbd sbdVar, sbd sbdVar2, ldd lddVar) {
        super(sbdVar);
        this.c = sbdVar2;
        this.d = lddVar;
    }
}
