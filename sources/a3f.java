// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class a3f {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(au8 au8Var, sf4 sf4Var, xy2 xy2Var) {
        zt8 zt8Var;
        int i;
        try {
            if (xy2Var instanceof zt8) {
                zt8Var = (zt8) xy2Var;
                int i2 = zt8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zt8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = zt8Var.b;
                    i = zt8Var.c;
                    if (i != 0) {
                        j4f.b(obj);
                        if (zt8Var.getContext().get(jj5.c) != au8Var) {
                            jnb.g("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        zt8Var.a = sf4Var;
                        zt8Var.c = 1;
                        vb1 vb1Var = new vb1(1, qwe.a(zt8Var));
                        vb1Var.s();
                        au8Var.S(new d43(vb1Var, (byte) 1));
                        Object q = vb1Var.q();
                        sz2 sz2Var = sz2.a;
                        if (q == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (i != 1) {
                            jnb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        sf4Var = zt8Var.a;
                        j4f.b(obj);
                    }
                    sf4Var.invoke();
                    return ffc.a;
                }
            }
            if (i != 0) {
            }
            sf4Var.invoke();
            return ffc.a;
        } catch (Throwable th) {
            sf4Var.invoke();
            throw th;
        }
        zt8Var = new zt8(xy2Var);
        Object obj2 = zt8Var.b;
        i = zt8Var.c;
    }
}
