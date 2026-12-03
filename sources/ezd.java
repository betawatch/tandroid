// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class ezd {
    public static final Object a(sf3[] sf3VarArr, ulb ulbVar) {
        if (sf3VarArr.length == 0) {
            return b54.a;
        }
        wd0 wd0Var = new wd0(sf3VarArr);
        wb1 wb1Var = new wb1(1, qwe.a(ulbVar));
        wb1Var.s();
        int length = sf3VarArr.length;
        ud0[] ud0VarArr = new ud0[length];
        for (int i = 0; i < length; i++) {
            sf3 sf3Var = sf3VarArr[i];
            sf3Var.start();
            ud0 ud0Var = new ud0(wd0Var, wb1Var);
            ud0Var.f = cxe.c(sf3Var, true, ud0Var);
            ud0VarArr[i] = ud0Var;
        }
        vd0 vd0Var = new vd0(ud0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            ud0 ud0Var2 = ud0VarArr[i2];
            ud0Var2.getClass();
            rx.a.putObjectVolatile(ud0Var2, ud0.n, vd0Var);
        }
        if (wb1Var.r() instanceof nr7) {
            wb1Var.v(vd0Var);
        } else {
            vd0Var.b();
        }
        return wb1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, yy2 yy2Var) {
        yd0 yd0Var;
        int i;
        Iterator it;
        if (yy2Var instanceof yd0) {
            yd0Var = (yd0) yy2Var;
            int i2 = yd0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                yd0Var.c = i2 - TLObject.FLAG_31;
                Object obj = yd0Var.b;
                i = yd0Var.c;
                if (i != 0) {
                    j4f.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = yd0Var.a;
                    j4f.b(obj);
                }
                while (it.hasNext()) {
                    cz5 cz5Var = (cz5) it.next();
                    yd0Var.a = it;
                    yd0Var.c = 1;
                    Object join = cz5Var.join(yd0Var);
                    tz2 tz2Var = tz2.a;
                    if (join == tz2Var) {
                        return tz2Var;
                    }
                }
                return gfc.a;
            }
        }
        yd0Var = new yd0(yy2Var);
        Object obj2 = yd0Var.b;
        i = yd0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return gfc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(cz5[] cz5VarArr, yy2 yy2Var) {
        xd0 xd0Var;
        int i;
        int i2;
        cz5[] cz5VarArr2;
        int length;
        if (yy2Var instanceof xd0) {
            xd0Var = (xd0) yy2Var;
            int i3 = xd0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                xd0Var.e = i3 - TLObject.FLAG_31;
                Object obj = xd0Var.d;
                i = xd0Var.e;
                if (i != 0) {
                    j4f.b(obj);
                    i2 = 0;
                    cz5VarArr2 = cz5VarArr;
                    length = cz5VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = xd0Var.c;
                    i2 = xd0Var.b;
                    cz5[] cz5VarArr3 = (cz5[]) xd0Var.a;
                    j4f.b(obj);
                    cz5VarArr2 = cz5VarArr3;
                    i2++;
                    if (i2 < length) {
                        cz5 cz5Var = cz5VarArr2[i2];
                        xd0Var.a = cz5VarArr2;
                        xd0Var.b = i2;
                        xd0Var.c = length;
                        xd0Var.e = 1;
                        Object join = cz5Var.join(xd0Var);
                        tz2 tz2Var = tz2.a;
                        if (join == tz2Var) {
                            return tz2Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return gfc.a;
                        }
                    }
                }
            }
        }
        xd0Var = new xd0(yy2Var);
        Object obj2 = xd0Var.d;
        i = xd0Var.e;
        if (i != 0) {
        }
    }
}
