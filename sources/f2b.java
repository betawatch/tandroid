// default package

import android.util.Log;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class f2b extends b0c implements m15 {
    public boolean a;
    public /* synthetic */ dv4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ k2b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2b(k2b k2bVar, p13 p13Var) {
        super(3, p13Var);
        this.d = k2bVar;
    }

    @Override // m15
    public final Object a(Object obj, Object obj2, Object obj3) {
        f2b f2bVar = new f2b(this.d, (p13) obj3);
        f2bVar.b = (dv4) obj;
        f2bVar.c = (Throwable) obj2;
        return f2bVar.invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            q5h.b(obj);
            dv4 dv4Var = this.b;
            Throwable th = this.c;
            gsa a = this.d.b.a(null);
            csa csaVar = new csa(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = dv4Var.c(csaVar, this);
            l23 l23Var = l23.a;
            if (c == l23Var) {
                return l23Var;
            }
        } else {
            if (!z) {
                dld.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            q5h.b(obj);
        }
        return rde.a;
    }
}
