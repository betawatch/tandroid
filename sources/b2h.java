// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class b2h {
    public static final Object a(ie3[] ie3VarArr, sdb sdbVar) {
        if (ie3VarArr.length == 0) {
            return m24.a;
        }
        re0 re0Var = new re0(ie3VarArr);
        rb1 rb1Var = new rb1(1, f1i.a(sdbVar));
        rb1Var.s();
        int length = ie3VarArr.length;
        pe0[] pe0VarArr = new pe0[length];
        for (int i = 0; i < length; i++) {
            ie3 ie3Var = ie3VarArr[i];
            ie3Var.start();
            pe0 pe0Var = new pe0(re0Var, rb1Var);
            pe0Var.f = r1i.c(ie3Var, true, pe0Var);
            pe0VarArr[i] = pe0Var;
        }
        qe0 qe0Var = new qe0(pe0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            pe0 pe0Var2 = pe0VarArr[i2];
            pe0Var2.getClass();
            iy.a.putObjectVolatile(pe0Var2, pe0.n, qe0Var);
        }
        if (rb1Var.r() instanceof qp7) {
            rb1Var.v(qe0Var);
        } else {
            qe0Var.b();
        }
        return rb1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, jw2 jw2Var) {
        te0 te0Var;
        int i;
        Iterator it;
        if (jw2Var instanceof te0) {
            te0Var = (te0) jw2Var;
            int i2 = te0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                te0Var.c = i2 - TLObject.FLAG_31;
                Object obj = te0Var.b;
                i = te0Var.c;
                if (i != 0) {
                    d8i.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = te0Var.a;
                    d8i.b(obj);
                }
                while (it.hasNext()) {
                    vw5 vw5Var = (vw5) it.next();
                    te0Var.a = it;
                    te0Var.c = 1;
                    Object join = vw5Var.join(te0Var);
                    dx2 dx2Var = dx2.a;
                    if (join == dx2Var) {
                        return dx2Var;
                    }
                }
                return egf.a;
            }
        }
        te0Var = new te0(jw2Var);
        Object obj2 = te0Var.b;
        i = te0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return egf.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(vw5[] vw5VarArr, jw2 jw2Var) {
        se0 se0Var;
        int i;
        int i2;
        vw5[] vw5VarArr2;
        int length;
        if (jw2Var instanceof se0) {
            se0Var = (se0) jw2Var;
            int i3 = se0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                se0Var.e = i3 - TLObject.FLAG_31;
                Object obj = se0Var.d;
                i = se0Var.e;
                if (i != 0) {
                    d8i.b(obj);
                    i2 = 0;
                    vw5VarArr2 = vw5VarArr;
                    length = vw5VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = se0Var.c;
                    i2 = se0Var.b;
                    vw5[] vw5VarArr3 = (vw5[]) se0Var.a;
                    d8i.b(obj);
                    vw5VarArr2 = vw5VarArr3;
                    i2++;
                    if (i2 < length) {
                        vw5 vw5Var = vw5VarArr2[i2];
                        se0Var.a = vw5VarArr2;
                        se0Var.b = i2;
                        se0Var.c = length;
                        se0Var.e = 1;
                        Object join = vw5Var.join(se0Var);
                        dx2 dx2Var = dx2.a;
                        if (join == dx2Var) {
                            return dx2Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return egf.a;
                        }
                    }
                }
            }
        }
        se0Var = new se0(jw2Var);
        Object obj2 = se0Var.d;
        i = se0Var.e;
        if (i != 0) {
        }
    }
}
