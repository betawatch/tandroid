// default package

import android.util.Log;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lha extends sdb implements dt4 {
    public boolean a;
    public /* synthetic */ an4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ qha d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lha(qha qhaVar, iw2 iw2Var) {
        super(3, iw2Var);
        this.d = qhaVar;
    }

    @Override // dt4
    public final Object a(Object obj, Object obj2, Object obj3) {
        lha lhaVar = new lha(this.d, (iw2) obj3);
        lhaVar.b = (an4) obj;
        lhaVar.c = (Throwable) obj2;
        return lhaVar.invokeSuspend(egf.a);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            d8i.b(obj);
            an4 an4Var = this.b;
            Throwable th = this.c;
            x8a a = this.d.b.a(null);
            t8a t8aVar = new t8a(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = an4Var.c(t8aVar, this);
            dx2 dx2Var = dx2.a;
            if (c == dx2Var) {
                return dx2Var;
            }
        } else {
            if (!z) {
                fce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d8i.b(obj);
        }
        return egf.a;
    }
}
