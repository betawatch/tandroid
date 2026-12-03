// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class b3f {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(bu8 bu8Var, tf4 tf4Var, xy2 xy2Var) {
        au8 au8Var;
        int i;
        try {
            if (xy2Var instanceof au8) {
                au8Var = (au8) xy2Var;
                int i2 = au8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    au8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = au8Var.b;
                    i = au8Var.c;
                    if (i != 0) {
                        k4f.b(obj);
                        if (au8Var.getContext().get(kj5.c) != bu8Var) {
                            knb.g("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        au8Var.a = tf4Var;
                        au8Var.c = 1;
                        vb1 vb1Var = new vb1(1, rwe.a(au8Var));
                        vb1Var.s();
                        bu8Var.S(new d43(vb1Var, (byte) 1));
                        Object q = vb1Var.q();
                        sz2 sz2Var = sz2.a;
                        if (q == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (i != 1) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        tf4Var = au8Var.a;
                        k4f.b(obj);
                    }
                    tf4Var.invoke();
                    return gfc.a;
                }
            }
            if (i != 0) {
            }
            tf4Var.invoke();
            return gfc.a;
        } catch (Throwable th) {
            tf4Var.invoke();
            throw th;
        }
        au8Var = new au8(xy2Var);
        Object obj2 = au8Var.b;
        i = au8Var.c;
    }
}
