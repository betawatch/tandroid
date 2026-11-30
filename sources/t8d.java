// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class t8d extends e9d {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8d(u8d u8dVar, d9d d9dVar, ft2 ft2Var) {
        super(d9dVar);
        this.c = ft2Var;
        this.d = u8dVar;
    }

    @Override // e9d
    public final void a() {
        vj5 xlfVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((u8d) obj).c.g((ft2) obj2);
                break;
            default:
                x8d x8dVar = (x8d) obj2;
                qad qadVar = (qad) obj;
                if (x8dVar.i(0)) {
                    ft2 ft2Var = qadVar.b;
                    if (!ft2Var.c()) {
                        if (x8dVar.x && !ft2Var.b()) {
                            x8dVar.f();
                            x8dVar.b();
                            break;
                        } else {
                            x8dVar.g(ft2Var);
                            break;
                        }
                    } else {
                        zad zadVar = qadVar.c;
                        vye.h(zadVar);
                        ft2 ft2Var2 = zadVar.c;
                        if (!ft2Var2.c()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(ft2Var2)), new Exception());
                            x8dVar.g(ft2Var2);
                            break;
                        } else {
                            x8dVar.E = true;
                            IBinder iBinder = zadVar.b;
                            if (iBinder == null) {
                                xlfVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                xlfVar = queryLocalInterface instanceof vj5 ? (vj5) queryLocalInterface : new xlf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            vye.h(xlfVar);
                            x8dVar.F = xlfVar;
                            x8dVar.G = zadVar.d;
                            x8dVar.H = zadVar.e;
                            x8dVar.b();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8d(v8d v8dVar, x8d x8dVar, x8d x8dVar2, qad qadVar) {
        super(x8dVar);
        this.c = x8dVar2;
        this.d = qadVar;
    }
}
