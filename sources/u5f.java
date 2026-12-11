// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class u5f {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(kw8 kw8Var, kg4 kg4Var, ez2 ez2Var) {
        jw8 jw8Var;
        int i;
        try {
            if (ez2Var instanceof jw8) {
                jw8Var = (jw8) ez2Var;
                int i2 = jw8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    jw8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = jw8Var.b;
                    i = jw8Var.c;
                    if (i != 0) {
                        w6f.b(obj);
                        if (jw8Var.getContext().get(cl5.c) != kw8Var) {
                            xpb.d("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        jw8Var.a = kg4Var;
                        jw8Var.c = 1;
                        gc1 gc1Var = new gc1(1, zye.a(jw8Var));
                        gc1Var.s();
                        kw8Var.S(new m43(gc1Var, (byte) 1));
                        Object q = gc1Var.q();
                        zz2 zz2Var = zz2.a;
                        if (q == zz2Var) {
                            return zz2Var;
                        }
                    } else {
                        if (i != 1) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kg4Var = jw8Var.a;
                        w6f.b(obj);
                    }
                    kg4Var.invoke();
                    return mhc.a;
                }
            }
            if (i != 0) {
            }
            kg4Var.invoke();
            return mhc.a;
        } catch (Throwable th) {
            kg4Var.invoke();
            throw th;
        }
        jw8Var = new jw8(ez2Var);
        Object obj2 = jw8Var.b;
        i = jw8Var.c;
    }
}
