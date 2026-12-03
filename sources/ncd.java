// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ncd extends ycd {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ncd(ocd ocdVar, xcd xcdVar, su2 su2Var) {
        super(xcdVar);
        this.c = su2Var;
        this.d = ocdVar;
    }

    @Override // ycd
    public final void a() {
        sm5 rpfVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ocd) obj).c.g((su2) obj2);
                break;
            default:
                rcd rcdVar = (rcd) obj2;
                ked kedVar = (ked) obj;
                if (rcdVar.i(0)) {
                    su2 su2Var = kedVar.b;
                    if (!su2Var.c()) {
                        if (rcdVar.x && !su2Var.b()) {
                            rcdVar.f();
                            rcdVar.b();
                            break;
                        } else {
                            rcdVar.g(su2Var);
                            break;
                        }
                    } else {
                        ted tedVar = kedVar.c;
                        u2f.h(tedVar);
                        su2 su2Var2 = tedVar.c;
                        if (!su2Var2.c()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(su2Var2)), new Exception());
                            rcdVar.g(su2Var2);
                            break;
                        } else {
                            rcdVar.E = true;
                            IBinder iBinder = tedVar.b;
                            if (iBinder == null) {
                                rpfVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                rpfVar = queryLocalInterface instanceof sm5 ? (sm5) queryLocalInterface : new rpf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            u2f.h(rpfVar);
                            rcdVar.F = rpfVar;
                            rcdVar.G = tedVar.d;
                            rcdVar.H = tedVar.e;
                            rcdVar.b();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ncd(pcd pcdVar, rcd rcdVar, rcd rcdVar2, ked kedVar) {
        super(rcdVar);
        this.c = rcdVar2;
        this.d = kedVar;
    }
}
