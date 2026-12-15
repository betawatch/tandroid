// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class gye {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(kq4 kq4Var, rz2 rz2Var) {
        br4 br4Var;
        int i;
        zk9 zk9Var;
        ph9 ph9Var;
        j1 e;
        ar4 ar4Var;
        Object obj;
        if (rz2Var instanceof br4) {
            br4Var = (br4) rz2Var;
            int i2 = br4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                br4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = br4Var.c;
                i = br4Var.d;
                zk9Var = nrd.a;
                if (i != 0) {
                    c9f.b(obj2);
                    ph9 ph9Var2 = new ph9();
                    ph9Var2.a = zk9Var;
                    ar4 ar4Var2 = new ar4(ph9Var2, (byte) 0);
                    try {
                        br4Var.a = ph9Var2;
                        br4Var.b = ar4Var2;
                        br4Var.d = 1;
                        Object g = kq4Var.g(ar4Var2, br4Var);
                        Object obj3 = m03.a;
                        if (g == obj3) {
                            return obj3;
                        }
                        ph9Var = ph9Var2;
                    } catch (j1 e2) {
                        ph9Var = ph9Var2;
                        e = e2;
                        ar4Var = ar4Var2;
                        if (e.a != ar4Var) {
                            throw e;
                        }
                        obj = ph9Var.a;
                        if (obj == zk9Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ar4Var = br4Var.b;
                    ph9Var = br4Var.a;
                    try {
                        c9f.b(obj2);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != ar4Var) {
                        }
                        obj = ph9Var.a;
                        if (obj == zk9Var) {
                        }
                    }
                }
                obj = ph9Var.a;
                if (obj == zk9Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        br4Var = new br4(rz2Var);
        Object obj22 = br4Var.c;
        i = br4Var.d;
        zk9Var = nrd.a;
        if (i != 0) {
        }
        obj = ph9Var.a;
        if (obj == zk9Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(kq4 kq4Var, rz2 rz2Var) {
        cr4 cr4Var;
        int i;
        ph9 ph9Var;
        j1 e;
        ar4 ar4Var;
        if (rz2Var instanceof cr4) {
            cr4Var = (cr4) rz2Var;
            int i2 = cr4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                cr4Var.d = i2 - TLObject.FLAG_31;
                Object obj = cr4Var.c;
                i = cr4Var.d;
                if (i != 0) {
                    c9f.b(obj);
                    ph9 ph9Var2 = new ph9();
                    ar4 ar4Var2 = new ar4(ph9Var2, (byte) 1);
                    try {
                        cr4Var.a = ph9Var2;
                        cr4Var.b = ar4Var2;
                        cr4Var.d = 1;
                        Object g = kq4Var.g(ar4Var2, cr4Var);
                        Object obj2 = m03.a;
                        if (g == obj2) {
                            return obj2;
                        }
                        ph9Var = ph9Var2;
                    } catch (j1 e2) {
                        ph9Var = ph9Var2;
                        e = e2;
                        ar4Var = ar4Var2;
                        if (e.a != ar4Var) {
                        }
                        return ph9Var.a;
                    }
                } else {
                    if (i != 1) {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ar4Var = cr4Var.b;
                    ph9Var = cr4Var.a;
                    try {
                        c9f.b(obj);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != ar4Var) {
                            throw e;
                        }
                        return ph9Var.a;
                    }
                }
                return ph9Var.a;
            }
        }
        cr4Var = new cr4(rz2Var);
        Object obj3 = cr4Var.c;
        i = cr4Var.d;
        if (i != 0) {
        }
        return ph9Var.a;
    }
}
