// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class b1f {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(d4c d4cVar, na3 na3Var, Throwable th, nz2 nz2Var) {
        mq4 mq4Var;
        int i;
        try {
            if (nz2Var instanceof mq4) {
                mq4Var = (mq4) nz2Var;
                int i2 = mq4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    mq4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = mq4Var.b;
                    i = mq4Var.c;
                    if (i != 0) {
                        jcf.b(obj);
                        mq4Var.a = th;
                        mq4Var.c = 1;
                        Object a = na3Var.a(d4cVar, th, mq4Var);
                        Object obj2 = j03.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = mq4Var.a;
                        jcf.b(obj);
                    }
                    return emc.a;
                }
            }
            if (i != 0) {
            }
            return emc.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                aze.a(th2, th);
            }
            throw th2;
        }
        mq4Var = new mq4(nz2Var);
        Object obj3 = mq4Var.b;
        i = mq4Var.c;
    }
}
