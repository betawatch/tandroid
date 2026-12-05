// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class u0e {
    public static final Object a(rf3[] rf3VarArr, hnb hnbVar) {
        if (rf3VarArr.length == 0) {
            return b54.a;
        }
        wd0 wd0Var = new wd0(rf3VarArr);
        wb1 wb1Var = new wb1(1, hye.a(hnbVar));
        wb1Var.s();
        int length = rf3VarArr.length;
        ud0[] ud0VarArr = new ud0[length];
        for (int i = 0; i < length; i++) {
            rf3 rf3Var = rf3VarArr[i];
            rf3Var.start();
            ud0 ud0Var = new ud0(wd0Var, wb1Var);
            ud0Var.f = tye.c(rf3Var, true, ud0Var);
            ud0VarArr[i] = ud0Var;
        }
        vd0 vd0Var = new vd0(ud0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            ud0 ud0Var2 = ud0VarArr[i2];
            ud0Var2.getClass();
            rx.a.putObjectVolatile(ud0Var2, ud0.n, vd0Var);
        }
        if (wb1Var.r() instanceof at7) {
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
    public static final Object b(Collection collection, xy2 xy2Var) {
        yd0 yd0Var;
        int i;
        Iterator it;
        if (xy2Var instanceof yd0) {
            yd0Var = (yd0) xy2Var;
            int i2 = yd0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                yd0Var.c = i2 - TLObject.FLAG_31;
                Object obj = yd0Var.b;
                i = yd0Var.c;
                if (i != 0) {
                    e6f.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = yd0Var.a;
                    e6f.b(obj);
                }
                while (it.hasNext()) {
                    mz5 mz5Var = (mz5) it.next();
                    yd0Var.a = it;
                    yd0Var.c = 1;
                    Object join = mz5Var.join(yd0Var);
                    sz2 sz2Var = sz2.a;
                    if (join == sz2Var) {
                        return sz2Var;
                    }
                }
                return vgc.a;
            }
        }
        yd0Var = new yd0(xy2Var);
        Object obj2 = yd0Var.b;
        i = yd0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return vgc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(mz5[] mz5VarArr, xy2 xy2Var) {
        xd0 xd0Var;
        int i;
        int i2;
        mz5[] mz5VarArr2;
        int length;
        if (xy2Var instanceof xd0) {
            xd0Var = (xd0) xy2Var;
            int i3 = xd0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                xd0Var.e = i3 - TLObject.FLAG_31;
                Object obj = xd0Var.d;
                i = xd0Var.e;
                if (i != 0) {
                    e6f.b(obj);
                    i2 = 0;
                    mz5VarArr2 = mz5VarArr;
                    length = mz5VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = xd0Var.c;
                    i2 = xd0Var.b;
                    mz5[] mz5VarArr3 = (mz5[]) xd0Var.a;
                    e6f.b(obj);
                    mz5VarArr2 = mz5VarArr3;
                    i2++;
                    if (i2 < length) {
                        mz5 mz5Var = mz5VarArr2[i2];
                        xd0Var.a = mz5VarArr2;
                        xd0Var.b = i2;
                        xd0Var.c = length;
                        xd0Var.e = 1;
                        Object join = mz5Var.join(xd0Var);
                        sz2 sz2Var = sz2.a;
                        if (join == sz2Var) {
                            return sz2Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return vgc.a;
                        }
                    }
                }
            }
        }
        xd0Var = new xd0(xy2Var);
        Object obj2 = xd0Var.d;
        i = xd0Var.e;
        if (i != 0) {
        }
    }
}
