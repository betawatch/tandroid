// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class b9f {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(du4 du4Var, w03 w03Var) {
        uu4 uu4Var;
        int i;
        cv3 cv3Var;
        mo9 mo9Var;
        i1 e;
        tu4 tu4Var;
        Object obj;
        if (w03Var instanceof uu4) {
            uu4Var = (uu4) w03Var;
            int i2 = uu4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                uu4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = uu4Var.c;
                i = uu4Var.d;
                cv3Var = x1e.a;
                if (i != 0) {
                    wjf.b(obj2);
                    mo9 mo9Var2 = new mo9();
                    mo9Var2.a = cv3Var;
                    tu4 tu4Var2 = new tu4(mo9Var2, (byte) 0);
                    try {
                        uu4Var.a = mo9Var2;
                        uu4Var.b = tu4Var2;
                        uu4Var.d = 1;
                        Object d = du4Var.d(tu4Var2, uu4Var);
                        Object obj3 = r13.a;
                        if (d == obj3) {
                            return obj3;
                        }
                        mo9Var = mo9Var2;
                    } catch (i1 e2) {
                        mo9Var = mo9Var2;
                        e = e2;
                        tu4Var = tu4Var2;
                        if (e.a != tu4Var) {
                        }
                        obj = mo9Var.a;
                        if (obj == cv3Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tu4Var = uu4Var.b;
                    mo9Var = uu4Var.a;
                    try {
                        wjf.b(obj2);
                    } catch (i1 e3) {
                        e = e3;
                        if (e.a != tu4Var) {
                            throw e;
                        }
                        obj = mo9Var.a;
                        if (obj == cv3Var) {
                        }
                    }
                }
                obj = mo9Var.a;
                if (obj == cv3Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        uu4Var = new uu4(w03Var);
        Object obj22 = uu4Var.c;
        i = uu4Var.d;
        cv3Var = x1e.a;
        if (i != 0) {
        }
        obj = mo9Var.a;
        if (obj == cv3Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(du4 du4Var, w03 w03Var) {
        vu4 vu4Var;
        int i;
        mo9 mo9Var;
        i1 e;
        tu4 tu4Var;
        if (w03Var instanceof vu4) {
            vu4Var = (vu4) w03Var;
            int i2 = vu4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                vu4Var.d = i2 - TLObject.FLAG_31;
                Object obj = vu4Var.c;
                i = vu4Var.d;
                if (i != 0) {
                    wjf.b(obj);
                    mo9 mo9Var2 = new mo9();
                    tu4 tu4Var2 = new tu4(mo9Var2, (byte) 1);
                    try {
                        vu4Var.a = mo9Var2;
                        vu4Var.b = tu4Var2;
                        vu4Var.d = 1;
                        Object d = du4Var.d(tu4Var2, vu4Var);
                        Object obj2 = r13.a;
                        if (d == obj2) {
                            return obj2;
                        }
                        mo9Var = mo9Var2;
                    } catch (i1 e2) {
                        mo9Var = mo9Var2;
                        e = e2;
                        tu4Var = tu4Var2;
                        if (e.a != tu4Var) {
                        }
                        return mo9Var.a;
                    }
                } else {
                    if (i != 1) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tu4Var = vu4Var.b;
                    mo9Var = vu4Var.a;
                    try {
                        wjf.b(obj);
                    } catch (i1 e3) {
                        e = e3;
                        if (e.a != tu4Var) {
                            throw e;
                        }
                        return mo9Var.a;
                    }
                }
                return mo9Var.a;
            }
        }
        vu4Var = new vu4(w03Var);
        Object obj3 = vu4Var.c;
        i = vu4Var.d;
        if (i != 0) {
        }
        return mo9Var.a;
    }
}
