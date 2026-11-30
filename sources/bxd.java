// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class bxd {
    public static final Object a(de3[] de3VarArr, vjb vjbVar) {
        if (de3VarArr.length == 0) {
            return j34.a;
        }
        yc0 yc0Var = new yc0(de3VarArr);
        xa1 xa1Var = new xa1(1, pue.a(vjbVar));
        xa1Var.s();
        int length = de3VarArr.length;
        wc0[] wc0VarArr = new wc0[length];
        for (int i = 0; i < length; i++) {
            de3 de3Var = de3VarArr[i];
            de3Var.start();
            wc0 wc0Var = new wc0(yc0Var, xa1Var);
            wc0Var.f = yue.c(de3Var, true, wc0Var);
            wc0VarArr[i] = wc0Var;
        }
        xc0 xc0Var = new xc0(wc0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            wc0 wc0Var2 = wc0VarArr[i2];
            wc0Var2.getClass();
            ex.a.putObjectVolatile(wc0Var2, wc0.n, xc0Var);
        }
        if (xa1Var.r() instanceof up7) {
            xa1Var.v(xc0Var);
        } else {
            xc0Var.b();
        }
        return xa1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, lx2 lx2Var) {
        ad0 ad0Var;
        int i;
        Iterator it;
        if (lx2Var instanceof ad0) {
            ad0Var = (ad0) lx2Var;
            int i2 = ad0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ad0Var.c = i2 - TLObject.FLAG_31;
                Object obj = ad0Var.b;
                i = ad0Var.c;
                if (i != 0) {
                    e2f.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = ad0Var.a;
                    e2f.b(obj);
                }
                while (it.hasNext()) {
                    ix5 ix5Var = (ix5) it.next();
                    ad0Var.a = it;
                    ad0Var.c = 1;
                    Object join = ix5Var.join(ad0Var);
                    gy2 gy2Var = gy2.a;
                    if (join == gy2Var) {
                        return gy2Var;
                    }
                }
                return edc.a;
            }
        }
        ad0Var = new ad0(lx2Var);
        Object obj2 = ad0Var.b;
        i = ad0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return edc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(ix5[] ix5VarArr, lx2 lx2Var) {
        zc0 zc0Var;
        int i;
        int i2;
        ix5[] ix5VarArr2;
        int length;
        if (lx2Var instanceof zc0) {
            zc0Var = (zc0) lx2Var;
            int i3 = zc0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                zc0Var.e = i3 - TLObject.FLAG_31;
                Object obj = zc0Var.d;
                i = zc0Var.e;
                if (i != 0) {
                    e2f.b(obj);
                    i2 = 0;
                    ix5VarArr2 = ix5VarArr;
                    length = ix5VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = zc0Var.c;
                    i2 = zc0Var.b;
                    ix5[] ix5VarArr3 = (ix5[]) zc0Var.a;
                    e2f.b(obj);
                    ix5VarArr2 = ix5VarArr3;
                    i2++;
                    if (i2 < length) {
                        ix5 ix5Var = ix5VarArr2[i2];
                        zc0Var.a = ix5VarArr2;
                        zc0Var.b = i2;
                        zc0Var.c = length;
                        zc0Var.e = 1;
                        Object join = ix5Var.join(zc0Var);
                        gy2 gy2Var = gy2.a;
                        if (join == gy2Var) {
                            return gy2Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return edc.a;
                        }
                    }
                }
            }
        }
        zc0Var = new zc0(lx2Var);
        Object obj2 = zc0Var.d;
        i = zc0Var.e;
        if (i != 0) {
        }
    }
}
