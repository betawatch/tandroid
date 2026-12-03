// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class jte {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(exb exbVar, x93 x93Var, Throwable th, xy2 xy2Var) {
        jp4 jp4Var;
        int i;
        try {
            if (xy2Var instanceof jp4) {
                jp4Var = (jp4) xy2Var;
                int i2 = jp4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    jp4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = jp4Var.b;
                    i = jp4Var.c;
                    if (i != 0) {
                        j4f.b(obj);
                        jp4Var.a = th;
                        jp4Var.c = 1;
                        Object a = x93Var.a(exbVar, th, jp4Var);
                        Object obj2 = tz2.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = jp4Var.a;
                        j4f.b(obj);
                    }
                    return gfc.a;
                }
            }
            if (i != 0) {
            }
            return gfc.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                gre.a(th2, th);
            }
            throw th2;
        }
        jp4Var = new jp4(xy2Var);
        Object obj3 = jp4Var.b;
        i = jp4Var.c;
    }
}
