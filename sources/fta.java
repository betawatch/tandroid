// default package

import android.util.Log;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fta extends dqb implements hw4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ jta c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fta(jta jtaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = jtaVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        jta jtaVar = this.c;
        switch (b) {
            case 0:
                return new fta(jtaVar, qz2Var, (byte) 0);
            default:
                return new fta(jtaVar, qz2Var, (byte) 1);
        }
    }

    @Override // hw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((fta) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, m03] */
    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        byte b2 = 0;
        ?? r2 = 0;
        ?? r4 = m03.a;
        jta jtaVar = this.c;
        qz2 qz2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        c9f.b(obj);
                        return ojcVar;
                    }
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c9f.b(obj);
                v37 v37Var = new v37(jtaVar.e.getData(), new eta(jtaVar, null), r2 == true ? 1 : 0, (byte) 28);
                ua3 ua3Var = new ua3(jtaVar, (byte) 2);
                this.b = true;
                return v37Var.g(ua3Var, this) == r4 ? r4 : ojcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        c9f.b(obj);
                        ja3 ja3Var = jtaVar.e;
                        hta htaVar = new hta(jtaVar, qz2Var, b2);
                        this.b = true;
                        if (ja3Var.a(htaVar, this) == r4) {
                            ojcVar = r4;
                        }
                    } else {
                        if (!z2) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c9f.b(obj);
                    }
                    return ojcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    uia uiaVar = jtaVar.h;
                    if (uiaVar == null) {
                        ey5.e("localSessionData");
                        throw null;
                    }
                    jtaVar.d.getClass();
                    jtaVar.h = uia.a(uiaVar, null, b2c.a(), null, 5);
                    return ojcVar;
                }
        }
    }
}
