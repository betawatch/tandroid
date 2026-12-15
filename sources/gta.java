// default package

import android.util.Log;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gta extends fqb implements lw4 {
    public boolean a;
    public /* synthetic */ lq4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ lta d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gta(lta ltaVar, qz2 qz2Var) {
        super(3, qz2Var);
        this.d = ltaVar;
    }

    @Override // lw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        gta gtaVar = new gta(this.d, (qz2) obj3);
        gtaVar.b = (lq4) obj;
        gtaVar.c = (Throwable) obj2;
        return gtaVar.invokeSuspend(qjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            e9f.b(obj);
            lq4 lq4Var = this.b;
            Throwable th = this.c;
            aja a = this.d.b.a(null);
            wia wiaVar = new wia(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = lq4Var.c(wiaVar, this);
            m03 m03Var = m03.a;
            if (c == m03Var) {
                return m03Var;
            }
        } else {
            if (!z) {
                vrb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e9f.b(obj);
        }
        return qjc.a;
    }
}
