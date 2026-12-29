// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class qug {
    public static final Object a(dh3[] dh3VarArr, lqb lqbVar) {
        if (dh3VarArr.length == 0) {
            return d64.a;
        }
        xe0 xe0Var = new xe0(dh3VarArr);
        mc1 mc1Var = new mc1(1, ish.a(lqbVar));
        mc1Var.s();
        int length = dh3VarArr.length;
        ve0[] ve0VarArr = new ve0[length];
        for (int i = 0; i < length; i++) {
            dh3 dh3Var = dh3VarArr[i];
            dh3Var.start();
            ve0 ve0Var = new ve0(xe0Var, mc1Var);
            ve0Var.f = mth.c(dh3Var, true, ve0Var);
            ve0VarArr[i] = ve0Var;
        }
        we0 we0Var = new we0(ve0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            ve0 ve0Var2 = ve0VarArr[i2];
            ve0Var2.getClass();
            ny.a.putObjectVolatile(ve0Var2, ve0.n, we0Var);
        }
        if (mc1Var.r() instanceof mw7) {
            mc1Var.v(we0Var);
        } else {
            we0Var.b();
        }
        return mc1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, xy2 xy2Var) {
        ze0 ze0Var;
        int i;
        Iterator it;
        if (xy2Var instanceof ze0) {
            ze0Var = (ze0) xy2Var;
            int i2 = ze0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ze0Var.c = i2 - TLObject.FLAG_31;
                Object obj = ze0Var.b;
                i = ze0Var.c;
                if (i != 0) {
                    wzh.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = ze0Var.a;
                    wzh.b(obj);
                }
                while (it.hasNext()) {
                    i26 i26Var = (i26) it.next();
                    ze0Var.a = it;
                    ze0Var.c = 1;
                    Object join = i26Var.join(ze0Var);
                    sz2 sz2Var = sz2.a;
                    if (join == sz2Var) {
                        return sz2Var;
                    }
                }
                return a8f.a;
            }
        }
        ze0Var = new ze0(xy2Var);
        Object obj2 = ze0Var.b;
        i = ze0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return a8f.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(i26[] i26VarArr, xy2 xy2Var) {
        ye0 ye0Var;
        int i;
        int i2;
        i26[] i26VarArr2;
        int length;
        if (xy2Var instanceof ye0) {
            ye0Var = (ye0) xy2Var;
            int i3 = ye0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                ye0Var.e = i3 - TLObject.FLAG_31;
                Object obj = ye0Var.d;
                i = ye0Var.e;
                if (i != 0) {
                    wzh.b(obj);
                    i2 = 0;
                    i26VarArr2 = i26VarArr;
                    length = i26VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = ye0Var.c;
                    i2 = ye0Var.b;
                    i26[] i26VarArr3 = (i26[]) ye0Var.a;
                    wzh.b(obj);
                    i26VarArr2 = i26VarArr3;
                    i2++;
                    if (i2 < length) {
                        i26 i26Var = i26VarArr2[i2];
                        ye0Var.a = i26VarArr2;
                        ye0Var.b = i2;
                        ye0Var.c = length;
                        ye0Var.e = 1;
                        Object join = i26Var.join(ye0Var);
                        sz2 sz2Var = sz2.a;
                        if (join == sz2Var) {
                            return sz2Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return a8f.a;
                        }
                    }
                }
            }
        }
        ye0Var = new ye0(xy2Var);
        Object obj2 = ye0Var.d;
        i = ye0Var.e;
        if (i != 0) {
        }
    }
}
