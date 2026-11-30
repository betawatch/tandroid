// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class npe {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(jn4 jn4Var, jx2 jx2Var) {
        bo4 bo4Var;
        int i;
        px5 px5Var;
        xa9 xa9Var;
        j1 e;
        ao4 ao4Var;
        Object obj;
        if (jx2Var instanceof bo4) {
            bo4Var = (bo4) jx2Var;
            int i2 = bo4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                bo4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = bo4Var.c;
                i = bo4Var.d;
                px5Var = pid.a;
                if (i != 0) {
                    k0f.b(obj2);
                    xa9 xa9Var2 = new xa9();
                    xa9Var2.a = px5Var;
                    ao4 ao4Var2 = new ao4(xa9Var2, (byte) 0);
                    try {
                        bo4Var.a = xa9Var2;
                        bo4Var.b = ao4Var2;
                        bo4Var.d = 1;
                        Object k = jn4Var.k(ao4Var2, bo4Var);
                        Object obj3 = ey2.a;
                        if (k == obj3) {
                            return obj3;
                        }
                        xa9Var = xa9Var2;
                    } catch (j1 e2) {
                        xa9Var = xa9Var2;
                        e = e2;
                        ao4Var = ao4Var2;
                        if (e.a != ao4Var) {
                            throw e;
                        }
                        obj = xa9Var.a;
                        if (obj == px5Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ao4Var = bo4Var.b;
                    xa9Var = bo4Var.a;
                    try {
                        k0f.b(obj2);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != ao4Var) {
                        }
                        obj = xa9Var.a;
                        if (obj == px5Var) {
                        }
                    }
                }
                obj = xa9Var.a;
                if (obj == px5Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        bo4Var = new bo4(jx2Var);
        Object obj22 = bo4Var.c;
        i = bo4Var.d;
        px5Var = pid.a;
        if (i != 0) {
        }
        obj = xa9Var.a;
        if (obj == px5Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(jn4 jn4Var, jx2 jx2Var) {
        co4 co4Var;
        int i;
        xa9 xa9Var;
        j1 e;
        ao4 ao4Var;
        if (jx2Var instanceof co4) {
            co4Var = (co4) jx2Var;
            int i2 = co4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                co4Var.d = i2 - TLObject.FLAG_31;
                Object obj = co4Var.c;
                i = co4Var.d;
                if (i != 0) {
                    k0f.b(obj);
                    xa9 xa9Var2 = new xa9();
                    ao4 ao4Var2 = new ao4(xa9Var2, (byte) 1);
                    try {
                        co4Var.a = xa9Var2;
                        co4Var.b = ao4Var2;
                        co4Var.d = 1;
                        Object k = jn4Var.k(ao4Var2, co4Var);
                        Object obj2 = ey2.a;
                        if (k == obj2) {
                            return obj2;
                        }
                        xa9Var = xa9Var2;
                    } catch (j1 e2) {
                        xa9Var = xa9Var2;
                        e = e2;
                        ao4Var = ao4Var2;
                        if (e.a != ao4Var) {
                        }
                        return xa9Var.a;
                    }
                } else {
                    if (i != 1) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ao4Var = co4Var.b;
                    xa9Var = co4Var.a;
                    try {
                        k0f.b(obj);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != ao4Var) {
                            throw e;
                        }
                        return xa9Var.a;
                    }
                }
                return xa9Var.a;
            }
        }
        co4Var = new co4(jx2Var);
        Object obj3 = co4Var.c;
        i = co4Var.d;
        if (i != 0) {
        }
        return xa9Var.a;
    }
}
