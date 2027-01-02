// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class j7i {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(sq8 sq8Var, yd4 yd4Var, jw2 jw2Var) {
        rq8 rq8Var;
        int i;
        try {
            if (jw2Var instanceof rq8) {
                rq8Var = (rq8) jw2Var;
                int i2 = rq8Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    rq8Var.c = i2 - TLObject.FLAG_31;
                    Object obj = rq8Var.b;
                    i = rq8Var.c;
                    if (i != 0) {
                        d8i.b(obj);
                        if (rq8Var.getContext().get(qh7.c) != sq8Var) {
                            fce.b("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        rq8Var.a = yd4Var;
                        rq8Var.c = 1;
                        rb1 rb1Var = new rb1(1, f1i.a(rq8Var));
                        rb1Var.s();
                        sq8Var.S(new k13(rb1Var, (byte) 1));
                        Object q = rb1Var.q();
                        dx2 dx2Var = dx2.a;
                        if (q == dx2Var) {
                            return dx2Var;
                        }
                    } else {
                        if (i != 1) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yd4Var = rq8Var.a;
                        d8i.b(obj);
                    }
                    yd4Var.invoke();
                    return egf.a;
                }
            }
            if (i != 0) {
            }
            yd4Var.invoke();
            return egf.a;
        } catch (Throwable th) {
            yd4Var.invoke();
            throw th;
        }
        rq8Var = new rq8(jw2Var);
        Object obj2 = rq8Var.b;
        i = rq8Var.c;
    }
}
