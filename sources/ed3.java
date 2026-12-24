// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ed3 implements jv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ed3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    @Override // jv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, x13 x13Var) {
        dd3 dd3Var;
        int i;
        Object g;
        byte b = this.a;
        nuc nucVar = nuc.a;
        t23 t23Var = t23.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (x13Var instanceof dd3) {
                    dd3Var = (dd3) x13Var;
                    int i2 = dd3Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        dd3Var.b = i2 - TLObject.FLAG_31;
                        Object obj3 = dd3Var.a;
                        i = dd3Var.b;
                        if (i != 0) {
                            jmf.b(obj3);
                            jv4 jv4Var = (jv4) obj2;
                            yjb yjbVar = (yjb) obj;
                            if (yjbVar instanceof tm9) {
                                throw ((tm9) yjbVar).b;
                            }
                            if (yjbVar instanceof pb3) {
                                Object obj4 = ((pb3) yjbVar).b;
                                dd3Var.b = 1;
                                return jv4Var.c(obj4, dd3Var) == t23Var ? t23Var : nucVar;
                            }
                            if (!(yjbVar instanceof qq4 ? true : yjbVar instanceof ttc)) {
                                throw new su2();
                            }
                            w5c.h("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        } else {
                            if (i == 1) {
                                jmf.b(obj3);
                                return nucVar;
                            }
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                }
                dd3Var = new dd3(this, x13Var);
                Object obj32 = dd3Var.a;
                i = dd3Var.b;
                if (i != 0) {
                }
                return null;
            case 1:
                td3 td3Var = (td3) obj2;
                return ((td3Var.h.a0() instanceof qq4) || (g = td3Var.g(true, x13Var)) != t23Var) ? nucVar : g;
            default:
                ksa ksaVar = (ksa) obj;
                s2b s2bVar = (s2b) obj2;
                ksaVar.getClass();
                s2bVar.h = ksaVar;
                if (s2bVar.j) {
                    s2bVar.j = false;
                    s2bVar.b();
                }
                Object e = s2bVar.e(ksaVar.a.a, p2b.a, x13Var);
                return e == t23Var ? e : nucVar;
        }
    }
}
