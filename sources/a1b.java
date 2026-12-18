// default package

import android.util.Log;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a1b extends gyb implements l05 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ e1b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a1b(e1b e1bVar, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.c = e1bVar;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        e1b e1bVar = this.c;
        switch (b) {
            case 0:
                return new a1b(e1bVar, v03Var, (byte) 0);
            default:
                return new a1b(e1bVar, v03Var, (byte) 1);
        }
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        q13 q13Var = (q13) obj;
        v03 v03Var = (v03) obj2;
        switch (b) {
        }
        return ((a1b) create(q13Var, v03Var)).invokeSuspend(fscVar);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = fsc.a;
        byte b2 = 0;
        Object obj3 = r13.a;
        e1b e1bVar = this.c;
        v03 v03Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        wjf.b(obj);
                        return obj2;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wjf.b(obj);
                lu4 lu4Var = new lu4(e1bVar.e.getData(), new z0b(e1bVar, null), b2);
                ac3 ac3Var = new ac3(e1bVar, (byte) 2);
                this.b = true;
                return lu4Var.d(ac3Var, this) == obj3 ? obj3 : obj2;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        wjf.b(obj);
                        pb3 pb3Var = e1bVar.e;
                        c1b c1bVar = new c1b(e1bVar, v03Var, b2);
                        this.b = true;
                        if (pb3Var.a(c1bVar, this) == obj3) {
                            obj2 = obj3;
                        }
                    } else {
                        if (!z2) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wjf.b(obj);
                    }
                    return obj2;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    tqa tqaVar = e1bVar.h;
                    if (tqaVar == null) {
                        j36.e("localSessionData");
                        throw null;
                    }
                    e1bVar.d.getClass();
                    e1bVar.h = tqa.a(tqaVar, null, lac.a(), null, 5);
                    return obj2;
                }
        }
    }
}
