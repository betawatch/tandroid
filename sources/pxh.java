// default package

import java.util.NoSuchElementException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class pxh {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(to4 to4Var, ix2 ix2Var) {
        jp4 jp4Var;
        int i;
        xt2 xt2Var;
        cd9 cd9Var;
        i1 e;
        ip4 ip4Var;
        Object obj;
        if (ix2Var instanceof jp4) {
            jp4Var = (jp4) ix2Var;
            int i2 = jp4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                jp4Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = jp4Var.c;
                i = jp4Var.d;
                xt2Var = opg.a;
                if (i != 0) {
                    x7i.b(obj2);
                    cd9 cd9Var2 = new cd9();
                    cd9Var2.a = xt2Var;
                    ip4 ip4Var2 = new ip4(cd9Var2, (byte) 0);
                    try {
                        jp4Var.a = cd9Var2;
                        jp4Var.b = ip4Var2;
                        jp4Var.d = 1;
                        Object o = to4Var.o(ip4Var2, jp4Var);
                        Object obj3 = dy2.a;
                        if (o == obj3) {
                            return obj3;
                        }
                        cd9Var = cd9Var2;
                    } catch (i1 e2) {
                        cd9Var = cd9Var2;
                        e = e2;
                        ip4Var = ip4Var2;
                        if (e.a != ip4Var) {
                        }
                        obj = cd9Var.a;
                        if (obj == xt2Var) {
                        }
                    }
                } else {
                    if (i != 1) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ip4Var = jp4Var.b;
                    cd9Var = jp4Var.a;
                    try {
                        x7i.b(obj2);
                    } catch (i1 e3) {
                        e = e3;
                        if (e.a != ip4Var) {
                            throw e;
                        }
                        obj = cd9Var.a;
                        if (obj == xt2Var) {
                        }
                    }
                }
                obj = cd9Var.a;
                if (obj == xt2Var) {
                    return obj;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        jp4Var = new jp4(ix2Var);
        Object obj22 = jp4Var.c;
        i = jp4Var.d;
        xt2Var = opg.a;
        if (i != 0) {
        }
        obj = cd9Var.a;
        if (obj == xt2Var) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(to4 to4Var, ix2 ix2Var) {
        kp4 kp4Var;
        int i;
        cd9 cd9Var;
        i1 e;
        ip4 ip4Var;
        if (ix2Var instanceof kp4) {
            kp4Var = (kp4) ix2Var;
            int i2 = kp4Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                kp4Var.d = i2 - TLObject.FLAG_31;
                Object obj = kp4Var.c;
                i = kp4Var.d;
                if (i != 0) {
                    x7i.b(obj);
                    cd9 cd9Var2 = new cd9();
                    ip4 ip4Var2 = new ip4(cd9Var2, (byte) 1);
                    try {
                        kp4Var.a = cd9Var2;
                        kp4Var.b = ip4Var2;
                        kp4Var.d = 1;
                        Object o = to4Var.o(ip4Var2, kp4Var);
                        Object obj2 = dy2.a;
                        if (o == obj2) {
                            return obj2;
                        }
                        cd9Var = cd9Var2;
                    } catch (i1 e2) {
                        cd9Var = cd9Var2;
                        e = e2;
                        ip4Var = ip4Var2;
                        if (e.a != ip4Var) {
                        }
                        return cd9Var.a;
                    }
                } else {
                    if (i != 1) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ip4Var = kp4Var.b;
                    cd9Var = kp4Var.a;
                    try {
                        x7i.b(obj);
                    } catch (i1 e3) {
                        e = e3;
                        if (e.a != ip4Var) {
                            throw e;
                        }
                        return cd9Var.a;
                    }
                }
                return cd9Var.a;
            }
        }
        kp4Var = new kp4(ix2Var);
        Object obj3 = kp4Var.c;
        i = kp4Var.d;
        if (i != 0) {
        }
        return cd9Var.a;
    }
}
