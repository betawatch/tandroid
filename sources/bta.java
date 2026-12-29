// default package

import android.util.Log;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bta extends lqb implements lx4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ fta c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bta(fta ftaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = ftaVar;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        fta ftaVar = this.c;
        switch (b) {
            case 0:
                return new bta(ftaVar, wy2Var, (byte) 0);
            default:
                return new bta(ftaVar, wy2Var, (byte) 1);
        }
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((bta) create(rz2Var, wy2Var)).invokeSuspend(a8fVar);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = a8f.a;
        Object obj3 = sz2.a;
        fta ftaVar = this.c;
        wy2 wy2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        wzh.b(obj);
                        return obj2;
                    }
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wzh.b(obj);
                kf4 kf4Var = new kf4((Object) ftaVar.e.getData(), (Object) new ata(ftaVar, null), (byte) 3);
                aa3 aa3Var = new aa3(ftaVar, (byte) 2);
                this.b = true;
                return kf4Var.f(aa3Var, this) == obj3 ? obj3 : obj2;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        wzh.b(obj);
                        p93 p93Var = ftaVar.e;
                        dta dtaVar = new dta(ftaVar, wy2Var, (byte) 0);
                        this.b = true;
                        if (p93Var.a(dtaVar, this) == obj3) {
                            obj2 = obj3;
                        }
                    } else {
                        if (!z2) {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wzh.b(obj);
                    }
                    return obj2;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    oja ojaVar = ftaVar.h;
                    if (ojaVar == null) {
                        vy5.f("localSessionData");
                        throw null;
                    }
                    ftaVar.d.getClass();
                    ftaVar.h = oja.a(ojaVar, null, upe.a(), null, 5);
                    return obj2;
                }
        }
    }
}
