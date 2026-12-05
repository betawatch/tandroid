// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ced extends ned {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ced(ded dedVar, med medVar, su2 su2Var) {
        super(medVar);
        this.c = su2Var;
        this.d = dedVar;
    }

    @Override // ned
    public final void a() {
        zm5 grfVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ded) obj).c.g((su2) obj2);
                break;
            default:
                ged gedVar = (ged) obj2;
                zfd zfdVar = (zfd) obj;
                if (gedVar.i(0)) {
                    su2 su2Var = zfdVar.b;
                    if (!su2Var.c()) {
                        if (gedVar.x && !su2Var.b()) {
                            gedVar.f();
                            gedVar.b();
                            break;
                        } else {
                            gedVar.g(su2Var);
                            break;
                        }
                    } else {
                        jgd jgdVar = zfdVar.c;
                        n4f.h(jgdVar);
                        su2 su2Var2 = jgdVar.c;
                        if (!su2Var2.c()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(su2Var2)), new Exception());
                            gedVar.g(su2Var2);
                            break;
                        } else {
                            gedVar.E = true;
                            IBinder iBinder = jgdVar.b;
                            if (iBinder == null) {
                                grfVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                grfVar = queryLocalInterface instanceof zm5 ? (zm5) queryLocalInterface : new grf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            n4f.h(grfVar);
                            gedVar.F = grfVar;
                            gedVar.G = jgdVar.d;
                            gedVar.H = jgdVar.e;
                            gedVar.b();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ced(eed eedVar, ged gedVar, ged gedVar2, zfd zfdVar) {
        super(gedVar);
        this.c = gedVar2;
        this.d = zfdVar;
    }
}
