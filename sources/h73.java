// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h73 implements an4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h73(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // an4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, iw2 iw2Var) {
        g73 g73Var;
        int i;
        Object g;
        byte b = this.a;
        egf egfVar = egf.a;
        dx2 dx2Var = dx2.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (iw2Var instanceof g73) {
                    g73Var = (g73) iw2Var;
                    int i2 = g73Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        g73Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = g73Var.a;
                        i = g73Var.b;
                        if (i != 0) {
                            d8i.b(obj3);
                            an4 an4Var = (an4) obj2;
                            jya jyaVar = (jya) obj;
                            if (jyaVar instanceof d69) {
                                throw ((d69) jyaVar).b;
                            }
                            if (jyaVar instanceof s53) {
                                Object obj4 = ((s53) jyaVar).b;
                                g73Var.b = 1;
                                return an4Var.c(obj4, g73Var) == dx2Var ? dx2Var : egfVar;
                            }
                            if (!(jyaVar instanceof hi4 ? true : jyaVar instanceof lff)) {
                                throw new kp2();
                            }
                            fce.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                d8i.b(obj3);
                                return egfVar;
                            }
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                g73Var = new g73(this, iw2Var);
                Object obj32 = g73Var.a;
                i = g73Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                w73 w73Var = (w73) obj2;
                return ((w73Var.h.r() instanceof hi4) || (g = w73Var.g(true, iw2Var)) != dx2Var) ? egfVar : g;
            default:
                t8a t8aVar = (t8a) obj;
                qha qhaVar = (qha) obj2;
                t8aVar.getClass();
                qhaVar.h = t8aVar;
                if (qhaVar.j) {
                    qhaVar.j = false;
                    qhaVar.b();
                }
                Object e = qhaVar.e(t8aVar.a.a, nha.a, iw2Var);
                return e == dx2Var ? e : egfVar;
        }
    }
}
