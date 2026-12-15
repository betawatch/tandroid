// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class uxe {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(hq4 hq4Var, rz2 rz2Var) {
        yq4 yq4Var;
        int i;
        vk9 vk9Var;
        lh9 lh9Var;
        j1 e;
        xq4 xq4Var;
        Object obj;
        if (rz2Var instanceof yq4) {
            yq4Var = (yq4) rz2Var;
            int i2 = yq4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                yq4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = yq4Var.c;
                i = yq4Var.d;
                vk9Var = brd.a;
                if (i != 0) {
                    q8f.b(obj2);
                    lh9 lh9Var2 = new lh9();
                    lh9Var2.a = vk9Var;
                    xq4 xq4Var2 = new xq4(lh9Var2, (byte) 0);
                    try {
                        yq4Var.a = lh9Var2;
                        yq4Var.b = xq4Var2;
                        yq4Var.d = 1;
                        Object g = hq4Var.g(xq4Var2, yq4Var);
                        Object obj3 = m03.a;
                        if (g == obj3) {
                            return obj3;
                        }
                        lh9Var = lh9Var2;
                    } catch (j1 e2) {
                        lh9Var = lh9Var2;
                        e = e2;
                        xq4Var = xq4Var2;
                        if (e.a != xq4Var) {
                            throw e;
                        }
                        obj = lh9Var.a;
                        if (obj == vk9Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xq4Var = yq4Var.b;
                    lh9Var = yq4Var.a;
                    try {
                        q8f.b(obj2);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != xq4Var) {
                        }
                        obj = lh9Var.a;
                        if (obj == vk9Var) {
                        }
                    }
                }
                obj = lh9Var.a;
                if (obj == vk9Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        yq4Var = new yq4(rz2Var);
        Object obj22 = yq4Var.c;
        i = yq4Var.d;
        vk9Var = brd.a;
        if (i != 0) {
        }
        obj = lh9Var.a;
        if (obj == vk9Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(hq4 hq4Var, rz2 rz2Var) {
        zq4 zq4Var;
        int i;
        lh9 lh9Var;
        j1 e;
        xq4 xq4Var;
        if (rz2Var instanceof zq4) {
            zq4Var = (zq4) rz2Var;
            int i2 = zq4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zq4Var.d = i2 - TLObject.FLAG_31;
                Object obj = zq4Var.c;
                i = zq4Var.d;
                if (i != 0) {
                    q8f.b(obj);
                    lh9 lh9Var2 = new lh9();
                    xq4 xq4Var2 = new xq4(lh9Var2, (byte) 1);
                    try {
                        zq4Var.a = lh9Var2;
                        zq4Var.b = xq4Var2;
                        zq4Var.d = 1;
                        Object g = hq4Var.g(xq4Var2, zq4Var);
                        Object obj2 = m03.a;
                        if (g == obj2) {
                            return obj2;
                        }
                        lh9Var = lh9Var2;
                    } catch (j1 e2) {
                        lh9Var = lh9Var2;
                        e = e2;
                        xq4Var = xq4Var2;
                        if (e.a != xq4Var) {
                        }
                        return lh9Var.a;
                    }
                } else {
                    if (i != 1) {
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xq4Var = zq4Var.b;
                    lh9Var = zq4Var.a;
                    try {
                        q8f.b(obj);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != xq4Var) {
                            throw e;
                        }
                        return lh9Var.a;
                    }
                }
                return lh9Var.a;
            }
        }
        zq4Var = new zq4(rz2Var);
        Object obj3 = zq4Var.c;
        i = zq4Var.d;
        if (i != 0) {
        }
        return lh9Var.a;
    }
}
