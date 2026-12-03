// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class a3f {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(bu8 bu8Var, uf4 uf4Var, yy2 yy2Var) {
        au8 au8Var;
        int i;
        try {
            if (yy2Var instanceof au8) {
                au8Var = (au8) yy2Var;
                int i2 = au8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    au8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = au8Var.b;
                    i = au8Var.c;
                    if (i != 0) {
                        j4f.b(obj);
                        if (au8Var.getContext().get(lj5.c) != bu8Var) {
                            knb.g("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        au8Var.a = uf4Var;
                        au8Var.c = 1;
                        wb1 wb1Var = new wb1(1, qwe.a(au8Var));
                        wb1Var.s();
                        bu8Var.S(new e43(wb1Var, (byte) 1));
                        Object q = wb1Var.q();
                        tz2 tz2Var = tz2.a;
                        if (q == tz2Var) {
                            return tz2Var;
                        }
                    } else {
                        if (i != 1) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        uf4Var = au8Var.a;
                        j4f.b(obj);
                    }
                    uf4Var.invoke();
                    return gfc.a;
                }
            }
            if (i != 0) {
            }
            uf4Var.invoke();
            return gfc.a;
        } catch (Throwable th) {
            uf4Var.invoke();
            throw th;
        }
        au8Var = new au8(yy2Var);
        Object obj2 = au8Var.b;
        i = au8Var.c;
    }
}
