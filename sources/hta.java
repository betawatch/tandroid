// default package

import android.util.Log;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hta extends fqb implements jw4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ lta c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hta(lta ltaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = ltaVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        lta ltaVar = this.c;
        switch (b) {
            case 0:
                return new hta(ltaVar, qz2Var, (byte) 0);
            default:
                return new hta(ltaVar, qz2Var, (byte) 1);
        }
    }

    @Override // jw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((hta) create(l03Var, qz2Var)).invokeSuspend(qjcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, m03] */
    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        byte b2 = 0;
        ?? r2 = 0;
        ?? r4 = m03.a;
        lta ltaVar = this.c;
        qz2 qz2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e9f.b(obj);
                        return qjcVar;
                    }
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e9f.b(obj);
                x37 x37Var = new x37(ltaVar.e.getData(), new gta(ltaVar, null), r2 == true ? 1 : 0, (byte) 28);
                ua3 ua3Var = new ua3(ltaVar, (byte) 2);
                this.b = true;
                return x37Var.g(ua3Var, this) == r4 ? r4 : qjcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        e9f.b(obj);
                        ja3 ja3Var = ltaVar.e;
                        jta jtaVar = new jta(ltaVar, qz2Var, b2);
                        this.b = true;
                        if (ja3Var.a(jtaVar, this) == r4) {
                            qjcVar = r4;
                        }
                    } else {
                        if (!z2) {
                            vrb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        e9f.b(obj);
                    }
                    return qjcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    wia wiaVar = ltaVar.h;
                    if (wiaVar == null) {
                        gy5.e("localSessionData");
                        throw null;
                    }
                    ltaVar.d.getClass();
                    ltaVar.h = wia.a(wiaVar, null, d2c.a(), null, 5);
                    return qjcVar;
                }
        }
    }
}
