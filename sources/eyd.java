// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class eyd {
    public static final Object a(ye3[] ye3VarArr, alb albVar) {
        if (ye3VarArr.length == 0) {
            return g44.a;
        }
        id0 id0Var = new id0(ye3VarArr);
        jb1 jb1Var = new jb1(1, sve.a(albVar));
        jb1Var.s();
        int length = ye3VarArr.length;
        gd0[] gd0VarArr = new gd0[length];
        for (int i = 0; i < length; i++) {
            ye3 ye3Var = ye3VarArr[i];
            ye3Var.start();
            gd0 gd0Var = new gd0(id0Var, jb1Var);
            gd0Var.f = ewe.c(ye3Var, true, gd0Var);
            gd0VarArr[i] = gd0Var;
        }
        hd0 hd0Var = new hd0(gd0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            gd0 gd0Var2 = gd0VarArr[i2];
            gd0Var2.getClass();
            dx.a.putObjectVolatile(gd0Var2, gd0.n, hd0Var);
        }
        if (jb1Var.r() instanceof wq7) {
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
                    l3f.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = kd0Var.a;
                    l3f.b(obj);
                }
                while (it.hasNext()) {
                    hy5 hy5Var = (hy5) it.next();
                    kd0Var.a = it;
                    kd0Var.c = 1;
                    Object join = hy5Var.join(kd0Var);
                    zy2 zy2Var = zy2.a;
                    if (join == zy2Var) {
                        return zy2Var;
                    }
                }
                return jec.a;
            }
        }
        kd0Var = new kd0(ey2Var);
        Object obj2 = kd0Var.b;
        i = kd0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return jec.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(hy5[] hy5VarArr, ey2 ey2Var) {
        jd0 jd0Var;
        int i;
        int i2;
        hy5[] hy5VarArr2;
        int length;
        if (ey2Var instanceof jd0) {
            jd0Var = (jd0) ey2Var;
            int i3 = jd0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                jd0Var.e = i3 - TLObject.FLAG_31;
                Object obj = jd0Var.d;
                i = jd0Var.e;
                if (i != 0) {
                    l3f.b(obj);
                    i2 = 0;
                    hy5VarArr2 = hy5VarArr;
                    length = hy5VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = jd0Var.c;
                    i2 = jd0Var.b;
                    hy5[] hy5VarArr3 = (hy5[]) jd0Var.a;
                    l3f.b(obj);
                    hy5VarArr2 = hy5VarArr3;
                    i2++;
                    if (i2 < length) {
                        hy5 hy5Var = hy5VarArr2[i2];
                        jd0Var.a = hy5VarArr2;
                        jd0Var.b = i2;
                        jd0Var.c = length;
                        jd0Var.e = 1;
                        Object join = hy5Var.join(jd0Var);
                        zy2 zy2Var = zy2.a;
                        if (join == zy2Var) {
                            return zy2Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return jec.a;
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
