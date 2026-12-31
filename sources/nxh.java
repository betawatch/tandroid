// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class nxh {
    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(dye dyeVar, j83 j83Var, Throwable th, hx2 hx2Var) {
        wo4 wo4Var;
        int i;
        try {
            if (hx2Var instanceof wo4) {
                wo4Var = (wo4) hx2Var;
                int i2 = wo4Var.c;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    wo4Var.c = i2 - TLObject.FLAG_31;
                    Object obj = wo4Var.b;
                    i = wo4Var.c;
                    if (i != 0) {
                        x7i.b(obj);
                        wo4Var.a = th;
                        wo4Var.c = 1;
                        Object a = j83Var.a(dyeVar, th, wo4Var);
                        Object obj2 = dy2.a;
                        if (a == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = wo4Var.a;
                        x7i.b(obj);
                    }
                    return fgf.a;
                }
            }
            if (i != 0) {
            }
            return fgf.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                gwh.a(th2, th);
            }
            throw th2;
        }
        wo4Var = new wo4(hx2Var);
        Object obj3 = wo4Var.b;
        i = wo4Var.c;
    }
}
