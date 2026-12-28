// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class lvh {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(ex8 ex8Var, uh4 uh4Var, vy2 vy2Var) {
        dx8 dx8Var;
        int i;
        try {
            if (vy2Var instanceof dx8) {
                dx8Var = (dx8) vy2Var;
                int i2 = dx8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    dx8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = dx8Var.b;
                    i = dx8Var.c;
                    if (i != 0) {
                        gwh.b(obj);
                        if (dx8Var.getContext().get(gn7.b) != ex8Var) {
                            vce.b("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        dx8Var.a = uh4Var;
                        dx8Var.c = 1;
                        lc1 lc1Var = new lc1(1, dph.a(dx8Var));
                        lc1Var.s();
                        ex8Var.S(new b43(lc1Var, (byte) 1));
                        Object q = lc1Var.q();
                        qz2 qz2Var = qz2.a;
                        if (q == qz2Var) {
                            return qz2Var;
                        }
                    } else {
                        if (i != 1) {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        uh4Var = dx8Var.a;
                        gwh.b(obj);
                    }
                    uh4Var.invoke();
                    return j4f.a;
                }
            }
            if (i != 0) {
            }
            uh4Var.invoke();
            return j4f.a;
        } catch (Throwable th) {
            uh4Var.invoke();
            throw th;
        }
        dx8Var = new dx8(vy2Var);
        Object obj2 = dx8Var.b;
        i = dx8Var.c;
    }
}
