// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class jte {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(exb exbVar, w93 w93Var, Throwable th, wy2 wy2Var) {
        hp4 hp4Var;
        int i;
        try {
            if (wy2Var instanceof hp4) {
                hp4Var = (hp4) wy2Var;
                int i2 = hp4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    hp4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = hp4Var.b;
                    i = hp4Var.c;
                    if (i != 0) {
                        j4f.b(obj);
                        hp4Var.a = th;
                        hp4Var.c = 1;
                        Object a = w93Var.a(exbVar, th, hp4Var);
                        Object obj2 = sz2.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            jnb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = hp4Var.a;
                        j4f.b(obj);
                    }
                    return ffc.a;
                }
            }
            if (i != 0) {
            }
            return ffc.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                gre.a(th2, th);
            }
            throw th2;
        }
        hp4Var = new hp4(wy2Var);
        Object obj3 = hp4Var.b;
        i = hp4Var.c;
    }
}
