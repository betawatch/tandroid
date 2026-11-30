// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class fre {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(fvb fvbVar, j83 j83Var, Throwable th, kx2 kx2Var) {
        rn4 rn4Var;
        int i;
        try {
            if (kx2Var instanceof rn4) {
                rn4Var = (rn4) kx2Var;
                int i2 = rn4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    rn4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = rn4Var.b;
                    i = rn4Var.c;
                    if (i != 0) {
                        e2f.b(obj);
                        rn4Var.a = th;
                        rn4Var.c = 1;
                        Object a = j83Var.a(fvbVar, th, rn4Var);
                        Object obj2 = gy2.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = rn4Var.a;
                        e2f.b(obj);
                    }
                    return edc.a;
                }
            }
            if (i != 0) {
            }
            return edc.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                epe.a(th2, th);
            }
            throw th2;
        }
        rn4Var = new rn4(kx2Var);
        Object obj3 = rn4Var.b;
        i = rn4Var.c;
    }
}
