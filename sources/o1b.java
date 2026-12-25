// default package

import android.util.Log;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class o1b extends bzb implements o15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ s1b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o1b(s1b s1bVar, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.c = s1bVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        s1b s1bVar = this.c;
        switch (b) {
            case 0:
                return new o1b(s1bVar, v13Var, (byte) 0);
            default:
                return new o1b(s1bVar, v13Var, (byte) 1);
        }
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        q23 q23Var = (q23) obj;
        v13 v13Var = (v13) obj2;
        switch (b) {
        }
        return ((o1b) create(q23Var, v13Var)).invokeSuspend(etcVar);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = etc.a;
        Object obj3 = r23.a;
        s1b s1bVar = this.c;
        byte b2 = 1;
        v13 v13Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        blf.b(obj);
                        return obj2;
                    }
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                blf.b(obj);
                at4 at4Var = new at4(s1bVar.e.getData(), new n1b(s1bVar, null), b2);
                cd3 cd3Var = new cd3(s1bVar, (byte) 2);
                this.b = true;
                return at4Var.e(cd3Var, this) == obj3 ? obj3 : obj2;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        blf.b(obj);
                        rc3 rc3Var = s1bVar.e;
                        q1b q1bVar = new q1b(s1bVar, v13Var, (byte) 0);
                        this.b = true;
                        if (rc3Var.a(q1bVar, this) == obj3) {
                            obj2 = obj3;
                        }
                    } else {
                        if (!z2) {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        blf.b(obj);
                    }
                    return obj2;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    kra kraVar = s1bVar.h;
                    if (kraVar == null) {
                        n46.e("localSessionData");
                        throw null;
                    }
                    s1bVar.d.getClass();
                    s1bVar.h = kra.a(kraVar, null, cbc.a(), null, 5);
                    return obj2;
                }
        }
    }
}
