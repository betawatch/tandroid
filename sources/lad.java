// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class lad extends wad {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lad(mad madVar, vad vadVar, gt2 gt2Var) {
        super(vadVar);
        this.c = gt2Var;
        this.d = madVar;
    }

    @Override // wad
    public final void a() {
        zk5 pnfVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((mad) obj).c.g((gt2) obj2);
                break;
            default:
                pad padVar = (pad) obj2;
                icd icdVar = (icd) obj;
                if (padVar.i(0)) {
                    gt2 gt2Var = icdVar.b;
                    if (!gt2Var.c()) {
                        if (padVar.x && !gt2Var.b()) {
                            padVar.f();
                            padVar.b();
                            break;
                        } else {
                            padVar.g(gt2Var);
                            break;
                        }
                    } else {
                        rcd rcdVar = icdVar.c;
                        r0f.h(rcdVar);
                        gt2 gt2Var2 = rcdVar.c;
                        if (!gt2Var2.c()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(gt2Var2)), new Exception());
                            padVar.g(gt2Var2);
                            break;
                        } else {
                            padVar.E = true;
                            IBinder iBinder = rcdVar.b;
                            if (iBinder == null) {
                                pnfVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                pnfVar = queryLocalInterface instanceof zk5 ? (zk5) queryLocalInterface : new pnf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            r0f.h(pnfVar);
                            padVar.F = pnfVar;
                            padVar.G = rcdVar.d;
                            padVar.H = rcdVar.e;
                            padVar.b();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lad(nad nadVar, pad padVar, pad padVar2, icd icdVar) {
        super(padVar);
        this.c = padVar2;
        this.d = icdVar;
    }
}
