// default package

import android.util.Log;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class h1b extends uyb implements j15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ l1b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h1b(l1b l1bVar, o13 o13Var, byte b) {
        super(2, o13Var);
        this.a = b;
        this.c = l1bVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        byte b = this.a;
        l1b l1bVar = this.c;
        switch (b) {
            case 0:
                return new h1b(l1bVar, o13Var, (byte) 0);
            default:
                return new h1b(l1bVar, o13Var, (byte) 1);
        }
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fce fceVar = fce.a;
        j23 j23Var = (j23) obj;
        o13 o13Var = (o13) obj2;
        switch (b) {
        }
        return ((h1b) create(j23Var, o13Var)).invokeSuspend(fceVar);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = fce.a;
        Object obj3 = k23.a;
        l1b l1bVar = this.c;
        byte b2 = 1;
        o13 o13Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        c4h.b(obj);
                        return obj2;
                    }
                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c4h.b(obj);
                ts4 ts4Var = new ts4(l1bVar.e.getData(), new g1b(l1bVar, null), b2);
                vc3 vc3Var = new vc3(l1bVar, (byte) 2);
                this.b = true;
                return ts4Var.f(vc3Var, this) == obj3 ? obj3 : obj2;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        c4h.b(obj);
                        kc3 kc3Var = l1bVar.e;
                        j1b j1bVar = new j1b(l1bVar, o13Var, (byte) 0);
                        this.b = true;
                        if (kc3Var.a(j1bVar, this) == obj3) {
                            obj2 = obj3;
                        }
                    } else {
                        if (!z2) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c4h.b(obj);
                    }
                    return obj2;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    dra draVar = l1bVar.h;
                    if (draVar == null) {
                        g46.f("localSessionData");
                        throw null;
                    }
                    l1bVar.d.getClass();
                    l1bVar.h = dra.a(draVar, null, eud.a(), null, 5);
                    return obj2;
                }
        }
    }
}
