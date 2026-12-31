// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class i2h {
    public static final Object a(mf3[] mf3VarArr, ajb ajbVar) {
        if (mf3VarArr.length == 0) {
            return f44.a;
        }
        se0 se0Var = new se0(mf3VarArr);
        xb1 xb1Var = new xb1(1, c1i.a(ajbVar));
        xb1Var.s();
        int length = mf3VarArr.length;
        qe0[] qe0VarArr = new qe0[length];
        for (int i = 0; i < length; i++) {
            mf3 mf3Var = mf3VarArr[i];
            mf3Var.start();
            qe0 qe0Var = new qe0(se0Var, xb1Var);
            qe0Var.f = s1i.c(mf3Var, true, qe0Var);
            qe0VarArr[i] = qe0Var;
        }
        re0 re0Var = new re0(qe0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            qe0 qe0Var2 = qe0VarArr[i2];
            qe0Var2.getClass();
            jy.a.putObjectVolatile(qe0Var2, qe0.n, re0Var);
        }
        if (xb1Var.r() instanceof es7) {
            xb1Var.v(re0Var);
        } else {
            re0Var.b();
        }
        return xb1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, ix2 ix2Var) {
        ue0 ue0Var;
        int i;
        Iterator it;
        if (ix2Var instanceof ue0) {
            ue0Var = (ue0) ix2Var;
            int i2 = ue0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ue0Var.c = i2 - TLObject.FLAG_31;
                Object obj = ue0Var.b;
                i = ue0Var.c;
                if (i != 0) {
                    x7i.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = ue0Var.a;
                    x7i.b(obj);
                }
                while (it.hasNext()) {
                    xy5 xy5Var = (xy5) it.next();
                    ue0Var.a = it;
                    ue0Var.c = 1;
                    Object join = xy5Var.join(ue0Var);
                    dy2 dy2Var = dy2.a;
                    if (join == dy2Var) {
                        return dy2Var;
                    }
                }
                return fgf.a;
            }
        }
        ue0Var = new ue0(ix2Var);
        Object obj2 = ue0Var.b;
        i = ue0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return fgf.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(xy5[] xy5VarArr, ix2 ix2Var) {
        te0 te0Var;
        int i;
        int i2;
        xy5[] xy5VarArr2;
        int length;
        if (ix2Var instanceof te0) {
            te0Var = (te0) ix2Var;
            int i3 = te0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                te0Var.e = i3 - TLObject.FLAG_31;
                Object obj = te0Var.d;
                i = te0Var.e;
                if (i != 0) {
                    x7i.b(obj);
                    i2 = 0;
                    xy5VarArr2 = xy5VarArr;
                    length = xy5VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = te0Var.c;
                    i2 = te0Var.b;
                    xy5[] xy5VarArr3 = (xy5[]) te0Var.a;
                    x7i.b(obj);
                    xy5VarArr2 = xy5VarArr3;
                    i2++;
                    if (i2 < length) {
                        xy5 xy5Var = xy5VarArr2[i2];
                        te0Var.a = xy5VarArr2;
                        te0Var.b = i2;
                        te0Var.c = length;
                        te0Var.e = 1;
                        Object join = xy5Var.join(te0Var);
                        dy2 dy2Var = dy2.a;
                        if (join == dy2Var) {
                            return dy2Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return fgf.a;
                        }
                    }
                }
            }
        }
        te0Var = new te0(ix2Var);
        Object obj2 = te0Var.d;
        i = te0Var.e;
        if (i != 0) {
        }
    }
}
