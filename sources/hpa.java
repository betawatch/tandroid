// default package

import android.util.Log;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hpa extends tlb implements bv4 {
    public boolean a;
    public /* synthetic */ fp4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ mpa d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hpa(mpa mpaVar, wy2 wy2Var) {
        super(3, wy2Var);
        this.d = mpaVar;
    }

    @Override // bv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        hpa hpaVar = new hpa(this.d, (wy2) obj3);
        hpaVar.b = (fp4) obj;
        hpaVar.c = (Throwable) obj2;
        return hpaVar.invokeSuspend(ffc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            j4f.b(obj);
            fp4 fp4Var = this.b;
            Throwable th = this.c;
            efa a = this.d.b.a(null);
            afa afaVar = new afa(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = fp4Var.c(afaVar, this);
            sz2 sz2Var = sz2.a;
            if (c == sz2Var) {
                return sz2Var;
            }
        } else {
            if (!z) {
                jnb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j4f.b(obj);
        }
        return ffc.a;
    }
}
