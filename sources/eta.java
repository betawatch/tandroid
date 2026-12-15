// default package

import android.util.Log;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class eta extends dqb implements jw4 {
    public boolean a;
    public /* synthetic */ lq4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ jta d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eta(jta jtaVar, qz2 qz2Var) {
        super(3, qz2Var);
        this.d = jtaVar;
    }

    @Override // jw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        eta etaVar = new eta(this.d, (qz2) obj3);
        etaVar.b = (lq4) obj;
        etaVar.c = (Throwable) obj2;
        return etaVar.invokeSuspend(ojc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            c9f.b(obj);
            lq4 lq4Var = this.b;
            Throwable th = this.c;
            yia a = this.d.b.a(null);
            uia uiaVar = new uia(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = lq4Var.c(uiaVar, this);
            m03 m03Var = m03.a;
            if (c == m03Var) {
                return m03Var;
            }
        } else {
            if (!z) {
                trb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c9f.b(obj);
        }
        return ojc.a;
    }
}
