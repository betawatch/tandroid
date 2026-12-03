// default package

import android.util.Log;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ipa extends tlb implements zu4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ mpa c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ipa(mpa mpaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = mpaVar;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        mpa mpaVar = this.c;
        switch (b) {
            case 0:
                return new ipa(mpaVar, wy2Var, (byte) 0);
            default:
                return new ipa(mpaVar, wy2Var, (byte) 1);
        }
    }

    @Override // zu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((ipa) create(rz2Var, wy2Var)).invokeSuspend(ffcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, sz2] */
    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        byte b2 = 0;
        ?? r2 = 0;
        ?? r4 = sz2.a;
        mpa mpaVar = this.c;
        wy2 wy2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        j4f.b(obj);
                        return ffcVar;
                    }
                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                m17 m17Var = new m17(mpaVar.e.getData(), new hpa(mpaVar, null), r2 == true ? 1 : 0, (byte) 29);
                y93 y93Var = new y93(mpaVar, (byte) 2);
                this.b = true;
                return m17Var.k(y93Var, this) == r4 ? r4 : ffcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        j4f.b(obj);
                        n93 n93Var = mpaVar.e;
                        kpa kpaVar = new kpa(mpaVar, wy2Var, b2);
                        this.b = true;
                        if (n93Var.a(kpaVar, this) == r4) {
                            ffcVar = r4;
                        }
                    } else {
                        if (!z2) {
                            jnb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j4f.b(obj);
                    }
                    return ffcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    afa afaVar = mpaVar.h;
                    if (afaVar == null) {
                        ov5.e("localSessionData");
                        throw null;
                    }
                    mpaVar.d.getClass();
                    mpaVar.h = afa.a(afaVar, null, oxb.a(), null, 5);
                    return ffcVar;
                }
        }
    }
}
