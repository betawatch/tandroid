// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class pze {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(gr8 gr8Var, de4 de4Var, gy2 gy2Var) {
        fr8 fr8Var;
        int i;
        try {
            if (gy2Var instanceof fr8) {
                fr8Var = (fr8) gy2Var;
                int i2 = fr8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    fr8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = fr8Var.b;
                    i = fr8Var.c;
                    if (i != 0) {
                        w0f.b(obj);
                        if (fr8Var.getContext().get(jh5.c) != gr8Var) {
                            okb.g("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        fr8Var.a = de4Var;
                        fr8Var.c = 1;
                        xb1 xb1Var = new xb1(1, hte.a(fr8Var));
                        xb1Var.s();
                        gr8Var.S(new m33(xb1Var, (byte) 1));
                        Object q = xb1Var.q();
                        bz2 bz2Var = bz2.a;
                        if (q == bz2Var) {
                            return bz2Var;
                        }
                    } else {
                        if (i != 1) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        de4Var = fr8Var.a;
                        w0f.b(obj);
                    }
                    de4Var.invoke();
                    return icc.a;
                }
            }
            if (i != 0) {
            }
            de4Var.invoke();
            return icc.a;
        } catch (Throwable th) {
            de4Var.invoke();
            throw th;
        }
        fr8Var = new fr8(gy2Var);
        Object obj2 = fr8Var.b;
        i = fr8Var.c;
    }
}
