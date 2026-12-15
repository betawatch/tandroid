// default package

import android.util.Log;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ata extends spb implements gw4 {
    public boolean a;
    public /* synthetic */ iq4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ fta d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ata(fta ftaVar, qz2 qz2Var) {
        super(3, qz2Var);
        this.d = ftaVar;
    }

    @Override // gw4
    public final Object a(Object obj, Object obj2, Object obj3) {
        ata ataVar = new ata(this.d, (qz2) obj3);
        ataVar.b = (iq4) obj;
        ataVar.c = (Throwable) obj2;
        return ataVar.invokeSuspend(fjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            q8f.b(obj);
            iq4 iq4Var = this.b;
            Throwable th = this.c;
            uia a = this.d.b.a(null);
            qia qiaVar = new qia(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = iq4Var.c(qiaVar, this);
            m03 m03Var = m03.a;
            if (c == m03Var) {
                return m03Var;
            }
        } else {
            if (!z) {
                irb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            q8f.b(obj);
        }
        return fjc.a;
    }
}
