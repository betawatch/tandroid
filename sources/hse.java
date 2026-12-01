// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class hse {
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
    public static final Object a(no4 no4Var, kt8 kt8Var, boolean z, ey2 ey2Var) {
        oo4 oo4Var;
        int i;
        k11 k11Var;
        k11 k11Var2;
        no4 no4Var2;
        try {
            if (ey2Var instanceof oo4) {
                oo4Var = (oo4) ey2Var;
                int i2 = oo4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    oo4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = oo4Var.e;
                    i = oo4Var.f;
                    zy2 zy2Var = zy2.a;
                    if (i != 0) {
                        l3f.b(obj);
                        if (no4Var instanceof kwb) {
                            throw ((kwb) no4Var).a;
                        }
                        l11 l11Var = kt8Var.e;
                        l11Var.getClass();
                        k11Var = new k11(l11Var);
                        oo4Var.a = no4Var;
                        oo4Var.b = kt8Var;
                        oo4Var.c = k11Var;
                        oo4Var.d = z;
                        oo4Var.f = 1;
                        obj = k11Var.b(oo4Var);
                        if (obj != zy2Var) {
                        }
                        return zy2Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = oo4Var.d;
                        k11Var2 = oo4Var.c;
                        kt8Var = oo4Var.b;
                        no4Var2 = oo4Var.a;
                        l3f.b(obj);
                        no4 no4Var3 = no4Var2;
                        k11Var = k11Var2;
                        no4Var = no4Var3;
                        oo4Var.a = no4Var;
                        oo4Var.b = kt8Var;
                        oo4Var.c = k11Var;
                        oo4Var.d = z;
                        oo4Var.f = 1;
                        obj = k11Var.b(oo4Var);
                        if (obj != zy2Var) {
                            k11 k11Var3 = k11Var;
                            no4Var2 = no4Var;
                            k11Var2 = k11Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    kt8Var.cancel(null);
                                }
                                return jec.a;
                            }
                            Object obj2 = k11Var2.a;
                            yd3 yd3Var = n11.p;
                            if (obj2 == yd3Var) {
                                throw new IllegalStateException("`hasNext()` has not been invoked");
                            }
                            k11Var2.a = yd3Var;
                            if (obj2 == n11.l) {
                                Throwable l = k11Var2.c.l();
                                int i3 = jva.a;
                                throw l;
                            }
                            oo4Var.a = no4Var2;
                            oo4Var.b = kt8Var;
                            oo4Var.c = k11Var2;
                            oo4Var.d = z;
                            oo4Var.f = 2;
                        }
                        return zy2Var;
                    }
                    z = oo4Var.d;
                    k11Var2 = oo4Var.c;
                    kt8Var = oo4Var.b;
                    no4Var2 = oo4Var.a;
                    l3f.b(obj);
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
                    kt8Var.cancel(cancellationException);
                }
                throw th2;
            }
        }
        oo4Var = new oo4(ey2Var);
        Object obj3 = oo4Var.e;
        i = oo4Var.f;
        zy2 zy2Var2 = zy2.a;
    }
}
