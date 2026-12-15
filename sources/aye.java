// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class aye {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(r1c r1cVar, sa3 sa3Var, Throwable th, qz2 qz2Var) {
        nq4 nq4Var;
        int i;
        try {
            if (qz2Var instanceof nq4) {
                nq4Var = (nq4) qz2Var;
                int i2 = nq4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    nq4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = nq4Var.b;
                    i = nq4Var.c;
                    if (i != 0) {
                        c9f.b(obj);
                        nq4Var.a = th;
                        nq4Var.c = 1;
                        Object a = sa3Var.a(r1cVar, th, nq4Var);
                        Object obj2 = m03.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = nq4Var.a;
                        c9f.b(obj);
                    }
                    return ojc.a;
                }
            }
            if (i != 0) {
            }
            return ojc.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                wve.a(th2, th);
            }
            throw th2;
        }
        nq4Var = new nq4(qz2Var);
        Object obj3 = nq4Var.b;
        i = nq4Var.c;
    }
}
