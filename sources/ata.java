// default package

import android.util.Log;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ata extends lqb implements nx4 {
    public boolean a;
    public /* synthetic */ gr4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ fta d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ata(fta ftaVar, wy2 wy2Var) {
        super(3, wy2Var);
        this.d = ftaVar;
    }

    @Override // nx4
    public final Object a(Object obj, Object obj2, Object obj3) {
        ata ataVar = new ata(this.d, (wy2) obj3);
        ataVar.b = (gr4) obj;
        ataVar.c = (Throwable) obj2;
        return ataVar.invokeSuspend(a8f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            wzh.b(obj);
            gr4 gr4Var = this.b;
            Throwable th = this.c;
            sja a = this.d.b.a(null);
            oja ojaVar = new oja(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = gr4Var.c(ojaVar, this);
            sz2 sz2Var = sz2.a;
            if (c == sz2Var) {
                return sz2Var;
            }
        } else {
            if (!z) {
                rfe.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wzh.b(obj);
        }
        return a8f.a;
    }
}
