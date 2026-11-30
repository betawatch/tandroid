// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class dze {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(yq8 yq8Var, wd4 wd4Var, jx2 jx2Var) {
        xq8 xq8Var;
        int i;
        try {
            if (jx2Var instanceof xq8) {
                xq8Var = (xq8) jx2Var;
                int i2 = xq8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    xq8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = xq8Var.b;
                    i = xq8Var.c;
                    if (i != 0) {
                        k0f.b(obj);
                        if (xq8Var.getContext().get(og5.c) != yq8Var) {
                            wtb.i("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        xq8Var.a = wd4Var;
                        xq8Var.c = 1;
                        xa1 xa1Var = new xa1(1, use.a(xq8Var));
                        xa1Var.s();
                        yq8Var.S(new p23(xa1Var, (byte) 1));
                        Object q = xa1Var.q();
                        ey2 ey2Var = ey2.a;
                        if (q == ey2Var) {
                            return ey2Var;
                        }
                    } else {
                        if (i != 1) {
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wd4Var = xq8Var.a;
                        k0f.b(obj);
                    }
                    wd4Var.invoke();
                    return xbc.a;
                }
            }
            if (i != 0) {
            }
            wd4Var.invoke();
            return xbc.a;
        } catch (Throwable th) {
            wd4Var.invoke();
            throw th;
        }
        xq8Var = new xq8(jx2Var);
        Object obj2 = xq8Var.b;
        i = xq8Var.c;
    }
}
