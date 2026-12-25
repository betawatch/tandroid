// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class caf {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(sac sacVar, ad3 ad3Var, Throwable th, v13 v13Var) {
        jv4 jv4Var;
        int i;
        try {
            if (v13Var instanceof jv4) {
                jv4Var = (jv4) v13Var;
                int i2 = jv4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    jv4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = jv4Var.b;
                    i = jv4Var.c;
                    if (i != 0) {
                        blf.b(obj);
                        jv4Var.a = th;
                        jv4Var.c = 1;
                        Object a = ad3Var.a(sacVar, th, jv4Var);
                        Object obj2 = r23.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = jv4Var.a;
                        blf.b(obj);
                    }
                    return etc.a;
                }
            }
            if (i != 0) {
            }
            return etc.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                b8f.a(th2, th);
            }
            throw th2;
        }
        jv4Var = new jv4(v13Var);
        Object obj3 = jv4Var.b;
        i = jv4Var.c;
    }
}
