// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class ufe {
    public static final Object a(ek3[] ek3VarArr, bzb bzbVar) {
        if (ek3VarArr.length == 0) {
            return w94.a;
        }
        sf0 sf0Var = new sf0(ek3VarArr);
        xd1 xd1Var = new xd1(1, fdf.a(bzbVar));
        xd1Var.s();
        int length = ek3VarArr.length;
        qf0[] qf0VarArr = new qf0[length];
        for (int i = 0; i < length; i++) {
            ek3 ek3Var = ek3VarArr[i];
            ek3Var.start();
            qf0 qf0Var = new qf0(sf0Var, xd1Var);
            qf0Var.f = ief.c(ek3Var, true, qf0Var);
            qf0VarArr[i] = qf0Var;
        }
        rf0 rf0Var = new rf0(qf0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            qf0 qf0Var2 = qf0VarArr[i2];
            qf0Var2.getClass();
            ez.a.putObjectVolatile(qf0Var2, qf0.n, rf0Var);
        }
        if (xd1Var.r() instanceof d28) {
            xd1Var.v(rf0Var);
        } else {
            rf0Var.b();
        }
        return xd1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, w13 w13Var) {
        uf0 uf0Var;
        int i;
        Iterator it;
        if (w13Var instanceof uf0) {
            uf0Var = (uf0) w13Var;
            int i2 = uf0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                uf0Var.c = i2 - TLObject.FLAG_31;
                Object obj = uf0Var.b;
                i = uf0Var.c;
                if (i != 0) {
                    blf.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = uf0Var.a;
                    blf.b(obj);
                }
                while (it.hasNext()) {
                    e86 e86Var = (e86) it.next();
                    uf0Var.a = it;
                    uf0Var.c = 1;
                    Object join = e86Var.join(uf0Var);
                    r23 r23Var = r23.a;
                    if (join == r23Var) {
                        return r23Var;
                    }
                }
                return etc.a;
            }
        }
        uf0Var = new uf0(w13Var);
        Object obj2 = uf0Var.b;
        i = uf0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return etc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(e86[] e86VarArr, w13 w13Var) {
        tf0 tf0Var;
        int i;
        int i2;
        e86[] e86VarArr2;
        int length;
        if (w13Var instanceof tf0) {
            tf0Var = (tf0) w13Var;
            int i3 = tf0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                tf0Var.e = i3 - TLObject.FLAG_31;
                Object obj = tf0Var.d;
                i = tf0Var.e;
                if (i != 0) {
                    blf.b(obj);
                    i2 = 0;
                    e86VarArr2 = e86VarArr;
                    length = e86VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = tf0Var.c;
                    i2 = tf0Var.b;
                    e86[] e86VarArr3 = (e86[]) tf0Var.a;
                    blf.b(obj);
                    e86VarArr2 = e86VarArr3;
                    i2++;
                    if (i2 < length) {
                        e86 e86Var = e86VarArr2[i2];
                        tf0Var.a = e86VarArr2;
                        tf0Var.b = i2;
                        tf0Var.c = length;
                        tf0Var.e = 1;
                        Object join = e86Var.join(tf0Var);
                        r23 r23Var = r23.a;
                        if (join == r23Var) {
                            return r23Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return etc.a;
                        }
                    }
                }
            }
        }
        tf0Var = new tf0(w13Var);
        Object obj2 = tf0Var.d;
        i = tf0Var.e;
        if (i != 0) {
        }
    }
}
