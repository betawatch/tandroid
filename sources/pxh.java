// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class pxh {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(hye hyeVar, f73 f73Var, Throwable th, iw2 iw2Var) {
        cn4 cn4Var;
        int i;
        try {
            if (iw2Var instanceof cn4) {
                cn4Var = (cn4) iw2Var;
                int i2 = cn4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    cn4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = cn4Var.b;
                    i = cn4Var.c;
                    if (i != 0) {
                        d8i.b(obj);
                        cn4Var.a = th;
                        cn4Var.c = 1;
                        Object a = f73Var.a(hyeVar, th, cn4Var);
                        Object obj2 = dx2.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = cn4Var.a;
                        d8i.b(obj);
                    }
                    return egf.a;
                }
            }
            if (i != 0) {
            }
            return egf.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                ewh.a(th2, th);
            }
            throw th2;
        }
        cn4Var = new cn4(iw2Var);
        Object obj3 = cn4Var.b;
        i = cn4Var.c;
    }
}
