// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class kte {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(fxb fxbVar, w93 w93Var, Throwable th, wy2 wy2Var) {
        ip4 ip4Var;
        int i;
        try {
            if (wy2Var instanceof ip4) {
                ip4Var = (ip4) wy2Var;
                int i2 = ip4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    ip4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = ip4Var.b;
                    i = ip4Var.c;
                    if (i != 0) {
                        k4f.b(obj);
                        ip4Var.a = th;
                        ip4Var.c = 1;
                        Object a = w93Var.a(fxbVar, th, ip4Var);
                        Object obj2 = sz2.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = ip4Var.a;
                        k4f.b(obj);
                    }
                    return gfc.a;
                }
            }
            if (i != 0) {
            }
            return gfc.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                hre.a(th2, th);
            }
            throw th2;
        }
        ip4Var = new ip4(wy2Var);
        Object obj3 = ip4Var.b;
        i = ip4Var.c;
    }
}
