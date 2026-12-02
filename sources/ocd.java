// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ocd extends zcd {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ocd(pcd pcdVar, ycd ycdVar, ru2 ru2Var) {
        super(ycdVar);
        this.c = ru2Var;
        this.d = pcdVar;
    }

    @Override // zcd
    public final void a() {
        rm5 spfVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((pcd) obj).c.g((ru2) obj2);
                break;
            default:
                scd scdVar = (scd) obj2;
                led ledVar = (led) obj;
                if (scdVar.i(0)) {
                    ru2 ru2Var = ledVar.b;
                    if (!ru2Var.c()) {
                        if (scdVar.x && !ru2Var.b()) {
                            scdVar.f();
                            scdVar.b();
                            break;
                        } else {
                            scdVar.g(ru2Var);
                            break;
                        }
                    } else {
                        ued uedVar = ledVar.c;
                        v2f.h(uedVar);
                        ru2 ru2Var2 = uedVar.c;
                        if (!ru2Var2.c()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(ru2Var2)), new Exception());
                            scdVar.g(ru2Var2);
                            break;
                        } else {
                            scdVar.E = true;
                            IBinder iBinder = uedVar.b;
                            if (iBinder == null) {
                                spfVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                spfVar = queryLocalInterface instanceof rm5 ? (rm5) queryLocalInterface : new spf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            v2f.h(spfVar);
                            scdVar.F = spfVar;
                            scdVar.G = uedVar.d;
                            scdVar.H = uedVar.e;
                            scdVar.b();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ocd(qcd qcdVar, scd scdVar, scd scdVar2, led ledVar) {
        super(scdVar);
        this.c = scdVar2;
        this.d = ledVar;
    }
}
