// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class kse {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(kwb kwbVar, d93 d93Var, Throwable th, dy2 dy2Var) {
        po4 po4Var;
        int i;
        try {
            if (dy2Var instanceof po4) {
                po4Var = (po4) dy2Var;
                int i2 = po4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    po4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = po4Var.b;
                    i = po4Var.c;
                    if (i != 0) {
                        l3f.b(obj);
                        po4Var.a = th;
                        po4Var.c = 1;
                        Object a = d93Var.a(kwbVar, th, po4Var);
                        Object obj2 = zy2.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = po4Var.a;
                        l3f.b(obj);
                    }
                    return jec.a;
                }
            }
            if (i != 0) {
            }
            return jec.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                hqe.a(th2, th);
            }
            throw th2;
        }
        po4Var = new po4(dy2Var);
        Object obj3 = po4Var.b;
        i = po4Var.c;
    }
}
