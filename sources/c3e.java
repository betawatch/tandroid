// default package

import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class c3e {
    public static final Object a(ng3[] ng3VarArr, spb spbVar) {
        if (ng3VarArr.length == 0) {
            return v54.a;
        }
        he0 he0Var = new he0(ng3VarArr);
        jc1 jc1Var = new jc1(1, t0f.a(spbVar));
        jc1Var.s();
        int length = ng3VarArr.length;
        fe0[] fe0VarArr = new fe0[length];
        for (int i = 0; i < length; i++) {
            ng3 ng3Var = ng3VarArr[i];
            ng3Var.start();
            fe0 fe0Var = new fe0(he0Var, jc1Var);
            fe0Var.f = i1f.c(ng3Var, true, fe0Var);
            fe0VarArr[i] = fe0Var;
        }
        ge0 ge0Var = new ge0(fe0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            fe0 fe0Var2 = fe0VarArr[i2];
            fe0Var2.getClass();
            cy.a.putObjectVolatile(fe0Var2, fe0.n, ge0Var);
        }
        if (jc1Var.r() instanceof wu7) {
            jc1Var.v(ge0Var);
        } else {
            ge0Var.b();
        }
        return jc1Var.q();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(Collection collection, rz2 rz2Var) {
        je0 je0Var;
        int i;
        Iterator it;
        if (rz2Var instanceof je0) {
            je0Var = (je0) rz2Var;
            int i2 = je0Var.c;
            if ((i2 & TLObject.FLAG_31) != 0) {
                je0Var.c = i2 - TLObject.FLAG_31;
                Object obj = je0Var.b;
                i = je0Var.c;
                if (i != 0) {
                    q8f.b(obj);
                    it = collection.iterator();
                } else {
                    if (i != 1) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = je0Var.a;
                    q8f.b(obj);
                }
                while (it.hasNext()) {
                    p16 p16Var = (p16) it.next();
                    je0Var.a = it;
                    je0Var.c = 1;
                    Object join = p16Var.join(je0Var);
                    m03 m03Var = m03.a;
                    if (join == m03Var) {
                        return m03Var;
                    }
                }
                return fjc.a;
            }
        }
        je0Var = new je0(rz2Var);
        Object obj2 = je0Var.b;
        i = je0Var.c;
        if (i != 0) {
        }
        while (it.hasNext()) {
        }
        return fjc.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:10:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(p16[] p16VarArr, rz2 rz2Var) {
        ie0 ie0Var;
        int i;
        int i2;
        p16[] p16VarArr2;
        int length;
        if (rz2Var instanceof ie0) {
            ie0Var = (ie0) rz2Var;
            int i3 = ie0Var.e;
            if ((i3 & TLObject.FLAG_31) != 0) {
                ie0Var.e = i3 - TLObject.FLAG_31;
                Object obj = ie0Var.d;
                i = ie0Var.e;
                if (i != 0) {
                    q8f.b(obj);
                    i2 = 0;
                    p16VarArr2 = p16VarArr;
                    length = p16VarArr.length;
                    if (i2 < length) {
                    }
                } else {
                    if (i != 1) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    length = ie0Var.c;
                    i2 = ie0Var.b;
                    p16[] p16VarArr3 = (p16[]) ie0Var.a;
                    q8f.b(obj);
                    p16VarArr2 = p16VarArr3;
                    i2++;
                    if (i2 < length) {
                        p16 p16Var = p16VarArr2[i2];
                        ie0Var.a = p16VarArr2;
                        ie0Var.b = i2;
                        ie0Var.c = length;
                        ie0Var.e = 1;
                        Object join = p16Var.join(ie0Var);
                        m03 m03Var = m03.a;
                        if (join == m03Var) {
                            return m03Var;
                        }
                        i2++;
                        if (i2 < length) {
                            return fjc.a;
                        }
                    }
                }
            }
        }
        ie0Var = new ie0(rz2Var);
        Object obj2 = ie0Var.d;
        i = ie0Var.e;
        if (i != 0) {
        }
    }
}
