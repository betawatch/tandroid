// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class sif {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(i49 i49Var, qk4 qk4Var, w03 w03Var) {
        h49 h49Var;
        int i;
        try {
            if (w03Var instanceof h49) {
                h49Var = (h49) w03Var;
                int i2 = h49Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    h49Var.c = i2 - TLObject.FLAG_31;
                    Object obj = h49Var.b;
                    i = h49Var.c;
                    if (i != 0) {
                        wjf.b(obj);
                        if (h49Var.getContext().get(bt7.b) != i49Var) {
                            wzb.b("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        h49Var.a = qk4Var;
                        h49Var.c = 1;
                        ad1 ad1Var = new ad1(1, wbf.a(h49Var));
                        ad1Var.s();
                        i49Var.S(new d63(ad1Var, (byte) 1));
                        Object q = ad1Var.q();
                        r13 r13Var = r13.a;
                        if (q == r13Var) {
                            return r13Var;
                        }
                    } else {
                        if (i != 1) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        qk4Var = h49Var.a;
                        wjf.b(obj);
                    }
                    qk4Var.invoke();
                    return fsc.a;
                }
            }
            if (i != 0) {
            }
            qk4Var.invoke();
            return fsc.a;
        } catch (Throwable th) {
            qk4Var.invoke();
            throw th;
        }
        h49Var = new h49(w03Var);
        Object obj2 = h49Var.b;
        i = h49Var.c;
    }
}
