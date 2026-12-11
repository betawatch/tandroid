// default package

import android.util.Log;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rra extends hob implements tv4 {
    public boolean a;
    public /* synthetic */ vp4 b;
    public /* synthetic */ Throwable c;
    public final /* synthetic */ wra d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rra(wra wraVar, dz2 dz2Var) {
        super(3, dz2Var);
        this.d = wraVar;
    }

    @Override // tv4
    public final Object a(Object obj, Object obj2, Object obj3) {
        rra rraVar = new rra(this.d, (dz2) obj3);
        rraVar.b = (vp4) obj;
        rraVar.c = (Throwable) obj2;
        return rraVar.invokeSuspend(mhc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (!z) {
            w6f.b(obj);
            vp4 vp4Var = this.b;
            Throwable th = this.c;
            kha a = this.d.b.a(null);
            gha ghaVar = new gha(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = vp4Var.c(ghaVar, this);
            zz2 zz2Var = zz2.a;
            if (c == zz2Var) {
                return zz2Var;
            }
        } else {
            if (!z) {
                xpb.d("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w6f.b(obj);
        }
        return mhc.a;
    }
}
