// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class fyd {
    public static final Object a(ye3[] ye3VarArr, blb blbVar) {
        if (ye3VarArr.length == 0) {
            return f44.a;
        }
        id0 id0Var = new id0(ye3VarArr);
        jb1 jb1Var = new jb1(1, tve.a(blbVar));
        jb1Var.s();
        int length = ye3VarArr.length;
        gd0[] gd0VarArr = new gd0[length];
        for (int i = 0; i < length; i++) {
            ye3 ye3Var = ye3VarArr[i];
            ye3Var.start();
            gd0 gd0Var = new gd0(id0Var, jb1Var);
            gd0Var.f = fwe.c(ye3Var, true, gd0Var);
            gd0VarArr[i] = gd0Var;
        }
        hd0 hd0Var = new hd0(gd0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            gd0 gd0Var2 = gd0VarArr[i2];
            gd0Var2.getClass();
            dx.a.putObjectVolatile(gd0Var2, gd0.n, hd0Var);
        }
        if (jb1Var.r() instanceof xq7) {
            jb1Var.v(hd0Var);
        } else {
            hd0Var.b();
        }
        return jb1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, ey2 ey2Var) {
        kd0 kd0Var;
        int i;
        Iterator it;
        if (ey2Var instanceof kd0) {
            kd0Var = (kd0) ey2Var;
            int i2 = kd0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                kd0Var.c = i2 - TLObject.FLAG_31;
                Object obj = kd0Var.b;
                i = kd0Var.c;
                if (i != 0) {
                    m3f.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = kd0Var.a;
                    m3f.b(obj);
                }
                while (it.hasNext()) {
                    gy5 gy5Var = (gy5) it.next();
                    kd0Var.a = it;
                    kd0Var.c = 1;
                    Object join = gy5Var.join(kd0Var);
                    zy2 zy2Var = zy2.a;
                    if (join == zy2Var) {
                        return zy2Var;
                    }
                }
                return lec.a;
            }
        }
        kd0Var = new kd0(ey2Var);
        Object obj2 = kd0Var.b;
        i = kd0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return lec.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(gy5[] gy5VarArr, ey2 ey2Var) {
        jd0 jd0Var;
        int i;
        int i2;
        gy5[] gy5VarArr2;
        int length;
        if (ey2Var instanceof jd0) {
            jd0Var = (jd0) ey2Var;
            int i3 = jd0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                jd0Var.e = i3 - TLObject.FLAG_31;
                Object obj = jd0Var.d;
                i = jd0Var.e;
                if (i != 0) {
                    m3f.b(obj);
                    i2 = 0;
                    gy5VarArr2 = gy5VarArr;
                    length = gy5VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = jd0Var.c;
                    i2 = jd0Var.b;
                    gy5[] gy5VarArr3 = (gy5[]) jd0Var.a;
                    m3f.b(obj);
                    gy5VarArr2 = gy5VarArr3;
                    i2++;
                    if (i2 < length) {
                        gy5 gy5Var = gy5VarArr2[i2];
                        jd0Var.a = gy5VarArr2;
                        jd0Var.b = i2;
                        jd0Var.c = length;
                        jd0Var.e = 1;
                        Object join = gy5Var.join(jd0Var);
                        zy2 zy2Var = zy2.a;
                        if (join == zy2Var) {
                            return zy2Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return lec.a;
                        }
                    }
                }
            }
        }
        jd0Var = new jd0(ey2Var);
        Object obj2 = jd0Var.d;
        i = jd0Var.e;
        if (i != 0) {
        }
    }
}
