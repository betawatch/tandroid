// default package

import android.util.Log;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cra extends pnb implements qv4 {
    public boolean a;
    public /* synthetic */ rp4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ hra d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cra(hra hraVar, bz2 bz2Var) {
        super(3, bz2Var);
        this.d = hraVar;
    }

    @Override // qv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        cra craVar = new cra(this.d, (bz2) obj3);
        craVar.b = (rp4) obj;
        craVar.c = (Throwable) obj2;
        return craVar.invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            i6f.b(obj);
            rp4 rp4Var = this.b;
            Throwable th = this.c;
            xga a = this.d.b.a(null);
            tga tgaVar = new tga(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = rp4Var.c(tgaVar, this);
            xz2 xz2Var = xz2.a;
            if (c == xz2Var) {
                return xz2Var;
            }
        } else {
            if (!z) {
                fpb.c("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i6f.b(obj);
        }
        return chc.a;
    }
}
