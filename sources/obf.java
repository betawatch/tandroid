// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class obf {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(iv4 iv4Var, y13 y13Var) {
        yv4 yv4Var;
        int i;
        e36 e36Var;
        fq9 fq9Var;
        i1 e;
        xv4 xv4Var;
        Object obj;
        if (y13Var instanceof yv4) {
            yv4Var = (yv4) y13Var;
            int i2 = yv4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                yv4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = yv4Var.c;
                i = yv4Var.d;
                e36Var = l4e.a;
                if (i != 0) {
                    jmf.b(obj2);
                    fq9 fq9Var2 = new fq9();
                    fq9Var2.a = e36Var;
                    xv4 xv4Var2 = new xv4(fq9Var2, (byte) 0);
                    try {
                        yv4Var.a = fq9Var2;
                        yv4Var.b = xv4Var2;
                        yv4Var.d = 1;
                        Object e2 = iv4Var.e(xv4Var2, yv4Var);
                        Object obj3 = t23.a;
                        if (e2 == obj3) {
                            return obj3;
                        }
                        fq9Var = fq9Var2;
                    } catch (i1 e3) {
                        fq9Var = fq9Var2;
                        e = e3;
                        xv4Var = xv4Var2;
                        if (e.a != xv4Var) {
                        }
                        obj = fq9Var.a;
                        if (obj == e36Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xv4Var = yv4Var.b;
                    fq9Var = yv4Var.a;
                    try {
                        jmf.b(obj2);
                    } catch (i1 e4) {
                        e = e4;
                        if (e.a != xv4Var) {
                            throw e;
                        }
                        obj = fq9Var.a;
                        if (obj == e36Var) {
                        }
                    }
                }
                obj = fq9Var.a;
                if (obj == e36Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        yv4Var = new yv4(y13Var);
        Object obj22 = yv4Var.c;
        i = yv4Var.d;
        e36Var = l4e.a;
        if (i != 0) {
        }
        obj = fq9Var.a;
        if (obj == e36Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(iv4 iv4Var, y13 y13Var) {
        zv4 zv4Var;
        int i;
        fq9 fq9Var;
        i1 e;
        xv4 xv4Var;
        if (y13Var instanceof zv4) {
            zv4Var = (zv4) y13Var;
            int i2 = zv4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zv4Var.d = i2 - TLObject.FLAG_31;
                Object obj = zv4Var.c;
                i = zv4Var.d;
                if (i != 0) {
                    jmf.b(obj);
                    fq9 fq9Var2 = new fq9();
                    xv4 xv4Var2 = new xv4(fq9Var2, (byte) 1);
                    try {
                        zv4Var.a = fq9Var2;
                        zv4Var.b = xv4Var2;
                        zv4Var.d = 1;
                        Object e2 = iv4Var.e(xv4Var2, zv4Var);
                        Object obj2 = t23.a;
                        if (e2 == obj2) {
                            return obj2;
                        }
                        fq9Var = fq9Var2;
                    } catch (i1 e3) {
                        fq9Var = fq9Var2;
                        e = e3;
                        xv4Var = xv4Var2;
                        if (e.a != xv4Var) {
                        }
                        return fq9Var.a;
                    }
                } else {
                    if (i != 1) {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xv4Var = zv4Var.b;
                    fq9Var = zv4Var.a;
                    try {
                        jmf.b(obj);
                    } catch (i1 e4) {
                        e = e4;
                        if (e.a != xv4Var) {
                            throw e;
                        }
                        return fq9Var.a;
                    }
                }
                return fq9Var.a;
            }
        }
        zv4Var = new zv4(y13Var);
        Object obj3 = zv4Var.c;
        i = zv4Var.d;
        if (i != 0) {
        }
        return fq9Var.a;
    }
}
