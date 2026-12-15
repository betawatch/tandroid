// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class oxe {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(i1c i1cVar, sa3 sa3Var, Throwable th, qz2 qz2Var) {
        kq4 kq4Var;
        int i;
        try {
            if (qz2Var instanceof kq4) {
                kq4Var = (kq4) qz2Var;
                int i2 = kq4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    kq4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = kq4Var.b;
                    i = kq4Var.c;
                    if (i != 0) {
                        q8f.b(obj);
                        kq4Var.a = th;
                        kq4Var.c = 1;
                        Object a = sa3Var.a(i1cVar, th, kq4Var);
                        Object obj2 = m03.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            irb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = kq4Var.a;
                        q8f.b(obj);
                    }
                    return fjc.a;
                }
            }
            if (i != 0) {
            }
            return fjc.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                kve.a(th2, th);
            }
            throw th2;
        }
        kq4Var = new kq4(qz2Var);
        Object obj3 = kq4Var.b;
        i = kq4Var.c;
    }
}
