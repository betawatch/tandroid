// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fdf extends qdf {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fdf(gdf gdfVar, pdf pdfVar, nx2 nx2Var) {
        super(pdfVar);
        this.c = nx2Var;
        this.d = gdfVar;
    }

    @Override // qdf
    public final void a() {
        yu5 cqhVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((gdf) obj).c.h((nx2) obj2);
                break;
            default:
                jdf jdfVar = (jdf) obj2;
                cff cffVar = (cff) obj;
                if (jdfVar.k(0)) {
                    nx2 nx2Var = cffVar.b;
                    if (!nx2Var.d()) {
                        if (jdfVar.x && !nx2Var.b()) {
                            jdfVar.g();
                            jdfVar.c();
                            break;
                        } else {
                            jdfVar.h(nx2Var);
                            break;
                        }
                    } else {
                        nff nffVar = cffVar.c;
                        g4h.h(nffVar);
                        nx2 nx2Var2 = nffVar.c;
                        if (!nx2Var2.d()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(nx2Var2)), new Exception());
                            jdfVar.h(nx2Var2);
                            break;
                        } else {
                            jdfVar.H = true;
                            IBinder iBinder = nffVar.b;
                            if (iBinder == null) {
                                cqhVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                cqhVar = queryLocalInterface instanceof yu5 ? (yu5) queryLocalInterface : new cqh(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            g4h.h(cqhVar);
                            jdfVar.I = cqhVar;
                            jdfVar.J = nffVar.d;
                            jdfVar.K = nffVar.e;
                            jdfVar.c();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fdf(hdf hdfVar, jdf jdfVar, jdf jdfVar2, cff cffVar) {
        super(jdfVar);
        this.c = jdfVar2;
        this.d = cffVar;
    }
}
