// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class lud {
    public static final Object a(ae3[] ae3VarArr, oib oibVar) {
        if (ae3VarArr.length == 0) {
            return g34.a;
        }
        yc0 yc0Var = new yc0(ae3VarArr);
        xa1 xa1Var = new xa1(1, use.a(oibVar));
        xa1Var.s();
        int length = ae3VarArr.length;
        wc0[] wc0VarArr = new wc0[length];
        for (int i = 0; i < length; i++) {
            ae3 ae3Var = ae3VarArr[i];
            ae3Var.start();
            wc0 wc0Var = new wc0(yc0Var, xa1Var);
            wc0Var.f = dte.c(ae3Var, true, wc0Var);
            wc0VarArr[i] = wc0Var;
        }
        xc0 xc0Var = new xc0(wc0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            wc0 wc0Var2 = wc0VarArr[i2];
            wc0Var2.getClass();
            ex.a.putObjectVolatile(wc0Var2, wc0.n, xc0Var);
        }
        if (xa1Var.r() instanceof no7) {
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
    public static final Object b(Collection collection, jx2 jx2Var) {
        ad0 ad0Var;
        int i;
        Iterator it;
        if (jx2Var instanceof ad0) {
            ad0Var = (ad0) jx2Var;
            int i2 = ad0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ad0Var.c = i2 - TLObject.FLAG_31;
                Object obj = ad0Var.b;
                i = ad0Var.c;
                if (i != 0) {
                    k0f.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = ad0Var.a;
                    k0f.b(obj);
                }
                while (it.hasNext()) {
                    fw5 fw5Var = (fw5) it.next();
                    ad0Var.a = it;
                    ad0Var.c = 1;
                    Object join = fw5Var.join(ad0Var);
                    ey2 ey2Var = ey2.a;
                    if (join == ey2Var) {
                        return ey2Var;
                    }
                }
                return xbc.a;
            }
        }
        ad0Var = new ad0(jx2Var);
        Object obj2 = ad0Var.b;
        i = ad0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return xbc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(fw5[] fw5VarArr, jx2 jx2Var) {
        zc0 zc0Var;
        int i;
        int i2;
        fw5[] fw5VarArr2;
        int length;
        if (jx2Var instanceof zc0) {
            zc0Var = (zc0) jx2Var;
            int i3 = zc0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                zc0Var.e = i3 - TLObject.FLAG_31;
                Object obj = zc0Var.d;
                i = zc0Var.e;
                if (i != 0) {
                    k0f.b(obj);
                    i2 = 0;
                    fw5VarArr2 = fw5VarArr;
                    length = fw5VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = zc0Var.c;
                    i2 = zc0Var.b;
                    fw5[] fw5VarArr3 = (fw5[]) zc0Var.a;
                    k0f.b(obj);
                    fw5VarArr2 = fw5VarArr3;
                    i2++;
                    if (i2 < length) {
                        fw5 fw5Var = fw5VarArr2[i2];
                        zc0Var.a = fw5VarArr2;
                        zc0Var.b = i2;
                        zc0Var.c = length;
                        zc0Var.e = 1;
                        Object join = fw5Var.join(zc0Var);
                        ey2 ey2Var = ey2.a;
                        if (join == ey2Var) {
                            return ey2Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return xbc.a;
                        }
                    }
                }
            }
        }
        zc0Var = new zc0(jx2Var);
        Object obj2 = zc0Var.d;
        i = zc0Var.e;
        if (i != 0) {
        }
    }
}
