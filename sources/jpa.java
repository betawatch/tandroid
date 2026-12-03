// default package

import android.util.Log;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class jpa extends ulb implements bv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ npa c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jpa(npa npaVar, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.c = npaVar;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        npa npaVar = this.c;
        switch (b) {
            case 0:
                return new jpa(npaVar, xy2Var, (byte) 0);
            default:
                return new jpa(npaVar, xy2Var, (byte) 1);
        }
    }

    @Override // bv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        sz2 sz2Var = (sz2) obj;
        xy2 xy2Var = (xy2) obj2;
        switch (b) {
        }
        return ((jpa) create(sz2Var, xy2Var)).invokeSuspend(gfcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, tz2] */
    @Override // og0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        byte b2 = 0;
        ?? r2 = 0;
        ?? r4 = tz2.a;
        npa npaVar = this.c;
        xy2 xy2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        j4f.b(obj);
                        return gfcVar;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                o17 o17Var = new o17(npaVar.e.getData(), new ipa(npaVar, null), r2 == true ? 1 : 0, (byte) 29);
                z93 z93Var = new z93(npaVar, (byte) 2);
                this.b = true;
                return o17Var.k(z93Var, this) == r4 ? r4 : gfcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        j4f.b(obj);
                        o93 o93Var = npaVar.e;
                        lpa lpaVar = new lpa(npaVar, xy2Var, b2);
                        this.b = true;
                        if (o93Var.a(lpaVar, this) == r4) {
                            gfcVar = r4;
                        }
                    } else {
                        if (!z2) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j4f.b(obj);
                    }
                    return gfcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    bfa bfaVar = npaVar.h;
                    if (bfaVar == null) {
                        qv5.e("localSessionData");
                        throw null;
                    }
                    npaVar.d.getClass();
                    npaVar.h = bfa.a(bfaVar, null, oxb.a(), null, 5);
                    return gfcVar;
                }
        }
    }
}
