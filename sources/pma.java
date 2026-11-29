// default package

import android.util.Log;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pma extends yib implements kt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ tma c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pma(tma tmaVar, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.c = tmaVar;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        tma tmaVar = this.c;
        switch (b) {
            case 0:
                return new pma(tmaVar, fy2Var, (byte) 0);
            default:
                return new pma(tmaVar, fy2Var, (byte) 1);
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        az2 az2Var = (az2) obj;
        fy2 fy2Var = (fy2) obj2;
        switch (b) {
        }
        return ((pma) create(az2Var, fy2Var)).invokeSuspend(iccVar);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = icc.a;
        Object obj3 = bz2.a;
        tma tmaVar = this.c;
        fy2 fy2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        w0f.b(obj);
                        return obj2;
                    }
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w0f.b(obj);
                nz6 nz6Var = new nz6(tmaVar.e.getData(), new oma(tmaVar, null), (byte) 29);
                h93 h93Var = new h93(tmaVar, (byte) 2);
                this.b = true;
                return nz6Var.j(h93Var, this) == obj3 ? obj3 : obj2;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        w0f.b(obj);
                        w83 w83Var = tmaVar.e;
                        rma rmaVar = new rma(tmaVar, fy2Var, (byte) 0);
                        this.b = true;
                        if (w83Var.a(rmaVar, this) == obj3) {
                            obj2 = obj3;
                        }
                    } else {
                        if (!z2) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        w0f.b(obj);
                    }
                    return obj2;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    hca hcaVar = tmaVar.h;
                    if (hcaVar == null) {
                        pt5.e("localSessionData");
                        throw null;
                    }
                    tmaVar.d.getClass();
                    tmaVar.h = hca.a(hcaVar, null, uub.a(), null, 5);
                    return obj2;
                }
        }
    }
}
