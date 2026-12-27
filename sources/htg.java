// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class htg {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(bv4 bv4Var, p13 p13Var) {
        rv4 rv4Var;
        int i;
        cy2 cy2Var;
        ap9 ap9Var;
        i1 e;
        qv4 qv4Var;
        Object obj;
        if (p13Var instanceof rv4) {
            rv4Var = (rv4) p13Var;
            int i2 = rv4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                rv4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = rv4Var.c;
                i = rv4Var.d;
                cy2Var = imf.a;
                if (i != 0) {
                    c4h.b(obj2);
                    ap9 ap9Var2 = new ap9();
                    ap9Var2.a = cy2Var;
                    qv4 qv4Var2 = new qv4(ap9Var2, (byte) 0);
                    try {
                        rv4Var.a = ap9Var2;
                        rv4Var.b = qv4Var2;
                        rv4Var.d = 1;
                        Object f = bv4Var.f(qv4Var2, rv4Var);
                        Object obj3 = k23.a;
                        if (f == obj3) {
                            return obj3;
                        }
                        ap9Var = ap9Var2;
                    } catch (i1 e2) {
                        ap9Var = ap9Var2;
                        e = e2;
                        qv4Var = qv4Var2;
                        if (e.a != qv4Var) {
                        }
                        obj = ap9Var.a;
                        if (obj == cy2Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qv4Var = rv4Var.b;
                    ap9Var = rv4Var.a;
                    try {
                        c4h.b(obj2);
                    } catch (i1 e3) {
                        e = e3;
                        if (e.a != qv4Var) {
                            throw e;
                        }
                        obj = ap9Var.a;
                        if (obj == cy2Var) {
                        }
                    }
                }
                obj = ap9Var.a;
                if (obj == cy2Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        rv4Var = new rv4(p13Var);
        Object obj22 = rv4Var.c;
        i = rv4Var.d;
        cy2Var = imf.a;
        if (i != 0) {
        }
        obj = ap9Var.a;
        if (obj == cy2Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(bv4 bv4Var, p13 p13Var) {
        sv4 sv4Var;
        int i;
        ap9 ap9Var;
        i1 e;
        qv4 qv4Var;
        if (p13Var instanceof sv4) {
            sv4Var = (sv4) p13Var;
            int i2 = sv4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                sv4Var.d = i2 - TLObject.FLAG_31;
                Object obj = sv4Var.c;
                i = sv4Var.d;
                if (i != 0) {
                    c4h.b(obj);
                    ap9 ap9Var2 = new ap9();
                    qv4 qv4Var2 = new qv4(ap9Var2, (byte) 1);
                    try {
                        sv4Var.a = ap9Var2;
                        sv4Var.b = qv4Var2;
                        sv4Var.d = 1;
                        Object f = bv4Var.f(qv4Var2, sv4Var);
                        Object obj2 = k23.a;
                        if (f == obj2) {
                            return obj2;
                        }
                        ap9Var = ap9Var2;
                    } catch (i1 e2) {
                        ap9Var = ap9Var2;
                        e = e2;
                        qv4Var = qv4Var2;
                        if (e.a != qv4Var) {
                        }
                        return ap9Var.a;
                    }
                } else {
                    if (i != 1) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qv4Var = sv4Var.b;
                    ap9Var = sv4Var.a;
                    try {
                        c4h.b(obj);
                    } catch (i1 e3) {
                        e = e3;
                        if (e.a != qv4Var) {
                            throw e;
                        }
                        return ap9Var.a;
                    }
                }
                return ap9Var.a;
            }
        }
        sv4Var = new sv4(p13Var);
        Object obj3 = sv4Var.c;
        i = sv4Var.d;
        if (i != 0) {
        }
        return ap9Var.a;
    }
}
