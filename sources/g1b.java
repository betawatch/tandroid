// default package

import android.util.Log;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g1b extends uyb implements l15 {
    public boolean a;
    public /* synthetic */ cv4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ l1b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1b(l1b l1bVar, o13 o13Var) {
        super(3, o13Var);
        this.d = l1bVar;
    }

    @Override // l15
    public final Object a(Object obj, Object obj2, Object obj3) {
        g1b g1bVar = new g1b(this.d, (o13) obj3);
        g1bVar.b = (cv4) obj;
        g1bVar.c = (Throwable) obj2;
        return g1bVar.invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            c4h.b(obj);
            cv4 cv4Var = this.b;
            Throwable th = this.c;
            hra a = this.d.b.a(null);
            dra draVar = new dra(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = cv4Var.c(draVar, this);
            k23 k23Var = k23.a;
            if (c == k23Var) {
                return k23Var;
            }
        } else {
            if (!z) {
                ujd.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c4h.b(obj);
        }
        return fce.a;
    }
}
