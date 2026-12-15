// default package

import android.util.Log;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class dta extends zpb implements iw4 {
    public boolean a;
    public /* synthetic */ kq4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ ita d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dta(ita itaVar, qz2 qz2Var) {
        super(3, qz2Var);
        this.d = itaVar;
    }

    @Override // iw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        dta dtaVar = new dta(this.d, (qz2) obj3);
        dtaVar.b = (kq4) obj;
        dtaVar.c = (Throwable) obj2;
        return dtaVar.invokeSuspend(mjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            a9f.b(obj);
            kq4 kq4Var = this.b;
            Throwable th = this.c;
            xia a = this.d.b.a(null);
            tia tiaVar = new tia(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = kq4Var.c(tiaVar, this);
            m03 m03Var = m03.a;
            if (c == m03Var) {
                return m03Var;
            }
        } else {
            if (!z) {
                prb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            a9f.b(obj);
        }
        return mjc.a;
    }
}
