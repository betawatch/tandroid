// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class lse {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(mwb mwbVar, d93 d93Var, Throwable th, dy2 dy2Var) {
        oo4 oo4Var;
        int i;
        try {
            if (dy2Var instanceof oo4) {
                oo4Var = (oo4) dy2Var;
                int i2 = oo4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    oo4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = oo4Var.b;
                    i = oo4Var.c;
                    if (i != 0) {
                        m3f.b(obj);
                        oo4Var.a = th;
                        oo4Var.c = 1;
                        Object a = d93Var.a(mwbVar, th, oo4Var);
                        Object obj2 = zy2.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            rmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = oo4Var.a;
                        m3f.b(obj);
                    }
                    return lec.a;
                }
            }
            if (i != 0) {
            }
            return lec.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                iqe.a(th2, th);
            }
            throw th2;
        }
        oo4Var = new oo4(dy2Var);
        Object obj3 = oo4Var.b;
        i = oo4Var.c;
    }
}
