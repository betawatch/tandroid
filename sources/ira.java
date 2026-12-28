// default package

import android.util.Log;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ira extends dob implements kx4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ mra c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ira(mra mraVar, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.c = mraVar;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        mra mraVar = this.c;
        switch (b) {
            case 0:
                return new ira(mraVar, uy2Var, (byte) 0);
            default:
                return new ira(mraVar, uy2Var, (byte) 1);
        }
    }

    @Override // kx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        pz2 pz2Var = (pz2) obj;
        uy2 uy2Var = (uy2) obj2;
        switch (b) {
        }
        return ((ira) create(pz2Var, uy2Var)).invokeSuspend(j4fVar);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = j4f.a;
        Object obj3 = qz2.a;
        mra mraVar = this.c;
        uy2 uy2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        gwh.b(obj);
                        return obj2;
                    }
                    vce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gwh.b(obj);
                jf4 jf4Var = new jf4((Object) mraVar.e.getData(), (Object) new hra(mraVar, null), (byte) 3);
                z93 z93Var = new z93(mraVar, (byte) 2);
                this.b = true;
                return jf4Var.f(z93Var, this) == obj3 ? obj3 : obj2;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        gwh.b(obj);
                        o93 o93Var = mraVar.e;
                        kra kraVar = new kra(mraVar, uy2Var, (byte) 0);
                        this.b = true;
                        if (o93Var.a(kraVar, this) == obj3) {
                            obj2 = obj3;
                        }
                    } else {
                        if (!z2) {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        gwh.b(obj);
                    }
                    return obj2;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    uha uhaVar = mraVar.h;
                    if (uhaVar == null) {
                        uy5.f("localSessionData");
                        throw null;
                    }
                    mraVar.d.getClass();
                    mraVar.h = uha.a(uhaVar, null, tme.a(), null, 5);
                    return obj2;
                }
        }
    }
}
