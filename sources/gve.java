// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class gve {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(op4 op4Var, xy2 xy2Var) {
        fq4 fq4Var;
        int i;
        ct8 ct8Var;
        ef9 ef9Var;
        j1 e;
        eq4 eq4Var;
        Object obj;
        if (xy2Var instanceof fq4) {
            fq4Var = (fq4) xy2Var;
            int i2 = fq4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                fq4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = fq4Var.c;
                i = fq4Var.d;
                ct8Var = sod.a;
                if (i != 0) {
                    e6f.b(obj2);
                    ef9 ef9Var2 = new ef9();
                    ef9Var2.a = ct8Var;
                    eq4 eq4Var2 = new eq4(ef9Var2, (byte) 0);
                    try {
                        fq4Var.a = ef9Var2;
                        fq4Var.b = eq4Var2;
                        fq4Var.d = 1;
                        Object k = op4Var.k(eq4Var2, fq4Var);
                        Object obj3 = sz2.a;
                        if (k == obj3) {
                            return obj3;
                        }
                        ef9Var = ef9Var2;
                    } catch (j1 e2) {
                        ef9Var = ef9Var2;
                        e = e2;
                        eq4Var = eq4Var2;
                        if (e.a != eq4Var) {
                            throw e;
                        }
                        obj = ef9Var.a;
                        if (obj == ct8Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    eq4Var = fq4Var.b;
                    ef9Var = fq4Var.a;
                    try {
                        e6f.b(obj2);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != eq4Var) {
                        }
                        obj = ef9Var.a;
                        if (obj == ct8Var) {
                        }
                    }
                }
                obj = ef9Var.a;
                if (obj == ct8Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        fq4Var = new fq4(xy2Var);
        Object obj22 = fq4Var.c;
        i = fq4Var.d;
        ct8Var = sod.a;
        if (i != 0) {
        }
        obj = ef9Var.a;
        if (obj == ct8Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(op4 op4Var, xy2 xy2Var) {
        gq4 gq4Var;
        int i;
        ef9 ef9Var;
        j1 e;
        eq4 eq4Var;
        if (xy2Var instanceof gq4) {
            gq4Var = (gq4) xy2Var;
            int i2 = gq4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                gq4Var.d = i2 - TLObject.FLAG_31;
                Object obj = gq4Var.c;
                i = gq4Var.d;
                if (i != 0) {
                    e6f.b(obj);
                    ef9 ef9Var2 = new ef9();
                    eq4 eq4Var2 = new eq4(ef9Var2, (byte) 1);
                    try {
                        gq4Var.a = ef9Var2;
                        gq4Var.b = eq4Var2;
                        gq4Var.d = 1;
                        Object k = op4Var.k(eq4Var2, gq4Var);
                        Object obj2 = sz2.a;
                        if (k == obj2) {
                            return obj2;
                        }
                        ef9Var = ef9Var2;
                    } catch (j1 e2) {
                        ef9Var = ef9Var2;
                        e = e2;
                        eq4Var = eq4Var2;
                        if (e.a != eq4Var) {
                        }
                        return ef9Var.a;
                    }
                } else {
                    if (i != 1) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    eq4Var = gq4Var.b;
                    ef9Var = gq4Var.a;
                    try {
                        e6f.b(obj);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != eq4Var) {
                            throw e;
                        }
                        return ef9Var.a;
                    }
                }
                return ef9Var.a;
            }
        }
        gq4Var = new gq4(xy2Var);
        Object obj3 = gq4Var.c;
        i = gq4Var.d;
        if (i != 0) {
        }
        return ef9Var.a;
    }
}
