// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class rug {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(evd evdVar, uc3 uc3Var, Throwable th, p13 p13Var) {
        fv4 fv4Var;
        int i;
        try {
            if (p13Var instanceof fv4) {
                fv4Var = (fv4) p13Var;
                int i2 = fv4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    fv4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = fv4Var.b;
                    i = fv4Var.c;
                    if (i != 0) {
                        q5h.b(obj);
                        fv4Var.a = th;
                        fv4Var.c = 1;
                        Object a = uc3Var.a(evdVar, th, fv4Var);
                        Object obj2 = l23.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = fv4Var.a;
                        q5h.b(obj);
                    }
                    return rde.a;
                }
            }
            if (i != 0) {
            }
            return rde.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                qsg.a(th2, th);
            }
            throw th2;
        }
        fv4Var = new fv4(p13Var);
        Object obj3 = fv4Var.b;
        i = fv4Var.c;
    }
}
