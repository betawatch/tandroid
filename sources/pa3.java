// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class pa3 implements kq4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pa3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // kq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, nz2 nz2Var) {
        oa3 oa3Var;
        int i;
        Object g;
        byte b = this.a;
        emc emcVar = emc.a;
        j03 j03Var = j03.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (nz2Var instanceof oa3) {
                    oa3Var = (oa3) nz2Var;
                    int i2 = oa3Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        oa3Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = oa3Var.a;
                        i = oa3Var.b;
                        if (i != 0) {
                            jcf.b(obj3);
                            kq4 kq4Var = (kq4) obj2;
                            acb acbVar = (acb) obj;
                            if (acbVar instanceof zf9) {
                                throw ((zf9) acbVar).b;
                            }
                            if (acbVar instanceof a93) {
                                Object obj4 = ((a93) acbVar).b;
                                oa3Var.b = 1;
                                return kq4Var.c(obj4, oa3Var) == j03Var ? j03Var : emcVar;
                            }
                            if (!(acbVar instanceof pl4 ? true : acbVar instanceof klc)) {
                                throw new is2();
                            }
                            cub.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                jcf.b(obj3);
                                return emcVar;
                            }
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                oa3Var = new oa3(this, nz2Var);
                Object obj32 = oa3Var.a;
                i = oa3Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                eb3 eb3Var = (eb3) obj2;
                return ((eb3Var.h.P() instanceof pl4) || (g = eb3Var.g(true, nz2Var)) != j03Var) ? emcVar : g;
            default:
                ska skaVar = (ska) obj;
                cva cvaVar = (cva) obj2;
                skaVar.getClass();
                cvaVar.h = skaVar;
                if (cvaVar.j) {
                    cvaVar.j = false;
                    cvaVar.b();
                }
                Object e = cvaVar.e(skaVar.a.a, zua.a, nz2Var);
                return e == j03Var ? e : emcVar;
        }
    }
}
