// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ac3 implements eu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ac3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // eu4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, v03 v03Var) {
        zb3 zb3Var;
        int i;
        Object g;
        byte b = this.a;
        fsc fscVar = fsc.a;
        r13 r13Var = r13.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (v03Var instanceof zb3) {
                    zb3Var = (zb3) v03Var;
                    int i2 = zb3Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        zb3Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = zb3Var.a;
                        i = zb3Var.b;
                        if (i != 0) {
                            wjf.b(obj3);
                            eu4 eu4Var = (eu4) obj2;
                            aib aibVar = (aib) obj;
                            if (aibVar instanceof zk9) {
                                throw ((zk9) aibVar).b;
                            }
                            if (aibVar instanceof la3) {
                                Object obj4 = ((la3) aibVar).b;
                                zb3Var.b = 1;
                                return eu4Var.c(obj4, zb3Var) == r13Var ? r13Var : fscVar;
                            }
                            if (!(aibVar instanceof kp4 ? true : aibVar instanceof lrc)) {
                                throw new pt2();
                            }
                            wzb.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                wjf.b(obj3);
                                return fscVar;
                            }
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                zb3Var = new zb3(this, v03Var);
                Object obj32 = zb3Var.a;
                i = zb3Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                pc3 pc3Var = (pc3) obj2;
                return ((pc3Var.h.a0() instanceof kp4) || (g = pc3Var.g(true, v03Var)) != r13Var) ? fscVar : g;
            default:
                tqa tqaVar = (tqa) obj;
                e1b e1bVar = (e1b) obj2;
                tqaVar.getClass();
                e1bVar.h = tqaVar;
                if (e1bVar.j) {
                    e1bVar.j = false;
                    e1bVar.b();
                }
                Object e = e1bVar.e(tqaVar.a.a, b1b.a, v03Var);
                return e == r13Var ? e : fscVar;
        }
    }
}
