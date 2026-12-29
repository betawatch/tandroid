// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class cph {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(hpe hpeVar, y93 y93Var, Throwable th, wy2 wy2Var) {
        ir4 ir4Var;
        int i;
        try {
            if (wy2Var instanceof ir4) {
                ir4Var = (ir4) wy2Var;
                int i2 = ir4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    ir4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = ir4Var.b;
                    i = ir4Var.c;
                    if (i != 0) {
                        wzh.b(obj);
                        ir4Var.a = th;
                        ir4Var.c = 1;
                        Object a = y93Var.a(hpeVar, th, ir4Var);
                        Object obj2 = sz2.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = ir4Var.a;
                        wzh.b(obj);
                    }
                    return a8f.a;
                }
            }
            if (i != 0) {
            }
            return a8f.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                unh.a(th2, th);
            }
            throw th2;
        }
        ir4Var = new ir4(wy2Var);
        Object obj3 = ir4Var.b;
        i = ir4Var.c;
    }
}
