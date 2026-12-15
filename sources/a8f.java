// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class a8f {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(ox8 ox8Var, bh4 bh4Var, rz2 rz2Var) {
        nx8 nx8Var;
        int i;
        try {
            if (rz2Var instanceof nx8) {
                nx8Var = (nx8) rz2Var;
                int i2 = nx8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    nx8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = nx8Var.b;
                    i = nx8Var.c;
                    if (i != 0) {
                        c9f.b(obj);
                        if (nx8Var.getContext().get(am5.c) != ox8Var) {
                            trb.b("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        nx8Var.a = bh4Var;
                        nx8Var.c = 1;
                        jc1 jc1Var = new jc1(1, f1f.a(nx8Var));
                        jc1Var.s();
                        ox8Var.S(new z43(jc1Var, (byte) 1));
                        Object q = jc1Var.q();
                        m03 m03Var = m03.a;
                        if (q == m03Var) {
                            return m03Var;
                        }
                    } else {
                        if (i != 1) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        bh4Var = nx8Var.a;
                        c9f.b(obj);
                    }
                    bh4Var.invoke();
                    return ojc.a;
                }
            }
            if (i != 0) {
            }
            bh4Var.invoke();
            return ojc.a;
        } catch (Throwable th) {
            bh4Var.invoke();
            throw th;
        }
        nx8Var = new nx8(rz2Var);
        Object obj2 = nx8Var.b;
        i = nx8Var.c;
    }
}
