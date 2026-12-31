// default package

import android.util.Log;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gma extends ajb implements xu4 {
    public boolean a;
    public /* synthetic */ uo4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ lma d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gma(lma lmaVar, hx2 hx2Var) {
        super(3, hx2Var);
        this.d = lmaVar;
    }

    @Override // xu4
    public final Object a(Object obj, Object obj2, Object obj3) {
        gma gmaVar = new gma(this.d, (hx2) obj3);
        gmaVar.b = (uo4) obj;
        gmaVar.c = (Throwable) obj2;
        return gmaVar.invokeSuspend(fgf.a);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            x7i.b(obj);
            uo4 uo4Var = this.b;
            Throwable th = this.c;
            kda a = this.d.b.a(null);
            gda gdaVar = new gda(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = uo4Var.c(gdaVar, this);
            dy2 dy2Var = dy2.a;
            if (c == dy2Var) {
                return dy2Var;
            }
        } else {
            if (!z) {
                une.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x7i.b(obj);
        }
        return fgf.a;
    }
}
