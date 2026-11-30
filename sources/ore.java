// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class ore {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(on4 on4Var, lx2 lx2Var) {
        go4 go4Var;
        int i;
        sy5 sy5Var;
        ec9 ec9Var;
        j1 e;
        fo4 fo4Var;
        Object obj;
        if (lx2Var instanceof go4) {
            go4Var = (go4) lx2Var;
            int i2 = go4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                go4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = go4Var.c;
                i = go4Var.d;
                sy5Var = zkd.a;
                if (i != 0) {
                    e2f.b(obj2);
                    ec9 ec9Var2 = new ec9();
                    ec9Var2.a = sy5Var;
                    fo4 fo4Var2 = new fo4(ec9Var2, (byte) 0);
                    try {
                        go4Var.a = ec9Var2;
                        go4Var.b = fo4Var2;
                        go4Var.d = 1;
                        Object j = on4Var.j(fo4Var2, go4Var);
                        Object obj3 = gy2.a;
                        if (j == obj3) {
                            return obj3;
                        }
                        ec9Var = ec9Var2;
                    } catch (j1 e2) {
                        ec9Var = ec9Var2;
                        e = e2;
                        fo4Var = fo4Var2;
                        if (e.a != fo4Var) {
                            throw e;
                        }
                        obj = ec9Var.a;
                        if (obj == sy5Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fo4Var = go4Var.b;
                    ec9Var = go4Var.a;
                    try {
                        e2f.b(obj2);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != fo4Var) {
                        }
                        obj = ec9Var.a;
                        if (obj == sy5Var) {
                        }
                    }
                }
                obj = ec9Var.a;
                if (obj == sy5Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        go4Var = new go4(lx2Var);
        Object obj22 = go4Var.c;
        i = go4Var.d;
        sy5Var = zkd.a;
        if (i != 0) {
        }
        obj = ec9Var.a;
        if (obj == sy5Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(on4 on4Var, lx2 lx2Var) {
        ho4 ho4Var;
        int i;
        ec9 ec9Var;
        j1 e;
        fo4 fo4Var;
        if (lx2Var instanceof ho4) {
            ho4Var = (ho4) lx2Var;
            int i2 = ho4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ho4Var.d = i2 - TLObject.FLAG_31;
                Object obj = ho4Var.c;
                i = ho4Var.d;
                if (i != 0) {
                    e2f.b(obj);
                    ec9 ec9Var2 = new ec9();
                    fo4 fo4Var2 = new fo4(ec9Var2, (byte) 1);
                    try {
                        ho4Var.a = ec9Var2;
                        ho4Var.b = fo4Var2;
                        ho4Var.d = 1;
                        Object j = on4Var.j(fo4Var2, ho4Var);
                        Object obj2 = gy2.a;
                        if (j == obj2) {
                            return obj2;
                        }
                        ec9Var = ec9Var2;
                    } catch (j1 e2) {
                        ec9Var = ec9Var2;
                        e = e2;
                        fo4Var = fo4Var2;
                        if (e.a != fo4Var) {
                        }
                        return ec9Var.a;
                    }
                } else {
                    if (i != 1) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fo4Var = ho4Var.b;
                    ec9Var = ho4Var.a;
                    try {
                        e2f.b(obj);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != fo4Var) {
                            throw e;
                        }
                        return ec9Var.a;
                    }
                }
                return ec9Var.a;
            }
        }
        ho4Var = new ho4(lx2Var);
        Object obj3 = ho4Var.c;
        i = ho4Var.d;
        if (i != 0) {
        }
        return ec9Var.a;
    }
}
