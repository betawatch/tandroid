// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ewe {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(wp4 wp4Var, hz2 hz2Var) {
        nq4 nq4Var;
        int i;
        sv2 sv2Var;
        sg9 sg9Var;
        j1 e;
        mq4 mq4Var;
        Object obj;
        if (hz2Var instanceof nq4) {
            nq4Var = (nq4) hz2Var;
            int i2 = nq4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                nq4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = nq4Var.c;
                i = nq4Var.d;
                sv2Var = qpd.a;
                if (i != 0) {
                    f7f.b(obj2);
                    sg9 sg9Var2 = new sg9();
                    sg9Var2.a = sv2Var;
                    mq4 mq4Var2 = new mq4(sg9Var2, (byte) 0);
                    try {
                        nq4Var.a = sg9Var2;
                        nq4Var.b = mq4Var2;
                        nq4Var.d = 1;
                        Object i3 = wp4Var.i(mq4Var2, nq4Var);
                        Object obj3 = c03.a;
                        if (i3 == obj3) {
                            return obj3;
                        }
                        sg9Var = sg9Var2;
                    } catch (j1 e2) {
                        sg9Var = sg9Var2;
                        e = e2;
                        mq4Var = mq4Var2;
                        if (e.a != mq4Var) {
                            throw e;
                        }
                        obj = sg9Var.a;
                        if (obj == sv2Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mq4Var = nq4Var.b;
                    sg9Var = nq4Var.a;
                    try {
                        f7f.b(obj2);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != mq4Var) {
                        }
                        obj = sg9Var.a;
                        if (obj == sv2Var) {
                        }
                    }
                }
                obj = sg9Var.a;
                if (obj == sv2Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        nq4Var = new nq4(hz2Var);
        Object obj22 = nq4Var.c;
        i = nq4Var.d;
        sv2Var = qpd.a;
        if (i != 0) {
        }
        obj = sg9Var.a;
        if (obj == sv2Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(wp4 wp4Var, hz2 hz2Var) {
        oq4 oq4Var;
        int i;
        sg9 sg9Var;
        j1 e;
        mq4 mq4Var;
        if (hz2Var instanceof oq4) {
            oq4Var = (oq4) hz2Var;
            int i2 = oq4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                oq4Var.d = i2 - TLObject.FLAG_31;
                Object obj = oq4Var.c;
                i = oq4Var.d;
                if (i != 0) {
                    f7f.b(obj);
                    sg9 sg9Var2 = new sg9();
                    mq4 mq4Var2 = new mq4(sg9Var2, (byte) 1);
                    try {
                        oq4Var.a = sg9Var2;
                        oq4Var.b = mq4Var2;
                        oq4Var.d = 1;
                        Object i3 = wp4Var.i(mq4Var2, oq4Var);
                        Object obj2 = c03.a;
                        if (i3 == obj2) {
                            return obj2;
                        }
                        sg9Var = sg9Var2;
                    } catch (j1 e2) {
                        sg9Var = sg9Var2;
                        e = e2;
                        mq4Var = mq4Var2;
                        if (e.a != mq4Var) {
                        }
                        return sg9Var.a;
                    }
                } else {
                    if (i != 1) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mq4Var = oq4Var.b;
                    sg9Var = oq4Var.a;
                    try {
                        f7f.b(obj);
                    } catch (j1 e3) {
                        e = e3;
                        if (e.a != mq4Var) {
                            throw e;
                        }
                        return sg9Var.a;
                    }
                }
                return sg9Var.a;
            }
        }
        oq4Var = new oq4(hz2Var);
        Object obj3 = oq4Var.c;
        i = oq4Var.d;
        if (i != 0) {
        }
        return sg9Var.a;
    }
}
