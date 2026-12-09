// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bfd extends mfd {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bfd(cfd cfdVar, lfd lfdVar, bv2 bv2Var) {
        super(lfdVar);
        this.c = bv2Var;
        this.d = cfdVar;
    }

    @Override // mfd
    public final void a() {
        jo5 fsfVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((cfd) obj).c.g((bv2) obj2);
                break;
            default:
                ffd ffdVar = (ffd) obj2;
                ygd ygdVar = (ygd) obj;
                if (ffdVar.i(0)) {
                    bv2 bv2Var = ygdVar.b;
                    if (!bv2Var.c()) {
                        if (ffdVar.x && !bv2Var.b()) {
                            ffdVar.f();
                            ffdVar.b();
                            break;
                        } else {
                            ffdVar.g(bv2Var);
                            break;
                        }
                    } else {
                        ihd ihdVar = ygdVar.c;
                        o5f.h(ihdVar);
                        bv2 bv2Var2 = ihdVar.c;
                        if (!bv2Var2.c()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(bv2Var2)), new Exception());
                            ffdVar.g(bv2Var2);
                            break;
                        } else {
                            ffdVar.E = true;
                            IBinder iBinder = ihdVar.b;
                            if (iBinder == null) {
                                fsfVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                fsfVar = queryLocalInterface instanceof jo5 ? (jo5) queryLocalInterface : new fsf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            o5f.h(fsfVar);
                            ffdVar.F = fsfVar;
                            ffdVar.G = ihdVar.d;
                            ffdVar.H = ihdVar.e;
                            ffdVar.b();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bfd(dfd dfdVar, ffd ffdVar, ffd ffdVar2, ygd ygdVar) {
        super(ffdVar);
        this.c = ffdVar2;
        this.d = ygdVar;
    }
}
