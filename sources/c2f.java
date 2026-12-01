// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class c2f {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(kt8 kt8Var, ye4 ye4Var, ey2 ey2Var) {
        jt8 jt8Var;
        int i;
        try {
            if (ey2Var instanceof jt8) {
                jt8Var = (jt8) ey2Var;
                int i2 = jt8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    jt8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = jt8Var.b;
                    i = jt8Var.c;
                    if (i != 0) {
                        l3f.b(obj);
                        if (jt8Var.getContext().get(qi5.c) != kt8Var) {
                            qmb.g("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        jt8Var.a = ye4Var;
                        jt8Var.c = 1;
                        jb1 jb1Var = new jb1(1, sve.a(jt8Var));
                        jb1Var.s();
                        kt8Var.S(new k33(jb1Var, (byte) 1));
                        Object q = jb1Var.q();
                        zy2 zy2Var = zy2.a;
                        if (q == zy2Var) {
                            return zy2Var;
                        }
                    } else {
                        if (i != 1) {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ye4Var = jt8Var.a;
                        l3f.b(obj);
                    }
                    ye4Var.invoke();
                    return jec.a;
                }
            }
            if (i != 0) {
            }
            ye4Var.invoke();
            return jec.a;
        } catch (Throwable th) {
            ye4Var.invoke();
            throw th;
        }
        jt8Var = new jt8(ey2Var);
        Object obj2 = jt8Var.b;
        i = jt8Var.c;
    }
}
