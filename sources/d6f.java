// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class d6f {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(tw8 tw8Var, lg4 lg4Var, hz2 hz2Var) {
        sw8 sw8Var;
        int i;
        try {
            if (hz2Var instanceof sw8) {
                sw8Var = (sw8) hz2Var;
                int i2 = sw8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    sw8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = sw8Var.b;
                    i = sw8Var.c;
                    if (i != 0) {
                        f7f.b(obj);
                        if (sw8Var.getContext().get(dl5.c) != tw8Var) {
                            bqb.d("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        sw8Var.a = lg4Var;
                        sw8Var.c = 1;
                        gc1 gc1Var = new gc1(1, ize.a(sw8Var));
                        gc1Var.s();
                        tw8Var.S(new o43(gc1Var, (byte) 1));
                        Object q = gc1Var.q();
                        c03 c03Var = c03.a;
                        if (q == c03Var) {
                            return c03Var;
                        }
                    } else {
                        if (i != 1) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        lg4Var = sw8Var.a;
                        f7f.b(obj);
                    }
                    lg4Var.invoke();
                    return whc.a;
                }
            }
            if (i != 0) {
            }
            lg4Var.invoke();
            return whc.a;
        } catch (Throwable th) {
            lg4Var.invoke();
            throw th;
        }
        sw8Var = new sw8(hz2Var);
        Object obj2 = sw8Var.b;
        i = sw8Var.c;
    }
}
