// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class llh {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(jme jmeVar, x93 x93Var, Throwable th, uy2 uy2Var) {
        hr4 hr4Var;
        int i;
        try {
            if (uy2Var instanceof hr4) {
                hr4Var = (hr4) uy2Var;
                int i2 = hr4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    hr4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = hr4Var.b;
                    i = hr4Var.c;
                    if (i != 0) {
                        gwh.b(obj);
                        hr4Var.a = th;
                        hr4Var.c = 1;
                        Object a = x93Var.a(jmeVar, th, hr4Var);
                        Object obj2 = qz2.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = hr4Var.a;
                        gwh.b(obj);
                    }
                    return j4f.a;
                }
            }
            if (i != 0) {
            }
            return j4f.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                dkh.a(th2, th);
            }
            throw th2;
        }
        hr4Var = new hr4(uy2Var);
        Object obj3 = hr4Var.b;
        i = hr4Var.c;
    }
}
