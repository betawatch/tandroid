// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class ezd {
    public static final Object a(rf3[] rf3VarArr, tlb tlbVar) {
        if (rf3VarArr.length == 0) {
            return a54.a;
        }
        vd0 vd0Var = new vd0(rf3VarArr);
        vb1 vb1Var = new vb1(1, qwe.a(tlbVar));
        vb1Var.s();
        int length = rf3VarArr.length;
        td0[] td0VarArr = new td0[length];
        for (int i = 0; i < length; i++) {
            rf3 rf3Var = rf3VarArr[i];
            rf3Var.start();
            td0 td0Var = new td0(vd0Var, vb1Var);
            td0Var.f = cxe.c(rf3Var, true, td0Var);
            td0VarArr[i] = td0Var;
        }
        ud0 ud0Var = new ud0(td0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            td0 td0Var2 = td0VarArr[i2];
            td0Var2.getClass();
            qx.a.putObjectVolatile(td0Var2, td0.n, ud0Var);
        }
        if (vb1Var.r() instanceof mr7) {
            vb1Var.v(ud0Var);
        } else {
            ud0Var.b();
        }
        return vb1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, xy2 xy2Var) {
        xd0 xd0Var;
        int i;
        Iterator it;
        if (xy2Var instanceof xd0) {
            xd0Var = (xd0) xy2Var;
            int i2 = xd0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xd0Var.c = i2 - TLObject.FLAG_31;
                Object obj = xd0Var.b;
                i = xd0Var.c;
                if (i != 0) {
                    j4f.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = xd0Var.a;
                    j4f.b(obj);
                }
                while (it.hasNext()) {
                    az5 az5Var = (az5) it.next();
                    xd0Var.a = it;
                    xd0Var.c = 1;
                    Object join = az5Var.join(xd0Var);
                    sz2 sz2Var = sz2.a;
                    if (join == sz2Var) {
                        return sz2Var;
                    }
                }
                return ffc.a;
            }
        }
        xd0Var = new xd0(xy2Var);
        Object obj2 = xd0Var.b;
        i = xd0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return ffc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(az5[] az5VarArr, xy2 xy2Var) {
        wd0 wd0Var;
        int i;
        int i2;
        az5[] az5VarArr2;
        int length;
        if (xy2Var instanceof wd0) {
            wd0Var = (wd0) xy2Var;
            int i3 = wd0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                wd0Var.e = i3 - TLObject.FLAG_31;
                Object obj = wd0Var.d;
                i = wd0Var.e;
                if (i != 0) {
                    j4f.b(obj);
                    i2 = 0;
                    az5VarArr2 = az5VarArr;
                    length = az5VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = wd0Var.c;
                    i2 = wd0Var.b;
                    az5[] az5VarArr3 = (az5[]) wd0Var.a;
                    j4f.b(obj);
                    az5VarArr2 = az5VarArr3;
                    i2++;
                    if (i2 < length) {
                        az5 az5Var = az5VarArr2[i2];
                        wd0Var.a = az5VarArr2;
                        wd0Var.b = i2;
                        wd0Var.c = length;
                        wd0Var.e = 1;
                        Object join = az5Var.join(wd0Var);
                        sz2 sz2Var = sz2.a;
                        if (join == sz2Var) {
                            return sz2Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return ffc.a;
                        }
                    }
                }
            }
        }
        wd0Var = new wd0(xy2Var);
        Object obj2 = wd0Var.d;
        i = wd0Var.e;
        if (i != 0) {
        }
    }
}
