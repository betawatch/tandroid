// default package

import android.util.Log;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class eta extends zpb implements gw4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ita c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eta(ita itaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = itaVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        ita itaVar = this.c;
        switch (b) {
            case 0:
                return new eta(itaVar, qz2Var, (byte) 0);
            default:
                return new eta(itaVar, qz2Var, (byte) 1);
        }
    }

    @Override // gw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((eta) create(l03Var, qz2Var)).invokeSuspend(mjcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, m03] */
    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        byte b2 = 0;
        ?? r2 = 0;
        ?? r4 = m03.a;
        ita itaVar = this.c;
        qz2 qz2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        a9f.b(obj);
                        return mjcVar;
                    }
                    prb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                a9f.b(obj);
                u37 u37Var = new u37(itaVar.e.getData(), new dta(itaVar, null), r2 == true ? 1 : 0, (byte) 28);
                ua3 ua3Var = new ua3(itaVar, (byte) 2);
                this.b = true;
                return u37Var.g(ua3Var, this) == r4 ? r4 : mjcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        a9f.b(obj);
                        ja3 ja3Var = itaVar.e;
                        gta gtaVar = new gta(itaVar, qz2Var, b2);
                        this.b = true;
                        if (ja3Var.a(gtaVar, this) == r4) {
                            mjcVar = r4;
                        }
                    } else {
                        if (!z2) {
                            prb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        a9f.b(obj);
                    }
                    return mjcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    tia tiaVar = itaVar.h;
                    if (tiaVar == null) {
                        dy5.e("localSessionData");
                        throw null;
                    }
                    itaVar.d.getClass();
                    itaVar.h = tia.a(tiaVar, null, z1c.a(), null, 5);
                    return mjcVar;
                }
        }
    }
}
