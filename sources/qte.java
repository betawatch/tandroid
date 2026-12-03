// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
    public static final Object a(ep4 ep4Var, xy2 xy2Var) {
        vp4 vp4Var;
        int i;
        hu5 hu5Var;
        yd9 yd9Var;
        j1 e;
        up4 up4Var;
        Object obj;
        if (xy2Var instanceof vp4) {
            vp4Var = (vp4) xy2Var;
            int i2 = vp4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                vp4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = vp4Var.c;
                i = vp4Var.d;
                hu5Var = cnd.a;
                if (i != 0) {
                    j4f.b(obj2);
                    yd9 yd9Var2 = new yd9();
                    yd9Var2.a = hu5Var;
                    up4 up4Var2 = new up4(yd9Var2, (byte) 0);
                    try {
                        vp4Var.a = yd9Var2;
                        vp4Var.b = up4Var2;
                        vp4Var.d = 1;
                        Object k = ep4Var.k(up4Var2, vp4Var);
                        Object obj3 = sz2.a;
                        if (k == obj3) {
                            return obj3;
                        }
                        yd9Var = yd9Var2;
                    } catch (j1 e2) {
                        yd9Var = yd9Var2;
                        e = e2;
                        up4Var = up4Var2;
                        if (e.a != up4Var) {
                            throw e;
                        }
                        obj = yd9Var.a;
                        if (obj == hu5Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    up4Var = vp4Var.b;
                    yd9Var = vp4Var.a;
                    try {
                        j4f.b(obj2);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != up4Var) {
                        }
                        obj = yd9Var.a;
                        if (obj == hu5Var) {
                        }
                    }
                }
                obj = yd9Var.a;
                if (obj == hu5Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        vp4Var = new vp4(xy2Var);
        Object obj22 = vp4Var.c;
        i = vp4Var.d;
        hu5Var = cnd.a;
        if (i != 0) {
        }
        obj = yd9Var.a;
        if (obj == hu5Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(ep4 ep4Var, xy2 xy2Var) {
        wp4 wp4Var;
        int i;
        yd9 yd9Var;
        j1 e;
        up4 up4Var;
        if (xy2Var instanceof wp4) {
            wp4Var = (wp4) xy2Var;
            int i2 = wp4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                wp4Var.d = i2 - TLObject.FLAG_31;
                Object obj = wp4Var.c;
                i = wp4Var.d;
                if (i != 0) {
                    j4f.b(obj);
                    yd9 yd9Var2 = new yd9();
                    up4 up4Var2 = new up4(yd9Var2, (byte) 1);
                    try {
                        wp4Var.a = yd9Var2;
                        wp4Var.b = up4Var2;
                        wp4Var.d = 1;
                        Object k = ep4Var.k(up4Var2, wp4Var);
                        Object obj2 = sz2.a;
                        if (k == obj2) {
                            return obj2;
                        }
                        yd9Var = yd9Var2;
                    } catch (j1 e2) {
                        yd9Var = yd9Var2;
                        e = e2;
                        up4Var = up4Var2;
                        if (e.a != up4Var) {
                        }
                        return yd9Var.a;
                    }
                } else {
                    if (i != 1) {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    up4Var = wp4Var.b;
                    yd9Var = wp4Var.a;
                    try {
                        j4f.b(obj);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != up4Var) {
                            throw e;
                        }
                        return yd9Var.a;
                    }
                }
                return yd9Var.a;
            }
        }
        wp4Var = new wp4(xy2Var);
        Object obj3 = wp4Var.c;
        i = wp4Var.d;
        if (i != 0) {
        }
        return yd9Var.a;
    }
}
