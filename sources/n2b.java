// default package

import android.util.Log;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class n2b extends i0c implements s15 {
    public boolean a;
    public /* synthetic */ jv4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ s2b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2b(s2b s2bVar, x13 x13Var) {
        super(3, x13Var);
        this.d = s2bVar;
    }

    @Override // s15
    public final Object a(Object obj, Object obj2, Object obj3) {
        n2b n2bVar = new n2b(this.d, (x13) obj3);
        n2bVar.b = (jv4) obj;
        n2bVar.c = (Throwable) obj2;
        return n2bVar.invokeSuspend(nuc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            jmf.b(obj);
            jv4 jv4Var = this.b;
            Throwable th = this.c;
            osa a = this.d.b.a(null);
            ksa ksaVar = new ksa(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = jv4Var.c(ksaVar, this);
            t23 t23Var = t23.a;
            if (c == t23Var) {
                return t23Var;
            }
        } else {
            if (!z) {
                w5c.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jmf.b(obj);
        }
        return nuc.a;
    }
}
