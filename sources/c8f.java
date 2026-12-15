// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class c8f {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(qx8 qx8Var, bh4 bh4Var, rz2 rz2Var) {
        px8 px8Var;
        int i;
        try {
            if (rz2Var instanceof px8) {
                px8Var = (px8) rz2Var;
                int i2 = px8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    px8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = px8Var.b;
                    i = px8Var.c;
                    if (i != 0) {
                        e9f.b(obj);
                        if (px8Var.getContext().get(cm5.c) != qx8Var) {
                            vrb.b("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        px8Var.a = bh4Var;
                        px8Var.c = 1;
                        jc1 jc1Var = new jc1(1, h1f.a(px8Var));
                        jc1Var.s();
                        qx8Var.S(new z43(jc1Var, (byte) 1));
                        Object q = jc1Var.q();
                        m03 m03Var = m03.a;
                        if (q == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (i != 1) {
                            vrb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        bh4Var = px8Var.a;
                        e9f.b(obj);
                    }
                    bh4Var.invoke();
                    return qjc.a;
                }
            }
            if (i != 0) {
            }
            bh4Var.invoke();
            return qjc.a;
        } catch (Throwable th) {
            bh4Var.invoke();
            throw th;
        }
        px8Var = new px8(rz2Var);
        Object obj2 = px8Var.b;
        i = px8Var.c;
    }
}
