// default package

import android.util.Log;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bta extends spb implements ew4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ fta c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bta(fta ftaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = ftaVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        fta ftaVar = this.c;
        switch (b) {
            case 0:
                return new bta(ftaVar, qz2Var, (byte) 0);
            default:
                return new bta(ftaVar, qz2Var, (byte) 1);
        }
    }

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((bta) create(l03Var, qz2Var)).invokeSuspend(fjcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, m03] */
    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        byte b2 = 0;
        ?? r2 = 0;
        ?? r4 = m03.a;
        fta ftaVar = this.c;
        qz2 qz2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        q8f.b(obj);
                        return fjcVar;
                    }
                    irb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q8f.b(obj);
                r37 r37Var = new r37(ftaVar.e.getData(), new ata(ftaVar, null), r2 == true ? 1 : 0, (byte) 28);
                ua3 ua3Var = new ua3(ftaVar, (byte) 2);
                this.b = true;
                return r37Var.g(ua3Var, this) == r4 ? r4 : fjcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        q8f.b(obj);
                        ja3 ja3Var = ftaVar.e;
                        dta dtaVar = new dta(ftaVar, qz2Var, b2);
                        this.b = true;
                        if (ja3Var.a(dtaVar, this) == r4) {
                            fjcVar = r4;
                        }
                    } else {
                        if (!z2) {
                            irb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        q8f.b(obj);
                    }
                    return fjcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    qia qiaVar = ftaVar.h;
                    if (qiaVar == null) {
                        by5.e("localSessionData");
                        throw null;
                    }
                    ftaVar.d.getClass();
                    ftaVar.h = qia.a(qiaVar, null, s1c.a(), null, 5);
                    return fjcVar;
                }
        }
    }
}
