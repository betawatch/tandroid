// default package

import android.util.Log;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class g2b extends b0c implements k15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ k2b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g2b(k2b k2bVar, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.c = k2bVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        k2b k2bVar = this.c;
        switch (b) {
            case 0:
                return new g2b(k2bVar, p13Var, (byte) 0);
            default:
                return new g2b(k2bVar, p13Var, (byte) 1);
        }
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        k23 k23Var = (k23) obj;
        p13 p13Var = (p13) obj2;
        switch (b) {
        }
        return ((g2b) create(k23Var, p13Var)).invokeSuspend(rdeVar);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = rde.a;
        Object obj3 = l23.a;
        k2b k2bVar = this.c;
        byte b2 = 1;
        p13 p13Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        q5h.b(obj);
                        return obj2;
                    }
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q5h.b(obj);
                us4 us4Var = new us4(k2bVar.e.getData(), new f2b(k2bVar, null), b2);
                wc3 wc3Var = new wc3(k2bVar, (byte) 2);
                this.b = true;
                return us4Var.f(wc3Var, this) == obj3 ? obj3 : obj2;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        q5h.b(obj);
                        lc3 lc3Var = k2bVar.e;
                        i2b i2bVar = new i2b(k2bVar, p13Var, (byte) 0);
                        this.b = true;
                        if (lc3Var.a(i2bVar, this) == obj3) {
                            obj2 = obj3;
                        }
                    } else {
                        if (!z2) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        q5h.b(obj);
                    }
                    return obj2;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    csa csaVar = k2bVar.h;
                    if (csaVar == null) {
                        i46.f("localSessionData");
                        throw null;
                    }
                    k2bVar.d.getClass();
                    k2bVar.h = csa.a(csaVar, null, rvd.a(), null, 5);
                    return obj2;
                }
        }
    }
}
