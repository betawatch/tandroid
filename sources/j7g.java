// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class j7g extends u7g {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7g(k7g k7gVar, t7g t7gVar, wu2 wu2Var) {
        super(t7gVar);
        this.c = wu2Var;
        this.d = k7gVar;
    }

    @Override // u7g
    public final void a() {
        lp5 ekiVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((k7g) obj).c.g((wu2) obj2);
                break;
            default:
                n7g n7gVar = (n7g) obj2;
                g9g g9gVar = (g9g) obj;
                if (n7gVar.j(0)) {
                    wu2 wu2Var = g9gVar.b;
                    if (!wu2Var.d()) {
                        if (n7gVar.x && !wu2Var.b()) {
                            n7gVar.f();
                            n7gVar.a();
                            break;
                        } else {
                            n7gVar.g(wu2Var);
                            break;
                        }
                    } else {
                        r9g r9gVar = g9gVar.c;
                        ryh.h(r9gVar);
                        wu2 wu2Var2 = r9gVar.c;
                        if (!wu2Var2.d()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(wu2Var2)), new Exception());
                            n7gVar.g(wu2Var2);
                            break;
                        } else {
                            n7gVar.H = true;
                            IBinder iBinder = r9gVar.b;
                            if (iBinder == null) {
                                ekiVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                ekiVar = queryLocalInterface instanceof lp5 ? (lp5) queryLocalInterface : new eki(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            ryh.h(ekiVar);
                            n7gVar.I = ekiVar;
                            n7gVar.J = r9gVar.d;
                            n7gVar.K = r9gVar.e;
                            n7gVar.a();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7g(l7g l7gVar, n7g n7gVar, n7g n7gVar2, g9g g9gVar) {
        super(n7gVar);
        this.c = n7gVar2;
        this.d = g9gVar;
    }
}
