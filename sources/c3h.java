// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class c3h {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(t49 t49Var, ml4 ml4Var, p13 p13Var) {
        s49 s49Var;
        int i;
        try {
            if (p13Var instanceof s49) {
                s49Var = (s49) p13Var;
                int i2 = s49Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    s49Var.c = i2 - TLObject.FLAG_31;
                    Object obj = s49Var.b;
                    i = s49Var.c;
                    if (i != 0) {
                        c4h.b(obj);
                        if (s49Var.getContext().get(vt7.b) != t49Var) {
                            ujd.b("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        s49Var.a = ml4Var;
                        s49Var.c = 1;
                        sd1 sd1Var = new sd1(1, hwg.a(s49Var));
                        sd1Var.s();
                        t49Var.S(new y63(sd1Var, (byte) 1));
                        Object q = sd1Var.q();
                        k23 k23Var = k23.a;
                        if (q == k23Var) {
                            return k23Var;
                        }
                    } else {
                        if (i != 1) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ml4Var = s49Var.a;
                        c4h.b(obj);
                    }
                    ml4Var.invoke();
                    return fce.a;
                }
            }
            if (i != 0) {
            }
            ml4Var.invoke();
            return fce.a;
        } catch (Throwable th) {
            ml4Var.invoke();
            throw th;
        }
        s49Var = new s49(p13Var);
        Object obj2 = s49Var.b;
        i = s49Var.c;
    }
}
