// default package

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class mgd extends xgd {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mgd(ngd ngdVar, wgd wgdVar, mv2 mv2Var) {
        super(wgdVar);
        this.c = mv2Var;
        this.d = ngdVar;
    }

    @Override // xgd
    public final void a() {
        dp5 qtfVar;
        byte b = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ngd) obj).c.f((mv2) obj2);
                break;
            default:
                qgd qgdVar = (qgd) obj2;
                jid jidVar = (jid) obj;
                if (qgdVar.i(0)) {
                    mv2 mv2Var = jidVar.b;
                    if (!mv2Var.c()) {
                        if (qgdVar.x && !mv2Var.b()) {
                            qgdVar.e();
                            qgdVar.b();
                            break;
                        } else {
                            qgdVar.f(mv2Var);
                            break;
                        }
                    } else {
                        uid uidVar = jidVar.c;
                        z6f.h(uidVar);
                        mv2 mv2Var2 = uidVar.c;
                        if (!mv2Var2.c()) {
                            Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(mv2Var2)), new Exception());
                            qgdVar.f(mv2Var2);
                            break;
                        } else {
                            qgdVar.E = true;
                            IBinder iBinder = uidVar.b;
                            if (iBinder == null) {
                                qtfVar = null;
                            } else {
                                int i = f5.b;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                                qtfVar = queryLocalInterface instanceof dp5 ? (dp5) queryLocalInterface : new qtf(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", (byte) 4);
                            }
                            z6f.h(qtfVar);
                            qgdVar.F = qtfVar;
                            qgdVar.G = uidVar.d;
                            qgdVar.H = uidVar.e;
                            qgdVar.b();
                            break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mgd(ogd ogdVar, qgd qgdVar, qgd qgdVar2, jid jidVar) {
        super(qgdVar);
        this.c = qgdVar2;
        this.d = jidVar;
    }
}
