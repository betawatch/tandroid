// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class dzh {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(vy8 vy8Var, vh4 vh4Var, xy2 xy2Var) {
        uy8 uy8Var;
        int i;
        try {
            if (xy2Var instanceof uy8) {
                uy8Var = (uy8) xy2Var;
                int i2 = uy8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    uy8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = uy8Var.b;
                    i = uy8Var.c;
                    if (i != 0) {
                        wzh.b(obj);
                        if (uy8Var.getContext().get(lo7.b) != vy8Var) {
                            rfe.b("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        uy8Var.a = vh4Var;
                        uy8Var.c = 1;
                        mc1 mc1Var = new mc1(1, ish.a(uy8Var));
                        mc1Var.s();
                        vy8Var.S(new c43(mc1Var, (byte) 1));
                        Object q = mc1Var.q();
                        sz2 sz2Var = sz2.a;
                        if (q == sz2Var) {
                            return sz2Var;
                        }
                    } else {
                        if (i != 1) {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        vh4Var = uy8Var.a;
                        wzh.b(obj);
                    }
                    vh4Var.invoke();
                    return a8f.a;
                }
            }
            if (i != 0) {
            }
            vh4Var.invoke();
            return a8f.a;
        } catch (Throwable th) {
            vh4Var.invoke();
            throw th;
        }
        uy8Var = new uy8(xy2Var);
        Object obj2 = uy8Var.b;
        i = uy8Var.c;
    }
}
