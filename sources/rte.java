// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class rte {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(fp4 fp4Var, xy2 xy2Var) {
        wp4 wp4Var;
        int i;
        iu5 iu5Var;
        zd9 zd9Var;
        j1 e;
        vp4 vp4Var;
        Object obj;
        if (xy2Var instanceof wp4) {
            wp4Var = (wp4) xy2Var;
            int i2 = wp4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                wp4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = wp4Var.c;
                i = wp4Var.d;
                iu5Var = dnd.a;
                if (i != 0) {
                    k4f.b(obj2);
                    zd9 zd9Var2 = new zd9();
                    zd9Var2.a = iu5Var;
                    vp4 vp4Var2 = new vp4(zd9Var2, (byte) 0);
                    try {
                        wp4Var.a = zd9Var2;
                        wp4Var.b = vp4Var2;
                        wp4Var.d = 1;
                        Object k = fp4Var.k(vp4Var2, wp4Var);
                        Object obj3 = sz2.a;
                        if (k == obj3) {
                            return obj3;
                        }
                        zd9Var = zd9Var2;
                    } catch (j1 e2) {
                        zd9Var = zd9Var2;
                        e = e2;
                        vp4Var = vp4Var2;
                        if (e.a != vp4Var) {
                            throw e;
                        }
                        obj = zd9Var.a;
                        if (obj == iu5Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    vp4Var = wp4Var.b;
                    zd9Var = wp4Var.a;
                    try {
                        k4f.b(obj2);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != vp4Var) {
                        }
                        obj = zd9Var.a;
                        if (obj == iu5Var) {
                        }
                    }
                }
                obj = zd9Var.a;
                if (obj == iu5Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        wp4Var = new wp4(xy2Var);
        Object obj22 = wp4Var.c;
        i = wp4Var.d;
        iu5Var = dnd.a;
        if (i != 0) {
        }
        obj = zd9Var.a;
        if (obj == iu5Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(fp4 fp4Var, xy2 xy2Var) {
        xp4 xp4Var;
        int i;
        zd9 zd9Var;
        j1 e;
        vp4 vp4Var;
        if (xy2Var instanceof xp4) {
            xp4Var = (xp4) xy2Var;
            int i2 = xp4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xp4Var.d = i2 - TLObject.FLAG_31;
                Object obj = xp4Var.c;
                i = xp4Var.d;
                if (i != 0) {
                    k4f.b(obj);
                    zd9 zd9Var2 = new zd9();
                    vp4 vp4Var2 = new vp4(zd9Var2, (byte) 1);
                    try {
                        xp4Var.a = zd9Var2;
                        xp4Var.b = vp4Var2;
                        xp4Var.d = 1;
                        Object k = fp4Var.k(vp4Var2, xp4Var);
                        Object obj2 = sz2.a;
                        if (k == obj2) {
                            return obj2;
                        }
                        zd9Var = zd9Var2;
                    } catch (j1 e2) {
                        zd9Var = zd9Var2;
                        e = e2;
                        vp4Var = vp4Var2;
                        if (e.a != vp4Var) {
                        }
                        return zd9Var.a;
                    }
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    vp4Var = xp4Var.b;
                    zd9Var = xp4Var.a;
                    try {
                        k4f.b(obj);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != vp4Var) {
                            throw e;
                        }
                        return zd9Var.a;
                    }
                }
                return zd9Var.a;
            }
        }
        xp4Var = new xp4(xy2Var);
        Object obj3 = xp4Var.c;
        i = xp4Var.d;
        if (i != 0) {
        }
        return zd9Var.a;
    }
}
