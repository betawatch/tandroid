// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class cqe {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(pn4 pn4Var, gy2 gy2Var) {
        go4 go4Var;
        int i;
        ky5 ky5Var;
        hb9 hb9Var;
        j1 e;
        fo4 fo4Var;
        Object obj;
        if (gy2Var instanceof go4) {
            go4Var = (go4) gy2Var;
            int i2 = go4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                go4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = go4Var.c;
                i = go4Var.d;
                ky5Var = djd.c;
                if (i != 0) {
                    w0f.b(obj2);
                    hb9 hb9Var2 = new hb9();
                    hb9Var2.a = ky5Var;
                    fo4 fo4Var2 = new fo4(hb9Var2, (byte) 0);
                    try {
                        go4Var.a = hb9Var2;
                        go4Var.b = fo4Var2;
                        go4Var.d = 1;
                        Object j = pn4Var.j(fo4Var2, go4Var);
                        Object obj3 = bz2.a;
                        if (j == obj3) {
                            return obj3;
                        }
                        hb9Var = hb9Var2;
                    } catch (j1 e2) {
                        hb9Var = hb9Var2;
                        e = e2;
                        fo4Var = fo4Var2;
                        if (e.a != fo4Var) {
                            throw e;
                        }
                        obj = hb9Var.a;
                        if (obj == ky5Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fo4Var = go4Var.b;
                    hb9Var = go4Var.a;
                    try {
                        w0f.b(obj2);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != fo4Var) {
                        }
                        obj = hb9Var.a;
                        if (obj == ky5Var) {
                        }
                    }
                }
                obj = hb9Var.a;
                if (obj == ky5Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        go4Var = new go4(gy2Var);
        Object obj22 = go4Var.c;
        i = go4Var.d;
        ky5Var = djd.c;
        if (i != 0) {
        }
        obj = hb9Var.a;
        if (obj == ky5Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(pn4 pn4Var, gy2 gy2Var) {
        ho4 ho4Var;
        int i;
        hb9 hb9Var;
        j1 e;
        fo4 fo4Var;
        if (gy2Var instanceof ho4) {
            ho4Var = (ho4) gy2Var;
            int i2 = ho4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ho4Var.d = i2 - TLObject.FLAG_31;
                Object obj = ho4Var.c;
                i = ho4Var.d;
                if (i != 0) {
                    w0f.b(obj);
                    hb9 hb9Var2 = new hb9();
                    fo4 fo4Var2 = new fo4(hb9Var2, (byte) 1);
                    try {
                        ho4Var.a = hb9Var2;
                        ho4Var.b = fo4Var2;
                        ho4Var.d = 1;
                        Object j = pn4Var.j(fo4Var2, ho4Var);
                        Object obj2 = bz2.a;
                        if (j == obj2) {
                            return obj2;
                        }
                        hb9Var = hb9Var2;
                    } catch (j1 e2) {
                        hb9Var = hb9Var2;
                        e = e2;
                        fo4Var = fo4Var2;
                        if (e.a != fo4Var) {
                        }
                        return hb9Var.a;
                    }
                } else {
                    if (i != 1) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fo4Var = ho4Var.b;
                    hb9Var = ho4Var.a;
                    try {
                        w0f.b(obj);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != fo4Var) {
                            throw e;
                        }
                        return hb9Var.a;
                    }
                }
                return hb9Var.a;
            }
        }
        ho4Var = new ho4(gy2Var);
        Object obj3 = ho4Var.c;
        i = ho4Var.d;
        if (i != 0) {
        }
        return hb9Var.a;
    }
}
