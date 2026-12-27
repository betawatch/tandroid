// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class q4h {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(s59 s59Var, nl4 nl4Var, q13 q13Var) {
        r59 r59Var;
        int i;
        try {
            if (q13Var instanceof r59) {
                r59Var = (r59) q13Var;
                int i2 = r59Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    r59Var.c = i2 - TLObject.FLAG_31;
                    Object obj = r59Var.b;
                    i = r59Var.c;
                    if (i != 0) {
                        q5h.b(obj);
                        if (r59Var.getContext().get(ju7.b) != s59Var) {
                            dld.b("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        r59Var.a = nl4Var;
                        r59Var.c = 1;
                        td1 td1Var = new td1(1, uxg.a(r59Var));
                        td1Var.s();
                        s59Var.S(new z63(td1Var, (byte) 1));
                        Object q = td1Var.q();
                        l23 l23Var = l23.a;
                        if (q == l23Var) {
                            return l23Var;
                        }
                    } else {
                        if (i != 1) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        nl4Var = r59Var.a;
                        q5h.b(obj);
                    }
                    nl4Var.invoke();
                    return rde.a;
                }
            }
            if (i != 0) {
            }
            nl4Var.invoke();
            return rde.a;
        } catch (Throwable th) {
            nl4Var.invoke();
            throw th;
        }
        r59Var = new r59(q13Var);
        Object obj2 = r59Var.b;
        i = r59Var.c;
    }
}
