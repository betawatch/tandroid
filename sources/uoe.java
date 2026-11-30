// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class uoe {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(ytb ytbVar, g83 g83Var, Throwable th, ix2 ix2Var) {
        mn4 mn4Var;
        int i;
        try {
            if (ix2Var instanceof mn4) {
                mn4Var = (mn4) ix2Var;
                int i2 = mn4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    mn4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = mn4Var.b;
                    i = mn4Var.c;
                    if (i != 0) {
                        k0f.b(obj);
                        mn4Var.a = th;
                        mn4Var.c = 1;
                        Object a = g83Var.a(ytbVar, th, mn4Var);
                        Object obj2 = ey2.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = mn4Var.a;
                        k0f.b(obj);
                    }
                    return xbc.a;
                }
            }
            if (i != 0) {
            }
            return xbc.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                hne.a(th2, th);
            }
            throw th2;
        }
        mn4Var = new mn4(ix2Var);
        Object obj3 = mn4Var.b;
        i = mn4Var.c;
    }
}
