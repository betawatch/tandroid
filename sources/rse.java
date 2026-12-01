// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class rse {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(mo4 mo4Var, ey2 ey2Var) {
        dp4 dp4Var;
        int i;
        yd3 yd3Var;
        id9 id9Var;
        j1 e;
        cp4 cp4Var;
        Object obj;
        if (ey2Var instanceof dp4) {
            dp4Var = (dp4) ey2Var;
            int i2 = dp4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                dp4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = dp4Var.c;
                i = dp4Var.d;
                yd3Var = cmd.a;
                if (i != 0) {
                    l3f.b(obj2);
                    id9 id9Var2 = new id9();
                    id9Var2.a = yd3Var;
                    cp4 cp4Var2 = new cp4(id9Var2, (byte) 0);
                    try {
                        dp4Var.a = id9Var2;
                        dp4Var.b = cp4Var2;
                        dp4Var.d = 1;
                        Object k = mo4Var.k(cp4Var2, dp4Var);
                        Object obj3 = zy2.a;
                        if (k == obj3) {
                            return obj3;
                        }
                        id9Var = id9Var2;
                    } catch (j1 e2) {
                        id9Var = id9Var2;
                        e = e2;
                        cp4Var = cp4Var2;
                        if (e.a != cp4Var) {
                            throw e;
                        }
                        obj = id9Var.a;
                        if (obj == yd3Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    cp4Var = dp4Var.b;
                    id9Var = dp4Var.a;
                    try {
                        l3f.b(obj2);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != cp4Var) {
                        }
                        obj = id9Var.a;
                        if (obj == yd3Var) {
                        }
                    }
                }
                obj = id9Var.a;
                if (obj == yd3Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        dp4Var = new dp4(ey2Var);
        Object obj22 = dp4Var.c;
        i = dp4Var.d;
        yd3Var = cmd.a;
        if (i != 0) {
        }
        obj = id9Var.a;
        if (obj == yd3Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(mo4 mo4Var, ey2 ey2Var) {
        ep4 ep4Var;
        int i;
        id9 id9Var;
        j1 e;
        cp4 cp4Var;
        if (ey2Var instanceof ep4) {
            ep4Var = (ep4) ey2Var;
            int i2 = ep4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ep4Var.d = i2 - TLObject.FLAG_31;
                Object obj = ep4Var.c;
                i = ep4Var.d;
                if (i != 0) {
                    l3f.b(obj);
                    id9 id9Var2 = new id9();
                    cp4 cp4Var2 = new cp4(id9Var2, (byte) 1);
                    try {
                        ep4Var.a = id9Var2;
                        ep4Var.b = cp4Var2;
                        ep4Var.d = 1;
                        Object k = mo4Var.k(cp4Var2, ep4Var);
                        Object obj2 = zy2.a;
                        if (k == obj2) {
                            return obj2;
                        }
                        id9Var = id9Var2;
                    } catch (j1 e2) {
                        id9Var = id9Var2;
                        e = e2;
                        cp4Var = cp4Var2;
                        if (e.a != cp4Var) {
                        }
                        return id9Var.a;
                    }
                } else {
                    if (i != 1) {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    cp4Var = ep4Var.b;
                    id9Var = ep4Var.a;
                    try {
                        l3f.b(obj);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != cp4Var) {
                            throw e;
                        }
                        return id9Var.a;
                    }
                }
                return id9Var.a;
            }
        }
        ep4Var = new ep4(ey2Var);
        Object obj3 = ep4Var.c;
        i = ep4Var.d;
        if (i != 0) {
        }
        return id9Var.a;
    }
}
