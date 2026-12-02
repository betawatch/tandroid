// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class pbd extends acd {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pbd(qbd qbdVar, zbd zbdVar, zt2 zt2Var) {
        super(zbdVar);
        this.c = zt2Var;
        this.d = qbdVar;
    }

    @Override // acd
    public final void a() {
        wl5 sofVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((qbd) obj).c.g((zt2) obj2);
                break;
            default:
                tbd tbdVar = (tbd) obj2;
                mdd mddVar = (mdd) obj;
                if (tbdVar.i(0)) {
                    zt2 zt2Var = mddVar.b;
                    if (!zt2Var.c()) {
                        if (tbdVar.x && !zt2Var.b()) {
                            tbdVar.f();
                            tbdVar.b();
                            break;
                        } else {
                            tbdVar.g(zt2Var);
                            break;
                        }
                    } else {
                        vdd vddVar = mddVar.c;
                        x1f.h(vddVar);
                        zt2 zt2Var2 = vddVar.c;
                        if (!zt2Var2.c()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(zt2Var2)), new Exception());
                            tbdVar.g(zt2Var2);
                            break;
                        } else {
                            tbdVar.E = true;
                            IBinder iBinder = vddVar.b;
                            if (iBinder == null) {
                                sofVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                sofVar = queryLocalInterface instanceof wl5 ? (wl5) queryLocalInterface : new sof(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            x1f.h(sofVar);
                            tbdVar.F = sofVar;
                            tbdVar.G = vddVar.d;
                            tbdVar.H = vddVar.e;
                            tbdVar.b();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pbd(rbd rbdVar, tbd tbdVar, tbd tbdVar2, mdd mddVar) {
        super(tbdVar);
        this.c = tbdVar2;
        this.d = mddVar;
    }
}
