// default package

import android.util.Log;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qqa extends hnb implements jv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ uqa c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qqa(uqa uqaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = uqaVar;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        uqa uqaVar = this.c;
        switch (b) {
            case 0:
                return new qqa(uqaVar, wy2Var, (byte) 0);
            default:
                return new qqa(uqaVar, wy2Var, (byte) 1);
        }
    }

    @Override // jv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((qqa) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, sz2] */
    @Override // og0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        byte b2 = 0;
        ?? r2 = 0;
        ?? r4 = sz2.a;
        uqa uqaVar = this.c;
        wy2 wy2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e6f.b(obj);
                        return vgcVar;
                    }
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e6f.b(obj);
                y17 y17Var = new y17(uqaVar.e.getData(), new pqa(uqaVar, null), r2 == true ? 1 : 0, (byte) 29);
                y93 y93Var = new y93(uqaVar, (byte) 2);
                this.b = true;
                return y17Var.k(y93Var, this) == r4 ? r4 : vgcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        e6f.b(obj);
                        n93 n93Var = uqaVar.e;
                        sqa sqaVar = new sqa(uqaVar, wy2Var, b2);
                        this.b = true;
                        if (n93Var.a(sqaVar, this) == r4) {
                            vgcVar = r4;
                        }
                    } else {
                        if (!z2) {
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        e6f.b(obj);
                    }
                    return vgcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    iga igaVar = uqaVar.h;
                    if (igaVar == null) {
                        yv5.e("localSessionData");
                        throw null;
                    }
                    uqaVar.d.getClass();
                    uqaVar.h = iga.a(igaVar, null, fzb.a(), null, 5);
                    return vgcVar;
                }
        }
    }
}
