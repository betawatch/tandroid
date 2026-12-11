// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ued extends ffd {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ued(ved vedVar, efd efdVar, av2 av2Var) {
        super(efdVar);
        this.c = av2Var;
        this.d = vedVar;
    }

    @Override // ffd
    public final void a() {
        io5 xrfVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ved) obj).c.g((av2) obj2);
                break;
            default:
                yed yedVar = (yed) obj2;
                rgd rgdVar = (rgd) obj;
                if (yedVar.i(0)) {
                    av2 av2Var = rgdVar.b;
                    if (!av2Var.c()) {
                        if (yedVar.x && !av2Var.b()) {
                            yedVar.f();
                            yedVar.b();
                            break;
                        } else {
                            yedVar.g(av2Var);
                            break;
                        }
                    } else {
                        ahd ahdVar = rgdVar.c;
                        f5f.h(ahdVar);
                        av2 av2Var2 = ahdVar.c;
                        if (!av2Var2.c()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(av2Var2)), new Exception());
                            yedVar.g(av2Var2);
                            break;
                        } else {
                            yedVar.E = true;
                            IBinder iBinder = ahdVar.b;
                            if (iBinder == null) {
                                xrfVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                xrfVar = queryLocalInterface instanceof io5 ? (io5) queryLocalInterface : new xrf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            f5f.h(xrfVar);
                            yedVar.F = xrfVar;
                            yedVar.G = ahdVar.d;
                            yedVar.H = ahdVar.e;
                            yedVar.b();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ued(wed wedVar, yed yedVar, yed yedVar2, rgd rgdVar) {
        super(yedVar);
        this.c = yedVar2;
        this.d = rgdVar;
    }
}
