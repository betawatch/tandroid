// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class sse {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(lo4 lo4Var, ey2 ey2Var) {
        cp4 cp4Var;
        int i;
        yd3 yd3Var;
        jd9 jd9Var;
        j1 e;
        bp4 bp4Var;
        Object obj;
        if (ey2Var instanceof cp4) {
            cp4Var = (cp4) ey2Var;
            int i2 = cp4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                cp4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = cp4Var.c;
                i = cp4Var.d;
                yd3Var = dmd.a;
                if (i != 0) {
                    m3f.b(obj2);
                    jd9 jd9Var2 = new jd9();
                    jd9Var2.a = yd3Var;
                    bp4 bp4Var2 = new bp4(jd9Var2, (byte) 0);
                    try {
                        cp4Var.a = jd9Var2;
                        cp4Var.b = bp4Var2;
                        cp4Var.d = 1;
                        Object k = lo4Var.k(bp4Var2, cp4Var);
                        Object obj3 = zy2.a;
                        if (k == obj3) {
                            return obj3;
                        }
                        jd9Var = jd9Var2;
                    } catch (j1 e2) {
                        jd9Var = jd9Var2;
                        e = e2;
                        bp4Var = bp4Var2;
                        if (e.a != bp4Var) {
                            throw e;
                        }
                        obj = jd9Var.a;
                        if (obj == yd3Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    bp4Var = cp4Var.b;
                    jd9Var = cp4Var.a;
                    try {
                        m3f.b(obj2);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != bp4Var) {
                        }
                        obj = jd9Var.a;
                        if (obj == yd3Var) {
                        }
                    }
                }
                obj = jd9Var.a;
                if (obj == yd3Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        cp4Var = new cp4(ey2Var);
        Object obj22 = cp4Var.c;
        i = cp4Var.d;
        yd3Var = dmd.a;
        if (i != 0) {
        }
        obj = jd9Var.a;
        if (obj == yd3Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(lo4 lo4Var, ey2 ey2Var) {
        dp4 dp4Var;
        int i;
        jd9 jd9Var;
        j1 e;
        bp4 bp4Var;
        if (ey2Var instanceof dp4) {
            dp4Var = (dp4) ey2Var;
            int i2 = dp4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                dp4Var.d = i2 - TLObject.FLAG_31;
                Object obj = dp4Var.c;
                i = dp4Var.d;
                if (i != 0) {
                    m3f.b(obj);
                    jd9 jd9Var2 = new jd9();
                    bp4 bp4Var2 = new bp4(jd9Var2, (byte) 1);
                    try {
                        dp4Var.a = jd9Var2;
                        dp4Var.b = bp4Var2;
                        dp4Var.d = 1;
                        Object k = lo4Var.k(bp4Var2, dp4Var);
                        Object obj2 = zy2.a;
                        if (k == obj2) {
                            return obj2;
                        }
                        jd9Var = jd9Var2;
                    } catch (j1 e2) {
                        jd9Var = jd9Var2;
                        e = e2;
                        bp4Var = bp4Var2;
                        if (e.a != bp4Var) {
                        }
                        return jd9Var.a;
                    }
                } else {
                    if (i != 1) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    bp4Var = dp4Var.b;
                    jd9Var = dp4Var.a;
                    try {
                        m3f.b(obj);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != bp4Var) {
                            throw e;
                        }
                        return jd9Var.a;
                    }
                }
                return jd9Var.a;
            }
        }
        dp4Var = new dp4(ey2Var);
        Object obj3 = dp4Var.c;
        i = dp4Var.d;
        if (i != 0) {
        }
        return jd9Var.a;
    }
}
