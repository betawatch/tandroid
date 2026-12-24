// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class jkd extends ukd {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jkd(kkd kkdVar, tkd tkdVar, kv2 kv2Var) {
        super(tkdVar);
        this.c = kv2Var;
        this.d = kkdVar;
    }

    @Override // ukd
    public final void a() {
        tp5 mxfVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((kkd) obj).c.h((kv2) obj2);
                break;
            default:
                nkd nkdVar = (nkd) obj2;
                gmd gmdVar = (gmd) obj;
                if (nkdVar.k(0)) {
                    kv2 kv2Var = gmdVar.b;
                    if (!kv2Var.d()) {
                        if (nkdVar.x && !kv2Var.b()) {
                            nkdVar.g();
                            nkdVar.c();
                            break;
                        } else {
                            nkdVar.h(kv2Var);
                            break;
                        }
                    } else {
                        pmd pmdVar = gmdVar.c;
                        saf.h(pmdVar);
                        kv2 kv2Var2 = pmdVar.c;
                        if (!kv2Var2.d()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(kv2Var2)), new Exception());
                            nkdVar.h(kv2Var2);
                            break;
                        } else {
                            nkdVar.E = true;
                            IBinder iBinder = pmdVar.b;
                            if (iBinder == null) {
                                mxfVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                mxfVar = queryLocalInterface instanceof tp5 ? (tp5) queryLocalInterface : new mxf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            saf.h(mxfVar);
                            nkdVar.F = mxfVar;
                            nkdVar.G = pmdVar.d;
                            nkdVar.H = pmdVar.e;
                            nkdVar.c();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jkd(lkd lkdVar, nkd nkdVar, nkd nkdVar2, gmd gmdVar) {
        super(nkdVar);
        this.c = nkdVar2;
        this.d = gmdVar;
    }
}
