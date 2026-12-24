// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class kbf {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(acc accVar, cd3 cd3Var, Throwable th, x13 x13Var) {
        lv4 lv4Var;
        int i;
        try {
            if (x13Var instanceof lv4) {
                lv4Var = (lv4) x13Var;
                int i2 = lv4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    lv4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = lv4Var.b;
                    i = lv4Var.c;
                    if (i != 0) {
                        jmf.b(obj);
                        lv4Var.a = th;
                        lv4Var.c = 1;
                        Object a = cd3Var.a(accVar, th, lv4Var);
                        Object obj2 = t23.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = lv4Var.a;
                        jmf.b(obj);
                    }
                    return nuc.a;
                }
            }
            if (i != 0) {
            }
            return nuc.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                i9f.a(th2, th);
            }
            throw th2;
        }
        lv4Var = new lv4(x13Var);
        Object obj3 = lv4Var.b;
        i = lv4Var.c;
    }
}
