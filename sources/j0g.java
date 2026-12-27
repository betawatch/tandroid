// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class j0g {
    public static final Object a(xj3[] xj3VarArr, b0c b0cVar) {
        if (xj3VarArr.length == 0) {
            return s94.a;
        }
        qf0 qf0Var = new qf0(xj3VarArr);
        td1 td1Var = new td1(1, uxg.a(b0cVar));
        td1Var.s();
        int length = xj3VarArr.length;
        of0[] of0VarArr = new of0[length];
        for (int i = 0; i < length; i++) {
            xj3 xj3Var = xj3VarArr[i];
            xj3Var.start();
            of0 of0Var = new of0(qf0Var, td1Var);
            of0Var.f = xyg.c(xj3Var, true, of0Var);
            of0VarArr[i] = of0Var;
        }
        pf0 pf0Var = new pf0(of0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            of0 of0Var2 = of0VarArr[i2];
            of0Var2.getClass();
            cz.a.putObjectVolatile(of0Var2, of0.n, pf0Var);
        }
        if (td1Var.r() instanceof l28) {
            td1Var.v(pf0Var);
        } else {
            pf0Var.b();
        }
        return td1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, q13 q13Var) {
        sf0 sf0Var;
        int i;
        Iterator it;
        if (q13Var instanceof sf0) {
            sf0Var = (sf0) q13Var;
            int i2 = sf0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                sf0Var.c = i2 - TLObject.FLAG_31;
                Object obj = sf0Var.b;
                i = sf0Var.c;
                if (i != 0) {
                    q5h.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = sf0Var.a;
                    q5h.b(obj);
                }
                while (it.hasNext()) {
                    z76 z76Var = (z76) it.next();
                    sf0Var.a = it;
                    sf0Var.c = 1;
                    Object join = z76Var.join(sf0Var);
                    l23 l23Var = l23.a;
                    if (join == l23Var) {
                        return l23Var;
                    }
                }
                return rde.a;
            }
        }
        sf0Var = new sf0(q13Var);
        Object obj2 = sf0Var.b;
        i = sf0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return rde.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(z76[] z76VarArr, q13 q13Var) {
        rf0 rf0Var;
        int i;
        int i2;
        z76[] z76VarArr2;
        int length;
        if (q13Var instanceof rf0) {
            rf0Var = (rf0) q13Var;
            int i3 = rf0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                rf0Var.e = i3 - TLObject.FLAG_31;
                Object obj = rf0Var.d;
                i = rf0Var.e;
                if (i != 0) {
                    q5h.b(obj);
                    i2 = 0;
                    z76VarArr2 = z76VarArr;
                    length = z76VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = rf0Var.c;
                    i2 = rf0Var.b;
                    z76[] z76VarArr3 = (z76[]) rf0Var.a;
                    q5h.b(obj);
                    z76VarArr2 = z76VarArr3;
                    i2++;
                    if (i2 < length) {
                        z76 z76Var = z76VarArr2[i2];
                        rf0Var.a = z76VarArr2;
                        rf0Var.b = i2;
                        rf0Var.c = length;
                        rf0Var.e = 1;
                        Object join = z76Var.join(rf0Var);
                        l23 l23Var = l23.a;
                        if (join == l23Var) {
                            return l23Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return rde.a;
                        }
                    }
                }
            }
        }
        rf0Var = new rf0(q13Var);
        Object obj2 = rf0Var.d;
        i = rf0Var.e;
        if (i != 0) {
        }
    }
}
