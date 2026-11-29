// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class h93 implements qn4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h93(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // qn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, fy2 fy2Var) {
        g93 g93Var;
        int i;
        Object g;
        byte b = this.a;
        icc iccVar = icc.a;
        bz2 bz2Var = bz2.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (fy2Var instanceof g93) {
                    g93Var = (g93) fy2Var;
                    int i2 = g93Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        g93Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = g93Var.a;
                        i = g93Var.b;
                        if (i != 0) {
                            w0f.b(obj3);
                            qn4 qn4Var = (qn4) obj2;
                            c3b c3bVar = (c3b) obj;
                            if (c3bVar instanceof p79) {
                                throw ((p79) c3bVar).b;
                            }
                            if (c3bVar instanceof s73) {
                                Object obj4 = ((s73) c3bVar).b;
                                g93Var.b = 1;
                                return qn4Var.c(obj4, g93Var) == bz2Var ? bz2Var : iccVar;
                            }
                            if (!(c3bVar instanceof yi4 ? true : c3bVar instanceof qbc)) {
                                throw new fr2();
                            }
                            okb.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                w0f.b(obj3);
                                return iccVar;
                            }
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                g93Var = new g93(this, fy2Var);
                Object obj32 = g93Var.a;
                i = g93Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                w93 w93Var = (w93) obj2;
                return ((w93Var.h.p() instanceof yi4) || (g = w93Var.g(true, fy2Var)) != bz2Var) ? iccVar : g;
            default:
                hca hcaVar = (hca) obj;
                tma tmaVar = (tma) obj2;
                hcaVar.getClass();
                tmaVar.h = hcaVar;
                if (tmaVar.j) {
                    tmaVar.j = false;
                    tmaVar.b();
                }
                Object e = tmaVar.e(hcaVar.a.a, qma.a, fy2Var);
                return e == bz2Var ? e : iccVar;
        }
    }
}
