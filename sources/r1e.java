// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class r1e {
    public static final Object a(bg3[] bg3VarArr, lob lobVar) {
        if (bg3VarArr.length == 0) {
            return j54.a;
        }
        ge0 ge0Var = new ge0(bg3VarArr);
        gc1 gc1Var = new gc1(1, ize.a(lobVar));
        gc1Var.s();
        int length = bg3VarArr.length;
        ee0[] ee0VarArr = new ee0[length];
        for (int i = 0; i < length; i++) {
            bg3 bg3Var = bg3VarArr[i];
            bg3Var.start();
            ee0 ee0Var = new ee0(ge0Var, gc1Var);
            ee0Var.f = wze.c(bg3Var, true, ee0Var);
            ee0VarArr[i] = ee0Var;
        }
        fe0 fe0Var = new fe0(ee0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            ee0 ee0Var2 = ee0VarArr[i2];
            ee0Var2.getClass();
            cy.a.putObjectVolatile(ee0Var2, ee0.n, fe0Var);
        }
        if (gc1Var.r() instanceof mu7) {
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
    public static final Object b(Collection collection, hz2 hz2Var) {
        ie0 ie0Var;
        int i;
        Iterator it;
        if (hz2Var instanceof ie0) {
            ie0Var = (ie0) hz2Var;
            int i2 = ie0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ie0Var.c = i2 - TLObject.FLAG_31;
                Object obj = ie0Var.b;
                i = ie0Var.c;
                if (i != 0) {
                    f7f.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = ie0Var.a;
                    f7f.b(obj);
                }
                while (it.hasNext()) {
                    v06 v06Var = (v06) it.next();
                    ie0Var.a = it;
                    ie0Var.c = 1;
                    Object join = v06Var.join(ie0Var);
                    c03 c03Var = c03.a;
                    if (join == c03Var) {
                        return c03Var;
                    }
                }
                return whc.a;
            }
        }
        ie0Var = new ie0(hz2Var);
        Object obj2 = ie0Var.b;
        i = ie0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return whc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(v06[] v06VarArr, hz2 hz2Var) {
        he0 he0Var;
        int i;
        int i2;
        v06[] v06VarArr2;
        int length;
        if (hz2Var instanceof he0) {
            he0Var = (he0) hz2Var;
            int i3 = he0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                he0Var.e = i3 - TLObject.FLAG_31;
                Object obj = he0Var.d;
                i = he0Var.e;
                if (i != 0) {
                    f7f.b(obj);
                    i2 = 0;
                    v06VarArr2 = v06VarArr;
                    length = v06VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = he0Var.c;
                    i2 = he0Var.b;
                    v06[] v06VarArr3 = (v06[]) he0Var.a;
                    f7f.b(obj);
                    v06VarArr2 = v06VarArr3;
                    i2++;
                    if (i2 < length) {
                        v06 v06Var = v06VarArr2[i2];
                        he0Var.a = v06VarArr2;
                        he0Var.b = i2;
                        he0Var.c = length;
                        he0Var.e = 1;
                        Object join = v06Var.join(he0Var);
                        c03 c03Var = c03.a;
                        if (join == c03Var) {
                            return c03Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return whc.a;
                        }
                    }
                }
            }
        }
        he0Var = new he0(hz2Var);
        Object obj2 = he0Var.d;
        i = he0Var.e;
        if (i != 0) {
        }
    }
}
