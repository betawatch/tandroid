// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class lph {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(fr4 fr4Var, xy2 xy2Var) {
        vr4 vr4Var;
        int i;
        mv2 mv2Var;
        mi9 mi9Var;
        i1 e;
        ur4 ur4Var;
        Object obj;
        if (xy2Var instanceof vr4) {
            vr4Var = (vr4) xy2Var;
            int i2 = vr4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                vr4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = vr4Var.c;
                i = vr4Var.d;
                mv2Var = yhg.a;
                if (i != 0) {
                    wzh.b(obj2);
                    mi9 mi9Var2 = new mi9();
                    mi9Var2.a = mv2Var;
                    ur4 ur4Var2 = new ur4(mi9Var2, (byte) 0);
                    try {
                        vr4Var.a = mi9Var2;
                        vr4Var.b = ur4Var2;
                        vr4Var.d = 1;
                        Object f = fr4Var.f(ur4Var2, vr4Var);
                        Object obj3 = sz2.a;
                        if (f == obj3) {
                            return obj3;
                        }
                        mi9Var = mi9Var2;
                    } catch (i1 e2) {
                        mi9Var = mi9Var2;
                        e = e2;
                        ur4Var = ur4Var2;
                        if (e.a != ur4Var) {
                        }
                        obj = mi9Var.a;
                        if (obj == mv2Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ur4Var = vr4Var.b;
                    mi9Var = vr4Var.a;
                    try {
                        wzh.b(obj2);
                    } catch (i1 e3) {
                        e = e3;
                        if (e.a != ur4Var) {
                            throw e;
                        }
                        obj = mi9Var.a;
                        if (obj == mv2Var) {
                        }
                    }
                }
                obj = mi9Var.a;
                if (obj == mv2Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        vr4Var = new vr4(xy2Var);
        Object obj22 = vr4Var.c;
        i = vr4Var.d;
        mv2Var = yhg.a;
        if (i != 0) {
        }
        obj = mi9Var.a;
        if (obj == mv2Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(fr4 fr4Var, xy2 xy2Var) {
        wr4 wr4Var;
        int i;
        mi9 mi9Var;
        i1 e;
        ur4 ur4Var;
        if (xy2Var instanceof wr4) {
            wr4Var = (wr4) xy2Var;
            int i2 = wr4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                wr4Var.d = i2 - TLObject.FLAG_31;
                Object obj = wr4Var.c;
                i = wr4Var.d;
                if (i != 0) {
                    wzh.b(obj);
                    mi9 mi9Var2 = new mi9();
                    ur4 ur4Var2 = new ur4(mi9Var2, (byte) 1);
                    try {
                        wr4Var.a = mi9Var2;
                        wr4Var.b = ur4Var2;
                        wr4Var.d = 1;
                        Object f = fr4Var.f(ur4Var2, wr4Var);
                        Object obj2 = sz2.a;
                        if (f == obj2) {
                            return obj2;
                        }
                        mi9Var = mi9Var2;
                    } catch (i1 e2) {
                        mi9Var = mi9Var2;
                        e = e2;
                        ur4Var = ur4Var2;
                        if (e.a != ur4Var) {
                        }
                        return mi9Var.a;
                    }
                } else {
                    if (i != 1) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ur4Var = wr4Var.b;
                    mi9Var = wr4Var.a;
                    try {
                        wzh.b(obj);
                    } catch (i1 e3) {
                        e = e3;
                        if (e.a != ur4Var) {
                            throw e;
                        }
                        return mi9Var.a;
                    }
                }
                return mi9Var.a;
            }
        }
        wr4Var = new wr4(xy2Var);
        Object obj3 = wr4Var.c;
        i = wr4Var.d;
        if (i != 0) {
        }
        return mi9Var.a;
    }
}
