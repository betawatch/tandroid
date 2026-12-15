// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class o7f {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(kx8 kx8Var, yg4 yg4Var, rz2 rz2Var) {
        jx8 jx8Var;
        int i;
        try {
            if (rz2Var instanceof jx8) {
                jx8Var = (jx8) rz2Var;
                int i2 = jx8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    jx8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = jx8Var.b;
                    i = jx8Var.c;
                    if (i != 0) {
                        q8f.b(obj);
                        if (jx8Var.getContext().get(xl5.c) != kx8Var) {
                            irb.b("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        jx8Var.a = yg4Var;
                        jx8Var.c = 1;
                        jc1 jc1Var = new jc1(1, t0f.a(jx8Var));
                        jc1Var.s();
                        kx8Var.S(new z43(jc1Var, (byte) 1));
                        Object q = jc1Var.q();
                        m03 m03Var = m03.a;
                        if (q == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (i != 1) {
                            irb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yg4Var = jx8Var.a;
                        q8f.b(obj);
                    }
                    yg4Var.invoke();
                    return fjc.a;
                }
            }
            if (i != 0) {
            }
            yg4Var.invoke();
            return fjc.a;
        } catch (Throwable th) {
            yg4Var.invoke();
            throw th;
        }
        jx8Var = new jx8(rz2Var);
        Object obj2 = jx8Var.b;
        i = jx8Var.c;
    }
}
