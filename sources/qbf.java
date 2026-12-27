// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qbf extends bcf {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qbf(rbf rbfVar, acf acfVar, mx2 mx2Var) {
        super(acfVar);
        this.c = mx2Var;
        this.d = rbfVar;
    }

    @Override // bcf
    public final void a() {
        wu5 nohVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((rbf) obj).c.h((mx2) obj2);
                break;
            default:
                ubf ubfVar = (ubf) obj2;
                ndf ndfVar = (ndf) obj;
                if (ubfVar.k(0)) {
                    mx2 mx2Var = ndfVar.b;
                    if (!mx2Var.d()) {
                        if (ubfVar.x && !mx2Var.b()) {
                            ubfVar.g();
                            ubfVar.c();
                            break;
                        } else {
                            ubfVar.h(mx2Var);
                            break;
                        }
                    } else {
                        ydf ydfVar = ndfVar.c;
                        t2h.h(ydfVar);
                        mx2 mx2Var2 = ydfVar.c;
                        if (!mx2Var2.d()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(mx2Var2)), new Exception());
                            ubfVar.h(mx2Var2);
                            break;
                        } else {
                            ubfVar.H = true;
                            IBinder iBinder = ydfVar.b;
                            if (iBinder == null) {
                                nohVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                nohVar = queryLocalInterface instanceof wu5 ? (wu5) queryLocalInterface : new noh(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            t2h.h(nohVar);
                            ubfVar.I = nohVar;
                            ubfVar.J = ydfVar.d;
                            ubfVar.K = ydfVar.e;
                            ubfVar.c();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qbf(sbf sbfVar, ubf ubfVar, ubf ubfVar2, ndf ndfVar) {
        super(ubfVar);
        this.c = ubfVar2;
        this.d = ndfVar;
    }
}
