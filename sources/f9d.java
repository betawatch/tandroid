// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f9d extends q9d {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9d(g9d g9dVar, p9d p9dVar, cu2 cu2Var) {
        super(p9dVar);
        this.c = cu2Var;
        this.d = g9dVar;
    }

    @Override // q9d
    public final void a() {
        qk5 jmfVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((g9d) obj).c.g((cu2) obj2);
                break;
            default:
                j9d j9dVar = (j9d) obj2;
                cbd cbdVar = (cbd) obj;
                if (j9dVar.i(0)) {
                    cu2 cu2Var = cbdVar.b;
                    if (!cu2Var.c()) {
                        if (j9dVar.x && !cu2Var.b()) {
                            j9dVar.f();
                            j9dVar.b();
                            break;
                        } else {
                            j9dVar.g(cu2Var);
                            break;
                        }
                    } else {
                        lbd lbdVar = cbdVar.c;
                        hze.h(lbdVar);
                        cu2 cu2Var2 = lbdVar.c;
                        if (!cu2Var2.c()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(cu2Var2)), new Exception());
                            j9dVar.g(cu2Var2);
                            break;
                        } else {
                            j9dVar.E = true;
                            IBinder iBinder = lbdVar.b;
                            if (iBinder == null) {
                                jmfVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                jmfVar = queryLocalInterface instanceof qk5 ? (qk5) queryLocalInterface : new jmf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            hze.h(jmfVar);
                            j9dVar.F = jmfVar;
                            j9dVar.G = lbdVar.d;
                            j9dVar.H = lbdVar.e;
                            j9dVar.b();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9d(h9d h9dVar, j9d j9dVar, j9d j9dVar2, cbd cbdVar) {
        super(j9dVar);
        this.c = j9dVar2;
        this.d = cbdVar;
    }
}
