// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class eye {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(jq4 jq4Var, rz2 rz2Var) {
        ar4 ar4Var;
        int i;
        yk9 yk9Var;
        oh9 oh9Var;
        j1 e;
        zq4 zq4Var;
        Object obj;
        if (rz2Var instanceof ar4) {
            ar4Var = (ar4) rz2Var;
            int i2 = ar4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ar4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = ar4Var.c;
                i = ar4Var.d;
                yk9Var = lrd.a;
                if (i != 0) {
                    a9f.b(obj2);
                    oh9 oh9Var2 = new oh9();
                    oh9Var2.a = yk9Var;
                    zq4 zq4Var2 = new zq4(oh9Var2, (byte) 0);
                    try {
                        ar4Var.a = oh9Var2;
                        ar4Var.b = zq4Var2;
                        ar4Var.d = 1;
                        Object g = jq4Var.g(zq4Var2, ar4Var);
                        Object obj3 = m03.a;
                        if (g == obj3) {
                            return obj3;
                        }
                        oh9Var = oh9Var2;
                    } catch (j1 e2) {
                        oh9Var = oh9Var2;
                        e = e2;
                        zq4Var = zq4Var2;
                        if (e.a != zq4Var) {
                            throw e;
                        }
                        obj = oh9Var.a;
                        if (obj == yk9Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zq4Var = ar4Var.b;
                    oh9Var = ar4Var.a;
                    try {
                        a9f.b(obj2);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != zq4Var) {
                        }
                        obj = oh9Var.a;
                        if (obj == yk9Var) {
                        }
                    }
                }
                obj = oh9Var.a;
                if (obj == yk9Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        ar4Var = new ar4(rz2Var);
        Object obj22 = ar4Var.c;
        i = ar4Var.d;
        yk9Var = lrd.a;
        if (i != 0) {
        }
        obj = oh9Var.a;
        if (obj == yk9Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(jq4 jq4Var, rz2 rz2Var) {
        br4 br4Var;
        int i;
        oh9 oh9Var;
        j1 e;
        zq4 zq4Var;
        if (rz2Var instanceof br4) {
            br4Var = (br4) rz2Var;
            int i2 = br4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                br4Var.d = i2 - TLObject.FLAG_31;
                Object obj = br4Var.c;
                i = br4Var.d;
                if (i != 0) {
                    a9f.b(obj);
                    oh9 oh9Var2 = new oh9();
                    zq4 zq4Var2 = new zq4(oh9Var2, (byte) 1);
                    try {
                        br4Var.a = oh9Var2;
                        br4Var.b = zq4Var2;
                        br4Var.d = 1;
                        Object g = jq4Var.g(zq4Var2, br4Var);
                        Object obj2 = m03.a;
                        if (g == obj2) {
                            return obj2;
                        }
                        oh9Var = oh9Var2;
                    } catch (j1 e2) {
                        oh9Var = oh9Var2;
                        e = e2;
                        zq4Var = zq4Var2;
                        if (e.a != zq4Var) {
                        }
                        return oh9Var.a;
                    }
                } else {
                    if (i != 1) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zq4Var = br4Var.b;
                    oh9Var = br4Var.a;
                    try {
                        a9f.b(obj);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != zq4Var) {
                            throw e;
                        }
                        return oh9Var.a;
                    }
                }
                return oh9Var.a;
            }
        }
        br4Var = new br4(rz2Var);
        Object obj3 = br4Var.c;
        i = br4Var.d;
        if (i != 0) {
        }
        return oh9Var.a;
    }
}
