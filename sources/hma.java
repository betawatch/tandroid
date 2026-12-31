// default package

import android.util.Log;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hma extends ajb implements vu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ lma c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hma(lma lmaVar, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.c = lmaVar;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        lma lmaVar = this.c;
        switch (b) {
            case 0:
                return new hma(lmaVar, hx2Var, (byte) 0);
            default:
                return new hma(lmaVar, hx2Var, (byte) 1);
        }
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        cy2 cy2Var = (cy2) obj;
        hx2 hx2Var = (hx2) obj2;
        switch (b) {
        }
        return ((hma) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = fgf.a;
        Object obj3 = dy2.a;
        lma lmaVar = this.c;
        hx2 hx2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        x7i.b(obj);
                        return obj2;
                    }
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x7i.b(obj);
                nw3 nw3Var = new nw3((Object) lmaVar.e.getData(), (Object) new gma(lmaVar, null), (byte) 7);
                l83 l83Var = new l83(lmaVar, (byte) 2);
                this.b = true;
                return nw3Var.o(l83Var, this) == obj3 ? obj3 : obj2;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        x7i.b(obj);
                        a83 a83Var = lmaVar.e;
                        jma jmaVar = new jma(lmaVar, hx2Var, (byte) 0);
                        this.b = true;
                        if (a83Var.a(jmaVar, this) == obj3) {
                            obj2 = obj3;
                        }
                    } else {
                        if (!z2) {
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x7i.b(obj);
                    }
                    return obj2;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    gda gdaVar = lmaVar.h;
                    if (gdaVar == null) {
                        lv5.f("localSessionData");
                        throw null;
                    }
                    lmaVar.d.getClass();
                    lmaVar.h = gda.a(gdaVar, null, qye.a(), null, 5);
                    return obj2;
                }
        }
    }
}
