// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class uvd {
    public static final Object a(bf3[] bf3VarArr, yib yibVar) {
        if (bf3VarArr.length == 0) {
            return c44.a;
        }
        yd0 yd0Var = new yd0(bf3VarArr);
        xb1 xb1Var = new xb1(1, hte.a(yibVar));
        xb1Var.s();
        int length = bf3VarArr.length;
        wd0[] wd0VarArr = new wd0[length];
        for (int i = 0; i < length; i++) {
            bf3 bf3Var = bf3VarArr[i];
            bf3Var.start();
            wd0 wd0Var = new wd0(yd0Var, xb1Var);
            wd0Var.f = qte.c(bf3Var, true, wd0Var);
            wd0VarArr[i] = wd0Var;
        }
        xd0 xd0Var = new xd0(wd0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            wd0 wd0Var2 = wd0VarArr[i2];
            wd0Var2.getClass();
            fy.a.putObjectVolatile(wd0Var2, wd0.n, xd0Var);
        }
        if (xb1Var.r() instanceof xo7) {
            xb1Var.v(xd0Var);
        } else {
            xd0Var.b();
        }
        return xb1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, gy2 gy2Var) {
        ae0 ae0Var;
        int i;
        Iterator it;
        if (gy2Var instanceof ae0) {
            ae0Var = (ae0) gy2Var;
            int i2 = ae0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ae0Var.c = i2 - TLObject.FLAG_31;
                Object obj = ae0Var.b;
                i = ae0Var.c;
                if (i != 0) {
                    w0f.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = ae0Var.a;
                    w0f.b(obj);
                }
                while (it.hasNext()) {
                    ax5 ax5Var = (ax5) it.next();
                    ae0Var.a = it;
                    ae0Var.c = 1;
                    Object join = ax5Var.join(ae0Var);
                    bz2 bz2Var = bz2.a;
                    if (join == bz2Var) {
                        return bz2Var;
                    }
                }
                return icc.a;
            }
        }
        ae0Var = new ae0(gy2Var);
        Object obj2 = ae0Var.b;
        i = ae0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return icc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(ax5[] ax5VarArr, gy2 gy2Var) {
        zd0 zd0Var;
        int i;
        int i2;
        ax5[] ax5VarArr2;
        int length;
        if (gy2Var instanceof zd0) {
            zd0Var = (zd0) gy2Var;
            int i3 = zd0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                zd0Var.e = i3 - TLObject.FLAG_31;
                Object obj = zd0Var.d;
                i = zd0Var.e;
                if (i != 0) {
                    w0f.b(obj);
                    i2 = 0;
                    ax5VarArr2 = ax5VarArr;
                    length = ax5VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = zd0Var.c;
                    i2 = zd0Var.b;
                    ax5[] ax5VarArr3 = (ax5[]) zd0Var.a;
                    w0f.b(obj);
                    ax5VarArr2 = ax5VarArr3;
                    i2++;
                    if (i2 < length) {
                        ax5 ax5Var = ax5VarArr2[i2];
                        zd0Var.a = ax5VarArr2;
                        zd0Var.b = i2;
                        zd0Var.c = length;
                        zd0Var.e = 1;
                        Object join = ax5Var.join(zd0Var);
                        bz2 bz2Var = bz2.a;
                        if (join == bz2Var) {
                            return bz2Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return icc.a;
                        }
                    }
                }
            }
        }
        zd0Var = new zd0(gy2Var);
        Object obj2 = zd0Var.d;
        i = zd0Var.e;
        if (i != 0) {
        }
    }
}
