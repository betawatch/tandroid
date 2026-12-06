// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class lve {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(qp4 qp4Var, cz2 cz2Var) {
        hq4 hq4Var;
        int i;
        xu5 xu5Var;
        of9 of9Var;
        j1 e;
        gq4 gq4Var;
        Object obj;
        if (cz2Var instanceof hq4) {
            hq4Var = (hq4) cz2Var;
            int i2 = hq4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                hq4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = hq4Var.c;
                i = hq4Var.d;
                xu5Var = xod.a;
                if (i != 0) {
                    i6f.b(obj2);
                    of9 of9Var2 = new of9();
                    of9Var2.a = xu5Var;
                    gq4 gq4Var2 = new gq4(of9Var2, (byte) 0);
                    try {
                        hq4Var.a = of9Var2;
                        hq4Var.b = gq4Var2;
                        hq4Var.d = 1;
                        Object j = qp4Var.j(gq4Var2, hq4Var);
                        Object obj3 = xz2.a;
                        if (j == obj3) {
                            return obj3;
                        }
                        of9Var = of9Var2;
                    } catch (j1 e2) {
                        of9Var = of9Var2;
                        e = e2;
                        gq4Var = gq4Var2;
                        if (e.a != gq4Var) {
                            throw e;
                        }
                        obj = of9Var.a;
                        if (obj == xu5Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gq4Var = hq4Var.b;
                    of9Var = hq4Var.a;
                    try {
                        i6f.b(obj2);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != gq4Var) {
                        }
                        obj = of9Var.a;
                        if (obj == xu5Var) {
                        }
                    }
                }
                obj = of9Var.a;
                if (obj == xu5Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        hq4Var = new hq4(cz2Var);
        Object obj22 = hq4Var.c;
        i = hq4Var.d;
        xu5Var = xod.a;
        if (i != 0) {
        }
        obj = of9Var.a;
        if (obj == xu5Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(qp4 qp4Var, cz2 cz2Var) {
        iq4 iq4Var;
        int i;
        of9 of9Var;
        j1 e;
        gq4 gq4Var;
        if (cz2Var instanceof iq4) {
            iq4Var = (iq4) cz2Var;
            int i2 = iq4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                iq4Var.d = i2 - TLObject.FLAG_31;
                Object obj = iq4Var.c;
                i = iq4Var.d;
                if (i != 0) {
                    i6f.b(obj);
                    of9 of9Var2 = new of9();
                    gq4 gq4Var2 = new gq4(of9Var2, (byte) 1);
                    try {
                        iq4Var.a = of9Var2;
                        iq4Var.b = gq4Var2;
                        iq4Var.d = 1;
                        Object j = qp4Var.j(gq4Var2, iq4Var);
                        Object obj2 = xz2.a;
                        if (j == obj2) {
                            return obj2;
                        }
                        of9Var = of9Var2;
                    } catch (j1 e2) {
                        of9Var = of9Var2;
                        e = e2;
                        gq4Var = gq4Var2;
                        if (e.a != gq4Var) {
                        }
                        return of9Var.a;
                    }
                } else {
                    if (i != 1) {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gq4Var = iq4Var.b;
                    of9Var = iq4Var.a;
                    try {
                        i6f.b(obj);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != gq4Var) {
                            throw e;
                        }
                        return of9Var.a;
                    }
                }
                return of9Var.a;
            }
        }
        iq4Var = new iq4(cz2Var);
        Object obj3 = iq4Var.c;
        i = iq4Var.d;
        if (i != 0) {
        }
        return of9Var.a;
    }
}
