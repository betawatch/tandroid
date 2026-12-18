// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class gee {
    public static final Object a(bj3[] bj3VarArr, gyb gybVar) {
        if (bj3VarArr.length == 0) {
            return r84.a;
        }
        se0 se0Var = new se0(bj3VarArr);
        ad1 ad1Var = new ad1(1, wbf.a(gybVar));
        ad1Var.s();
        int length = bj3VarArr.length;
        qe0[] qe0VarArr = new qe0[length];
        for (int i = 0; i < length; i++) {
            bj3 bj3Var = bj3VarArr[i];
            bj3Var.start();
            qe0 qe0Var = new qe0(se0Var, ad1Var);
            qe0Var.f = ddf.c(bj3Var, true, qe0Var);
            qe0VarArr[i] = qe0Var;
        }
        re0 re0Var = new re0(qe0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            qe0 qe0Var2 = qe0VarArr[i2];
            qe0Var2.getClass();
            ey.a.putObjectVolatile(qe0Var2, qe0.n, re0Var);
        }
        if (ad1Var.r() instanceof c18) {
            ad1Var.v(re0Var);
        } else {
            re0Var.b();
        }
        return ad1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, w03 w03Var) {
        ue0 ue0Var;
        int i;
        Iterator it;
        if (w03Var instanceof ue0) {
            ue0Var = (ue0) w03Var;
            int i2 = ue0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ue0Var.c = i2 - TLObject.FLAG_31;
                Object obj = ue0Var.b;
                i = ue0Var.c;
                if (i != 0) {
                    wjf.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = ue0Var.a;
                    wjf.b(obj);
                }
                while (it.hasNext()) {
                    z66 z66Var = (z66) it.next();
                    ue0Var.a = it;
                    ue0Var.c = 1;
                    Object join = z66Var.join(ue0Var);
                    r13 r13Var = r13.a;
                    if (join == r13Var) {
                        return r13Var;
                    }
                }
                return fsc.a;
            }
        }
        ue0Var = new ue0(w03Var);
        Object obj2 = ue0Var.b;
        i = ue0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return fsc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(z66[] z66VarArr, w03 w03Var) {
        te0 te0Var;
        int i;
        int i2;
        z66[] z66VarArr2;
        int length;
        if (w03Var instanceof te0) {
            te0Var = (te0) w03Var;
            int i3 = te0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                te0Var.e = i3 - TLObject.FLAG_31;
                Object obj = te0Var.d;
                i = te0Var.e;
                if (i != 0) {
                    wjf.b(obj);
                    i2 = 0;
                    z66VarArr2 = z66VarArr;
                    length = z66VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = te0Var.c;
                    i2 = te0Var.b;
                    z66[] z66VarArr3 = (z66[]) te0Var.a;
                    wjf.b(obj);
                    z66VarArr2 = z66VarArr3;
                    i2++;
                    if (i2 < length) {
                        z66 z66Var = z66VarArr2[i2];
                        te0Var.a = z66VarArr2;
                        te0Var.b = i2;
                        te0Var.c = length;
                        te0Var.e = 1;
                        Object join = z66Var.join(te0Var);
                        r13 r13Var = r13.a;
                        if (join == r13Var) {
                            return r13Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return fsc.a;
                        }
                    }
                }
            }
        }
        te0Var = new te0(w03Var);
        Object obj2 = te0Var.d;
        i = te0Var.e;
        if (i != 0) {
        }
    }
}
