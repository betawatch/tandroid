// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class kpe {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(kub kubVar, f93 f93Var, Throwable th, fy2 fy2Var) {
        sn4 sn4Var;
        int i;
        try {
            if (fy2Var instanceof sn4) {
                sn4Var = (sn4) fy2Var;
                int i2 = sn4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    sn4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = sn4Var.b;
                    i = sn4Var.c;
                    if (i != 0) {
                        w0f.b(obj);
                        sn4Var.a = th;
                        sn4Var.c = 1;
                        Object a = f93Var.a(kubVar, th, sn4Var);
                        Object obj2 = bz2.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = sn4Var.a;
                        w0f.b(obj);
                    }
                    return icc.a;
                }
            }
            if (i != 0) {
            }
            return icc.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                une.a(th2, th);
            }
            throw th2;
        }
        sn4Var = new sn4(fy2Var);
        Object obj3 = sn4Var.b;
        i = sn4Var.c;
    }
}
