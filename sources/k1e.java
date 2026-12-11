// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class k1e {
    public static final Object a(ag3[] ag3VarArr, hob hobVar) {
        if (ag3VarArr.length == 0) {
            return h54.a;
        }
        ge0 ge0Var = new ge0(ag3VarArr);
        gc1 gc1Var = new gc1(1, zye.a(hobVar));
        gc1Var.s();
        int length = ag3VarArr.length;
        ee0[] ee0VarArr = new ee0[length];
        for (int i = 0; i < length; i++) {
            ag3 ag3Var = ag3VarArr[i];
            ag3Var.start();
            ee0 ee0Var = new ee0(ge0Var, gc1Var);
            ee0Var.f = nze.c(ag3Var, true, ee0Var);
            ee0VarArr[i] = ee0Var;
        }
        fe0 fe0Var = new fe0(ee0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            ee0 ee0Var2 = ee0VarArr[i2];
            ee0Var2.getClass();
            ay.a.putObjectVolatile(ee0Var2, ee0.n, fe0Var);
        }
        if (gc1Var.r() instanceof au7) {
            gc1Var.v(fe0Var);
        } else {
            fe0Var.b();
        }
        return gc1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, ez2 ez2Var) {
        ie0 ie0Var;
        int i;
        Iterator it;
        if (ez2Var instanceof ie0) {
            ie0Var = (ie0) ez2Var;
            int i2 = ie0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ie0Var.c = i2 - TLObject.FLAG_31;
                Object obj = ie0Var.b;
                i = ie0Var.c;
                if (i != 0) {
                    w6f.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = ie0Var.a;
                    w6f.b(obj);
                }
                while (it.hasNext()) {
                    t06 t06Var = (t06) it.next();
                    ie0Var.a = it;
                    ie0Var.c = 1;
                    Object join = t06Var.join(ie0Var);
                    zz2 zz2Var = zz2.a;
                    if (join == zz2Var) {
                        return zz2Var;
                    }
                }
                return mhc.a;
            }
        }
        ie0Var = new ie0(ez2Var);
        Object obj2 = ie0Var.b;
        i = ie0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return mhc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(t06[] t06VarArr, ez2 ez2Var) {
        he0 he0Var;
        int i;
        int i2;
        t06[] t06VarArr2;
        int length;
        if (ez2Var instanceof he0) {
            he0Var = (he0) ez2Var;
            int i3 = he0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                he0Var.e = i3 - TLObject.FLAG_31;
                Object obj = he0Var.d;
                i = he0Var.e;
                if (i != 0) {
                    w6f.b(obj);
                    i2 = 0;
                    t06VarArr2 = t06VarArr;
                    length = t06VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = he0Var.c;
                    i2 = he0Var.b;
                    t06[] t06VarArr3 = (t06[]) he0Var.a;
                    w6f.b(obj);
                    t06VarArr2 = t06VarArr3;
                    i2++;
                    if (i2 < length) {
                        t06 t06Var = t06VarArr2[i2];
                        he0Var.a = t06VarArr2;
                        he0Var.b = i2;
                        he0Var.c = length;
                        he0Var.e = 1;
                        Object join = t06Var.join(he0Var);
                        zz2 zz2Var = zz2.a;
                        if (join == zz2Var) {
                            return zz2Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return mhc.a;
                        }
                    }
                }
            }
        }
        he0Var = new he0(ez2Var);
        Object obj2 = he0Var.d;
        i = he0Var.e;
        if (i != 0) {
        }
    }
}
