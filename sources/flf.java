// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class flf {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(x59 x59Var, ul4 ul4Var, y13 y13Var) {
        w59 w59Var;
        int i;
        try {
            if (y13Var instanceof w59) {
                w59Var = (w59) y13Var;
                int i2 = w59Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    w59Var.c = i2 - TLObject.FLAG_31;
                    Object obj = w59Var.b;
                    i = w59Var.c;
                    if (i != 0) {
                        jmf.b(obj);
                        if (w59Var.getContext().get(nu7.b) != x59Var) {
                            w5c.h("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        w59Var.a = ul4Var;
                        w59Var.c = 1;
                        zd1 zd1Var = new zd1(1, jef.a(w59Var));
                        zd1Var.s();
                        x59Var.S(new h73(zd1Var, (byte) 1));
                        Object q = zd1Var.q();
                        t23 t23Var = t23.a;
                        if (q == t23Var) {
                            return t23Var;
                        }
                    } else {
                        if (i != 1) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ul4Var = w59Var.a;
                        jmf.b(obj);
                    }
                    ul4Var.invoke();
                    return nuc.a;
                }
            }
            if (i != 0) {
            }
            ul4Var.invoke();
            return nuc.a;
        } catch (Throwable th) {
            ul4Var.invoke();
            throw th;
        }
        w59Var = new w59(y13Var);
        Object obj2 = w59Var.b;
        i = w59Var.c;
    }
}
