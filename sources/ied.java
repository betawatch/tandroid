// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ied extends ted {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ied(jed jedVar, sed sedVar, wu2 wu2Var) {
        super(sedVar);
        this.c = wu2Var;
        this.d = jedVar;
    }

    @Override // ted
    public final void a() {
        fn5 mrfVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((jed) obj).c.g((wu2) obj2);
                break;
            default:
                med medVar = (med) obj2;
                fgd fgdVar = (fgd) obj;
                if (medVar.j(0)) {
                    wu2 wu2Var = fgdVar.b;
                    if (!wu2Var.c()) {
                        if (medVar.x && !wu2Var.b()) {
                            medVar.f();
                            medVar.b();
                            break;
                        } else {
                            medVar.g(wu2Var);
                            break;
                        }
                    } else {
                        ogd ogdVar = fgdVar.c;
                        r4f.h(ogdVar);
                        wu2 wu2Var2 = ogdVar.c;
                        if (!wu2Var2.c()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(wu2Var2)), new Exception());
                            medVar.g(wu2Var2);
                            break;
                        } else {
                            medVar.E = true;
                            IBinder iBinder = ogdVar.b;
                            if (iBinder == null) {
                                mrfVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                mrfVar = queryLocalInterface instanceof fn5 ? (fn5) queryLocalInterface : new mrf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            r4f.h(mrfVar);
                            medVar.F = mrfVar;
                            medVar.G = ogdVar.d;
                            medVar.H = ogdVar.e;
                            medVar.b();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ied(ked kedVar, med medVar, med medVar2, fgd fgdVar) {
        super(medVar);
        this.c = medVar2;
        this.d = fgdVar;
    }
}
