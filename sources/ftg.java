// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ftg {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(utd utdVar, tc3 tc3Var, Throwable th, o13 o13Var) {
        ev4 ev4Var;
        int i;
        try {
            if (o13Var instanceof ev4) {
                ev4Var = (ev4) o13Var;
                int i2 = ev4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    ev4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = ev4Var.b;
                    i = ev4Var.c;
                    if (i != 0) {
                        c4h.b(obj);
                        ev4Var.a = th;
                        ev4Var.c = 1;
                        Object a = tc3Var.a(utdVar, th, ev4Var);
                        Object obj2 = k23.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = ev4Var.a;
                        c4h.b(obj);
                    }
                    return fce.a;
                }
            }
            if (i != 0) {
            }
            return fce.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                hrg.a(th2, th);
            }
            throw th2;
        }
        ev4Var = new ev4(o13Var);
        Object obj3 = ev4Var.b;
        i = ev4Var.c;
    }
}
