// default package

import android.util.Log;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hra extends dob implements mx4 {
    public boolean a;
    public /* synthetic */ fr4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ mra d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hra(mra mraVar, uy2 uy2Var) {
        super(3, uy2Var);
        this.d = mraVar;
    }

    @Override // mx4
    public final Object a(Object obj, Object obj2, Object obj3) {
        hra hraVar = new hra(this.d, (uy2) obj3);
        hraVar.b = (fr4) obj;
        hraVar.c = (Throwable) obj2;
        return hraVar.invokeSuspend(j4f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            gwh.b(obj);
            fr4 fr4Var = this.b;
            Throwable th = this.c;
            yha a = this.d.b.a(null);
            uha uhaVar = new uha(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = fr4Var.c(uhaVar, this);
            qz2 qz2Var = qz2.a;
            if (c == qz2Var) {
                return qz2Var;
            }
        } else {
            if (!z) {
                vce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gwh.b(obj);
        }
        return j4f.a;
    }
}
