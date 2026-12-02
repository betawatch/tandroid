// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class d2f {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(lt8 lt8Var, xe4 xe4Var, ey2 ey2Var) {
        kt8 kt8Var;
        int i;
        try {
            if (ey2Var instanceof kt8) {
                kt8Var = (kt8) ey2Var;
                int i2 = kt8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    kt8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = kt8Var.b;
                    i = kt8Var.c;
                    if (i != 0) {
                        m3f.b(obj);
                        if (kt8Var.getContext().get(pi5.c) != lt8Var) {
                            rmb.g("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        kt8Var.a = xe4Var;
                        kt8Var.c = 1;
                        jb1 jb1Var = new jb1(1, tve.a(kt8Var));
                        jb1Var.s();
                        lt8Var.S(new k33(jb1Var, (byte) 1));
                        Object q = jb1Var.q();
                        zy2 zy2Var = zy2.a;
                        if (q == zy2Var) {
                            return zy2Var;
                        }
                    } else {
                        if (i != 1) {
                            rmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        xe4Var = kt8Var.a;
                        m3f.b(obj);
                    }
                    xe4Var.invoke();
                    return lec.a;
                }
            }
            if (i != 0) {
            }
            xe4Var.invoke();
            return lec.a;
        } catch (Throwable th) {
            xe4Var.invoke();
            throw th;
        }
        kt8Var = new kt8(ey2Var);
        Object obj2 = kt8Var.b;
        i = kt8Var.c;
    }
}
