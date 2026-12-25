// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class bkf {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(y49 y49Var, sl4 sl4Var, w13 w13Var) {
        x49 x49Var;
        int i;
        try {
            if (w13Var instanceof x49) {
                x49Var = (x49) w13Var;
                int i2 = x49Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    x49Var.c = i2 - TLObject.FLAG_31;
                    Object obj = x49Var.b;
                    i = x49Var.c;
                    if (i != 0) {
                        blf.b(obj);
                        if (x49Var.getContext().get(zt7.b) != y49Var) {
                            qac.g("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        x49Var.a = sl4Var;
                        x49Var.c = 1;
                        xd1 xd1Var = new xd1(1, fdf.a(x49Var));
                        xd1Var.s();
                        y49Var.S(new f73(xd1Var, (byte) 1));
                        Object q = xd1Var.q();
                        r23 r23Var = r23.a;
                        if (q == r23Var) {
                            return r23Var;
                        }
                    } else {
                        if (i != 1) {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        sl4Var = x49Var.a;
                        blf.b(obj);
                    }
                    sl4Var.invoke();
                    return etc.a;
                }
            }
            if (i != 0) {
            }
            sl4Var.invoke();
            return etc.a;
        } catch (Throwable th) {
            sl4Var.invoke();
            throw th;
        }
        x49Var = new x49(w13Var);
        Object obj2 = x49Var.b;
        i = x49Var.c;
    }
}
