// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class gaf {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(gv4 gv4Var, w13 w13Var) {
        wv4 wv4Var;
        int i;
        a36 a36Var;
        fp9 fp9Var;
        i1 e;
        vv4 vv4Var;
        Object obj;
        if (w13Var instanceof wv4) {
            wv4Var = (wv4) w13Var;
            int i2 = wv4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                wv4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = wv4Var.c;
                i = wv4Var.d;
                a36Var = g3e.a;
                if (i != 0) {
                    blf.b(obj2);
                    fp9 fp9Var2 = new fp9();
                    fp9Var2.a = a36Var;
                    vv4 vv4Var2 = new vv4(fp9Var2, (byte) 0);
                    try {
                        wv4Var.a = fp9Var2;
                        wv4Var.b = vv4Var2;
                        wv4Var.d = 1;
                        Object e2 = gv4Var.e(vv4Var2, wv4Var);
                        Object obj3 = r23.a;
                        if (e2 == obj3) {
                            return obj3;
                        }
                        fp9Var = fp9Var2;
                    } catch (i1 e3) {
                        fp9Var = fp9Var2;
                        e = e3;
                        vv4Var = vv4Var2;
                        if (e.a != vv4Var) {
                        }
                        obj = fp9Var.a;
                        if (obj == a36Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    vv4Var = wv4Var.b;
                    fp9Var = wv4Var.a;
                    try {
                        blf.b(obj2);
                    } catch (i1 e4) {
                        e = e4;
                        if (e.a != vv4Var) {
                            throw e;
                        }
                        obj = fp9Var.a;
                        if (obj == a36Var) {
                        }
                    }
                }
                obj = fp9Var.a;
                if (obj == a36Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        wv4Var = new wv4(w13Var);
        Object obj22 = wv4Var.c;
        i = wv4Var.d;
        a36Var = g3e.a;
        if (i != 0) {
        }
        obj = fp9Var.a;
        if (obj == a36Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(gv4 gv4Var, w13 w13Var) {
        xv4 xv4Var;
        int i;
        fp9 fp9Var;
        i1 e;
        vv4 vv4Var;
        if (w13Var instanceof xv4) {
            xv4Var = (xv4) w13Var;
            int i2 = xv4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                xv4Var.d = i2 - TLObject.FLAG_31;
                Object obj = xv4Var.c;
                i = xv4Var.d;
                if (i != 0) {
                    blf.b(obj);
                    fp9 fp9Var2 = new fp9();
                    vv4 vv4Var2 = new vv4(fp9Var2, (byte) 1);
                    try {
                        xv4Var.a = fp9Var2;
                        xv4Var.b = vv4Var2;
                        xv4Var.d = 1;
                        Object e2 = gv4Var.e(vv4Var2, xv4Var);
                        Object obj2 = r23.a;
                        if (e2 == obj2) {
                            return obj2;
                        }
                        fp9Var = fp9Var2;
                    } catch (i1 e3) {
                        fp9Var = fp9Var2;
                        e = e3;
                        vv4Var = vv4Var2;
                        if (e.a != vv4Var) {
                        }
                        return fp9Var.a;
                    }
                } else {
                    if (i != 1) {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    vv4Var = xv4Var.b;
                    fp9Var = xv4Var.a;
                    try {
                        blf.b(obj);
                    } catch (i1 e4) {
                        e = e4;
                        if (e.a != vv4Var) {
                            throw e;
                        }
                        return fp9Var.a;
                    }
                }
                return fp9Var.a;
            }
        }
        xv4Var = new xv4(w13Var);
        Object obj3 = xv4Var.c;
        i = xv4Var.d;
        if (i != 0) {
        }
        return fp9Var.a;
    }
}
