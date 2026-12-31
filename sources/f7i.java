// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class f7i {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(vt8 vt8Var, rf4 rf4Var, ix2 ix2Var) {
        ut8 ut8Var;
        int i;
        try {
            if (ix2Var instanceof ut8) {
                ut8Var = (ut8) ix2Var;
                int i2 = ut8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    ut8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = ut8Var.b;
                    i = ut8Var.c;
                    if (i != 0) {
                        x7i.b(obj);
                        if (ut8Var.getContext().get(fk7.c) != vt8Var) {
                            une.b("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        ut8Var.a = rf4Var;
                        ut8Var.c = 1;
                        xb1 xb1Var = new xb1(1, c1i.a(ut8Var));
                        xb1Var.s();
                        vt8Var.S(new o23(xb1Var, (byte) 1));
                        Object q = xb1Var.q();
                        dy2 dy2Var = dy2.a;
                        if (q == dy2Var) {
                            return dy2Var;
                        }
                    } else {
                        if (i != 1) {
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        rf4Var = ut8Var.a;
                        x7i.b(obj);
                    }
                    rf4Var.invoke();
                    return fgf.a;
                }
            }
            if (i != 0) {
            }
            rf4Var.invoke();
            return fgf.a;
        } catch (Throwable th) {
            rf4Var.invoke();
            throw th;
        }
        ut8Var = new ut8(ix2Var);
        Object obj2 = ut8Var.b;
        i = ut8Var.c;
    }
}
