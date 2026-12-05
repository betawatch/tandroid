// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class t4f {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(jv8 jv8Var, dg4 dg4Var, xy2 xy2Var) {
        iv8 iv8Var;
        int i;
        try {
            if (xy2Var instanceof iv8) {
                iv8Var = (iv8) xy2Var;
                int i2 = iv8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    iv8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = iv8Var.b;
                    i = iv8Var.c;
                    if (i != 0) {
                        e6f.b(obj);
                        if (iv8Var.getContext().get(tj5.c) != jv8Var) {
                            xob.c("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        iv8Var.a = dg4Var;
                        iv8Var.c = 1;
                        wb1 wb1Var = new wb1(1, hye.a(iv8Var));
                        wb1Var.s();
                        jv8Var.S(new d43(wb1Var, (byte) 1));
                        Object q = wb1Var.q();
                        sz2 sz2Var = sz2.a;
                        if (q == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (i != 1) {
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        dg4Var = iv8Var.a;
                        e6f.b(obj);
                    }
                    dg4Var.invoke();
                    return vgc.a;
                }
            }
            if (i != 0) {
            }
            dg4Var.invoke();
            return vgc.a;
        } catch (Throwable th) {
            dg4Var.invoke();
            throw th;
        }
        iv8Var = new iv8(xy2Var);
        Object obj2 = iv8Var.b;
        i = iv8Var.c;
    }
}
