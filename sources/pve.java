// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class pve {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(rzb rzbVar, ea3 ea3Var, Throwable th, dz2 dz2Var) {
        xp4 xp4Var;
        int i;
        try {
            if (dz2Var instanceof xp4) {
                xp4Var = (xp4) dz2Var;
                int i2 = xp4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    xp4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = xp4Var.b;
                    i = xp4Var.c;
                    if (i != 0) {
                        w6f.b(obj);
                        xp4Var.a = th;
                        xp4Var.c = 1;
                        Object a = ea3Var.a(rzbVar, th, xp4Var);
                        Object obj2 = zz2.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = xp4Var.a;
                        w6f.b(obj);
                    }
                    return mhc.a;
                }
            }
            if (i != 0) {
            }
            return mhc.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                mte.a(th2, th);
            }
            throw th2;
        }
        xp4Var = new xp4(dz2Var);
        Object obj3 = xp4Var.b;
        i = xp4Var.c;
    }
}
