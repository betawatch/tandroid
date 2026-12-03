// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class gte {
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008b, code lost:
    
        if (r1.c(r11, r0) == r5) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0071 A[Catch: all -> 0x00ab, TryCatch #0 {all -> 0x00ab, blocks: (B:12:0x002f, B:14:0x0056, B:17:0x0069, B:19:0x0071, B:21:0x0077, B:23:0x007d, B:25:0x0092, B:26:0x009a, B:28:0x009b, B:29:0x00a2, B:38:0x0041, B:41:0x004c), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x008b -> B:13:0x008e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(hp4 hp4Var, bu8 bu8Var, boolean z, yy2 yy2Var) {
        ip4 ip4Var;
        int i;
        x11 x11Var;
        x11 x11Var2;
        hp4 hp4Var2;
        try {
            if (yy2Var instanceof ip4) {
                ip4Var = (ip4) yy2Var;
                int i2 = ip4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    ip4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = ip4Var.e;
                    i = ip4Var.f;
                    tz2 tz2Var = tz2.a;
                    if (i != 0) {
                        j4f.b(obj);
                        if (hp4Var instanceof exb) {
                            throw ((exb) hp4Var).a;
                        }
                        y11 y11Var = bu8Var.e;
                        y11Var.getClass();
                        x11Var = new x11(y11Var);
                        ip4Var.a = hp4Var;
                        ip4Var.b = bu8Var;
                        ip4Var.c = x11Var;
                        ip4Var.d = z;
                        ip4Var.f = 1;
                        obj = x11Var.b(ip4Var);
                        if (obj != tz2Var) {
                        }
                        return tz2Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = ip4Var.d;
                        x11Var2 = ip4Var.c;
                        bu8Var = ip4Var.b;
                        hp4Var2 = ip4Var.a;
                        j4f.b(obj);
                        hp4 hp4Var3 = hp4Var2;
                        x11Var = x11Var2;
                        hp4Var = hp4Var3;
                        ip4Var.a = hp4Var;
                        ip4Var.b = bu8Var;
                        ip4Var.c = x11Var;
                        ip4Var.d = z;
                        ip4Var.f = 1;
                        obj = x11Var.b(ip4Var);
                        if (obj != tz2Var) {
                            x11 x11Var3 = x11Var;
                            hp4Var2 = hp4Var;
                            x11Var2 = x11Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    bu8Var.cancel(null);
                                }
                                return gfc.a;
                            }
                            Object obj2 = x11Var2.a;
                            ju5 ju5Var = a21.p;
                            if (obj2 == ju5Var) {
                                throw new IllegalStateException("`hasNext()` has not been invoked");
                            }
                            x11Var2.a = ju5Var;
                            if (obj2 == a21.l) {
                                Throwable l = x11Var2.c.l();
                                int i3 = dwa.a;
                                throw l;
                            }
                            ip4Var.a = hp4Var2;
                            ip4Var.b = bu8Var;
                            ip4Var.c = x11Var2;
                            ip4Var.d = z;
                            ip4Var.f = 2;
                        }
                        return tz2Var;
                    }
                    z = ip4Var.d;
                    x11Var2 = ip4Var.c;
                    bu8Var = ip4Var.b;
                    hp4Var2 = ip4Var.a;
                    j4f.b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (i != 0) {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (z) {
                    CancellationException cancellationException = th instanceof CancellationException ? th : null;
                    if (cancellationException == null) {
                        cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                        cancellationException.initCause(th);
                    }
                    bu8Var.cancel(cancellationException);
                }
                throw th2;
            }
        }
        ip4Var = new ip4(yy2Var);
        Object obj3 = ip4Var.e;
        i = ip4Var.f;
        tz2 tz2Var2 = tz2.a;
    }
}
