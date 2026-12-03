// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class qte {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(gp4 gp4Var, yy2 yy2Var) {
        xp4 xp4Var;
        int i;
        ju5 ju5Var;
        zd9 zd9Var;
        j1 e;
        wp4 wp4Var;
        Object obj;
        if (yy2Var instanceof xp4) {
            xp4Var = (xp4) yy2Var;
            int i2 = xp4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xp4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = xp4Var.c;
                i = xp4Var.d;
                ju5Var = cnd.a;
                if (i != 0) {
                    j4f.b(obj2);
                    zd9 zd9Var2 = new zd9();
                    zd9Var2.a = ju5Var;
                    wp4 wp4Var2 = new wp4(zd9Var2, (byte) 0);
                    try {
                        xp4Var.a = zd9Var2;
                        xp4Var.b = wp4Var2;
                        xp4Var.d = 1;
                        Object k = gp4Var.k(wp4Var2, xp4Var);
                        Object obj3 = tz2.a;
                        if (k == obj3) {
                            return obj3;
                        }
                        zd9Var = zd9Var2;
                    } catch (j1 e2) {
                        zd9Var = zd9Var2;
                        e = e2;
                        wp4Var = wp4Var2;
                        if (e.a != wp4Var) {
                            throw e;
                        }
                        obj = zd9Var.a;
                        if (obj == ju5Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wp4Var = xp4Var.b;
                    zd9Var = xp4Var.a;
                    try {
                        j4f.b(obj2);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != wp4Var) {
                        }
                        obj = zd9Var.a;
                        if (obj == ju5Var) {
                        }
                    }
                }
                obj = zd9Var.a;
                if (obj == ju5Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        xp4Var = new xp4(yy2Var);
        Object obj22 = xp4Var.c;
        i = xp4Var.d;
        ju5Var = cnd.a;
        if (i != 0) {
        }
        obj = zd9Var.a;
        if (obj == ju5Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(gp4 gp4Var, yy2 yy2Var) {
        yp4 yp4Var;
        int i;
        zd9 zd9Var;
        j1 e;
        wp4 wp4Var;
        if (yy2Var instanceof yp4) {
            yp4Var = (yp4) yy2Var;
            int i2 = yp4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                yp4Var.d = i2 - TLObject.FLAG_31;
                Object obj = yp4Var.c;
                i = yp4Var.d;
                if (i != 0) {
                    j4f.b(obj);
                    zd9 zd9Var2 = new zd9();
                    wp4 wp4Var2 = new wp4(zd9Var2, (byte) 1);
                    try {
                        yp4Var.a = zd9Var2;
                        yp4Var.b = wp4Var2;
                        yp4Var.d = 1;
                        Object k = gp4Var.k(wp4Var2, yp4Var);
                        Object obj2 = tz2.a;
                        if (k == obj2) {
                            return obj2;
                        }
                        zd9Var = zd9Var2;
                    } catch (j1 e2) {
                        zd9Var = zd9Var2;
                        e = e2;
                        wp4Var = wp4Var2;
                        if (e.a != wp4Var) {
                        }
                        return zd9Var.a;
                    }
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wp4Var = yp4Var.b;
                    zd9Var = yp4Var.a;
                    try {
                        j4f.b(obj);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != wp4Var) {
                            throw e;
                        }
                        return zd9Var.a;
                    }
                }
                return zd9Var.a;
            }
        }
        yp4Var = new yp4(yy2Var);
        Object obj3 = yp4Var.c;
        i = yp4Var.d;
        if (i != 0) {
        }
        return zd9Var.a;
    }
}
