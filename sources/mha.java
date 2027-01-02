// default package

import android.util.Log;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mha extends sdb implements bt4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ qha c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mha(qha qhaVar, iw2 iw2Var, byte b) {
        super(2, iw2Var);
        this.a = b;
        this.c = qhaVar;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        byte b = this.a;
        qha qhaVar = this.c;
        switch (b) {
            case 0:
                return new mha(qhaVar, iw2Var, (byte) 0);
            default:
                return new mha(qhaVar, iw2Var, (byte) 1);
        }
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        egf egfVar = egf.a;
        cx2 cx2Var = (cx2) obj;
        iw2 iw2Var = (iw2) obj2;
        switch (b) {
        }
        return ((mha) create(cx2Var, iw2Var)).invokeSuspend(egfVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [dx2, java.lang.Object] */
    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        egf egfVar = egf.a;
        byte b2 = 0;
        ?? r2 = 0;
        ?? r4 = dx2.a;
        qha qhaVar = this.c;
        iw2 iw2Var = null;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        d8i.b(obj);
                        return egfVar;
                    }
                    fce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d8i.b(obj);
                cu3 cu3Var = new cu3(qhaVar.e.getData(), new lha(qhaVar, null), r2 == true ? 1 : 0, (byte) 9);
                h73 h73Var = new h73(qhaVar, (byte) 2);
                this.b = true;
                return cu3Var.q(h73Var, this) == r4 ? r4 : egfVar;
            default:
                boolean z2 = this.b;
                try {
                    if (!z2) {
                        d8i.b(obj);
                        w63 w63Var = qhaVar.e;
                        oha ohaVar = new oha(qhaVar, iw2Var, b2);
                        this.b = true;
                        if (w63Var.a(ohaVar, this) == r4) {
                            egfVar = r4;
                        }
                    } else {
                        if (!z2) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d8i.b(obj);
                    }
                    return egfVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    t8a t8aVar = qhaVar.h;
                    if (t8aVar == null) {
                        mt5.e("localSessionData");
                        throw null;
                    }
                    qhaVar.d.getClass();
                    qhaVar.h = t8a.a(t8aVar, null, uye.a(), null, 5);
                    return egfVar;
                }
        }
    }
}
