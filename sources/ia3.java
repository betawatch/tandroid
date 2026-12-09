// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ia3 implements xp4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ia3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // xp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, gz2 gz2Var) {
        ha3 ha3Var;
        int i;
        Object g;
        byte b = this.a;
        whc whcVar = whc.a;
        c03 c03Var = c03.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (gz2Var instanceof ha3) {
                    ha3Var = (ha3) gz2Var;
                    int i2 = ha3Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        ha3Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = ha3Var.a;
                        i = ha3Var.b;
                        if (i != 0) {
                            f7f.b(obj3);
                            xp4 xp4Var = (xp4) obj2;
                            t8b t8bVar = (t8b) obj;
                            if (t8bVar instanceof fd9) {
                                throw ((fd9) t8bVar).b;
                            }
                            if (t8bVar instanceof t83) {
                                Object obj4 = ((t83) t8bVar).b;
                                ha3Var.b = 1;
                                return xp4Var.c(obj4, ha3Var) == c03Var ? c03Var : whcVar;
                            }
                            if (!(t8bVar instanceof el4 ? true : t8bVar instanceof ehc)) {
                                throw new zr2();
                            }
                            bqb.d("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                f7f.b(obj3);
                                return whcVar;
                            }
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                ha3Var = new ha3(this, gz2Var);
                Object obj32 = ha3Var.a;
                i = ha3Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                xa3 xa3Var = (xa3) obj2;
                return ((xa3Var.h.D() instanceof el4) || (g = xa3Var.g(true, gz2Var)) != c03Var) ? whcVar : g;
            default:
                oha ohaVar = (oha) obj;
                dsa dsaVar = (dsa) obj2;
                ohaVar.getClass();
                dsaVar.h = ohaVar;
                if (dsaVar.j) {
                    dsaVar.j = false;
                    dsaVar.b();
                }
                Object e = dsaVar.e(ohaVar.a.a, asa.a, gz2Var);
                return e == c03Var ? e : whcVar;
        }
    }
}
