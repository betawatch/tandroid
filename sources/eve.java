// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class eve {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(czb czbVar, ba3 ba3Var, Throwable th, bz2 bz2Var) {
        tp4 tp4Var;
        int i;
        try {
            if (bz2Var instanceof tp4) {
                tp4Var = (tp4) bz2Var;
                int i2 = tp4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    tp4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = tp4Var.b;
                    i = tp4Var.c;
                    if (i != 0) {
                        i6f.b(obj);
                        tp4Var.a = th;
                        tp4Var.c = 1;
                        Object a = ba3Var.a(czbVar, th, tp4Var);
                        Object obj2 = xz2.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = tp4Var.a;
                        i6f.b(obj);
                    }
                    return chc.a;
                }
            }
            if (i != 0) {
            }
            return chc.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                bte.a(th2, th);
            }
            throw th2;
        }
        tp4Var = new tp4(bz2Var);
        Object obj3 = tp4Var.b;
        i = tp4Var.c;
    }
}
