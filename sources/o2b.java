// default package

import android.util.Log;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class o2b extends i0c implements q15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ s2b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o2b(s2b s2bVar, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.c = s2bVar;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        s2b s2bVar = this.c;
        switch (b) {
            case 0:
                return new o2b(s2bVar, x13Var, (byte) 0);
            default:
                return new o2b(s2bVar, x13Var, (byte) 1);
        }
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        s23 s23Var = (s23) obj;
        x13 x13Var = (x13) obj2;
        switch (b) {
        }
        return ((o2b) create(s23Var, x13Var)).invokeSuspend(nucVar);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = nuc.a;
        Object obj3 = t23.a;
        s2b s2bVar = this.c;
        byte b2 = 1;
        x13 x13Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        jmf.b(obj);
                        return obj2;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jmf.b(obj);
                ct4 ct4Var = new ct4(s2bVar.e.getData(), new n2b(s2bVar, null), b2);
                ed3 ed3Var = new ed3(s2bVar, (byte) 2);
                this.b = true;
                return ct4Var.e(ed3Var, this) == obj3 ? obj3 : obj2;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        jmf.b(obj);
                        tc3 tc3Var = s2bVar.e;
                        q2b q2bVar = new q2b(s2bVar, x13Var, (byte) 0);
                        this.b = true;
                        if (tc3Var.a(q2bVar, this) == obj3) {
                            obj2 = obj3;
                        }
                    } else {
                        if (!z2) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        jmf.b(obj);
                    }
                    return obj2;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    ksa ksaVar = s2bVar.h;
                    if (ksaVar == null) {
                        q46.e("localSessionData");
                        throw null;
                    }
                    s2bVar.d.getClass();
                    s2bVar.h = ksa.a(ksaVar, null, ncc.a(), null, 5);
                    return obj2;
                }
        }
    }
}
