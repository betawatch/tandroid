// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class p3g extends a4g {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3g(q3g q3gVar, z3g z3gVar, vu2 vu2Var) {
        super(z3gVar);
        this.c = vu2Var;
        this.d = q3gVar;
    }

    @Override // a4g
    public final void a() {
        jp5 kgiVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((q3g) obj).c.g((vu2) obj2);
                break;
            default:
                t3g t3gVar = (t3g) obj2;
                m5g m5gVar = (m5g) obj;
                if (t3gVar.j(0)) {
                    vu2 vu2Var = m5gVar.b;
                    if (!vu2Var.d()) {
                        if (t3gVar.x && !vu2Var.b()) {
                            t3gVar.f();
                            t3gVar.a();
                            break;
                        } else {
                            t3gVar.g(vu2Var);
                            break;
                        }
                    } else {
                        x5g x5gVar = m5gVar.c;
                        dvh.h(x5gVar);
                        vu2 vu2Var2 = x5gVar.c;
                        if (!vu2Var2.d()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(vu2Var2)), new Exception());
                            t3gVar.g(vu2Var2);
                            break;
                        } else {
                            t3gVar.H = true;
                            IBinder iBinder = x5gVar.b;
                            if (iBinder == null) {
                                kgiVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                kgiVar = queryLocalInterface instanceof jp5 ? (jp5) queryLocalInterface : new kgi(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            dvh.h(kgiVar);
                            t3gVar.I = kgiVar;
                            t3gVar.J = x5gVar.d;
                            t3gVar.K = x5gVar.e;
                            t3gVar.a();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3g(r3g r3gVar, t3g t3gVar, t3g t3gVar2, m5g m5gVar) {
        super(t3gVar);
        this.c = t3gVar2;
        this.d = m5gVar;
    }
}
