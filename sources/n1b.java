// default package

import android.util.Log;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class n1b extends bzb implements q15 {
    public boolean a;
    public /* synthetic */ hv4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ s1b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1b(s1b s1bVar, v13 v13Var) {
        super(3, v13Var);
        this.d = s1bVar;
    }

    @Override // q15
    public final Object a(Object obj, Object obj2, Object obj3) {
        n1b n1bVar = new n1b(this.d, (v13) obj3);
        n1bVar.b = (hv4) obj;
        n1bVar.c = (Throwable) obj2;
        return n1bVar.invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            blf.b(obj);
            hv4 hv4Var = this.b;
            Throwable th = this.c;
            ora a = this.d.b.a(null);
            kra kraVar = new kra(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = hv4Var.c(kraVar, this);
            r23 r23Var = r23.a;
            if (c == r23Var) {
                return r23Var;
            }
        } else {
            if (!z) {
                qac.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            blf.b(obj);
        }
        return etc.a;
    }
}
