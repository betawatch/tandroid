// default package

import android.util.Log;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class jpa extends ulb implements av4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ npa c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jpa(npa npaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = npaVar;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        npa npaVar = this.c;
        switch (b) {
            case 0:
                return new jpa(npaVar, wy2Var, (byte) 0);
            default:
                return new jpa(npaVar, wy2Var, (byte) 1);
        }
    }

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((jpa) create(rz2Var, wy2Var)).invokeSuspend(gfcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, sz2] */
    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        byte b2 = 0;
        ?? r2 = 0;
        ?? r4 = sz2.a;
        npa npaVar = this.c;
        wy2 wy2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        k4f.b(obj);
                        return gfcVar;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k4f.b(obj);
                n17 n17Var = new n17(npaVar.e.getData(), new ipa(npaVar, null), r2 == true ? 1 : 0, (byte) 29);
                y93 y93Var = new y93(npaVar, (byte) 2);
                this.b = true;
                return n17Var.k(y93Var, this) == r4 ? r4 : gfcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        k4f.b(obj);
                        n93 n93Var = npaVar.e;
                        lpa lpaVar = new lpa(npaVar, wy2Var, b2);
                        this.b = true;
                        if (n93Var.a(lpaVar, this) == r4) {
                            gfcVar = r4;
                        }
                    } else {
                        if (!z2) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        k4f.b(obj);
                    }
                    return gfcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    bfa bfaVar = npaVar.h;
                    if (bfaVar == null) {
                        pv5.e("localSessionData");
                        throw null;
                    }
                    npaVar.d.getClass();
                    npaVar.h = bfa.a(bfaVar, null, pxb.a(), null, 5);
                    return gfcVar;
                }
        }
    }
}
