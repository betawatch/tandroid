// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class slh {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(er4 er4Var, vy2 vy2Var) {
        ur4 ur4Var;
        int i;
        lv2 lv2Var;
        ug9 ug9Var;
        i1 e;
        tr4 tr4Var;
        Object obj;
        if (vy2Var instanceof ur4) {
            ur4Var = (ur4) vy2Var;
            int i2 = ur4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ur4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = ur4Var.c;
                i = ur4Var.d;
                lv2Var = feg.a;
                if (i != 0) {
                    gwh.b(obj2);
                    ug9 ug9Var2 = new ug9();
                    ug9Var2.a = lv2Var;
                    tr4 tr4Var2 = new tr4(ug9Var2, (byte) 0);
                    try {
                        ur4Var.a = ug9Var2;
                        ur4Var.b = tr4Var2;
                        ur4Var.d = 1;
                        Object f = er4Var.f(tr4Var2, ur4Var);
                        Object obj3 = qz2.a;
                        if (f == obj3) {
                            return obj3;
                        }
                        ug9Var = ug9Var2;
                    } catch (i1 e2) {
                        ug9Var = ug9Var2;
                        e = e2;
                        tr4Var = tr4Var2;
                        if (e.a != tr4Var) {
                        }
                        obj = ug9Var.a;
                        if (obj == lv2Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tr4Var = ur4Var.b;
                    ug9Var = ur4Var.a;
                    try {
                        gwh.b(obj2);
                    } catch (i1 e3) {
                        e = e3;
                        if (e.a != tr4Var) {
                            throw e;
                        }
                        obj = ug9Var.a;
                        if (obj == lv2Var) {
                        }
                    }
                }
                obj = ug9Var.a;
                if (obj == lv2Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        ur4Var = new ur4(vy2Var);
        Object obj22 = ur4Var.c;
        i = ur4Var.d;
        lv2Var = feg.a;
        if (i != 0) {
        }
        obj = ug9Var.a;
        if (obj == lv2Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(er4 er4Var, vy2 vy2Var) {
        vr4 vr4Var;
        int i;
        ug9 ug9Var;
        i1 e;
        tr4 tr4Var;
        if (vy2Var instanceof vr4) {
            vr4Var = (vr4) vy2Var;
            int i2 = vr4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                vr4Var.d = i2 - TLObject.FLAG_31;
                Object obj = vr4Var.c;
                i = vr4Var.d;
                if (i != 0) {
                    gwh.b(obj);
                    ug9 ug9Var2 = new ug9();
                    tr4 tr4Var2 = new tr4(ug9Var2, (byte) 1);
                    try {
                        vr4Var.a = ug9Var2;
                        vr4Var.b = tr4Var2;
                        vr4Var.d = 1;
                        Object f = er4Var.f(tr4Var2, vr4Var);
                        Object obj2 = qz2.a;
                        if (f == obj2) {
                            return obj2;
                        }
                        ug9Var = ug9Var2;
                    } catch (i1 e2) {
                        ug9Var = ug9Var2;
                        e = e2;
                        tr4Var = tr4Var2;
                        if (e.a != tr4Var) {
                        }
                        return ug9Var.a;
                    }
                } else {
                    if (i != 1) {
                        vce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tr4Var = vr4Var.b;
                    ug9Var = vr4Var.a;
                    try {
                        gwh.b(obj);
                    } catch (i1 e3) {
                        e = e3;
                        if (e.a != tr4Var) {
                            throw e;
                        }
                        return ug9Var.a;
                    }
                }
                return ug9Var.a;
            }
        }
        vr4Var = new vr4(vy2Var);
        Object obj3 = vr4Var.c;
        i = vr4Var.d;
        if (i != 0) {
        }
        return ug9Var.a;
    }
}
