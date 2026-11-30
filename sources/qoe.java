// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class qoe {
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
    public static final Object a(kn4 kn4Var, yq8 yq8Var, boolean z, jx2 jx2Var) {
        ln4 ln4Var;
        int i;
        z01 z01Var;
        z01 z01Var2;
        kn4 kn4Var2;
        try {
            if (jx2Var instanceof ln4) {
                ln4Var = (ln4) jx2Var;
                int i2 = ln4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    ln4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = ln4Var.e;
                    i = ln4Var.f;
                    ey2 ey2Var = ey2.a;
                    if (i != 0) {
                        k0f.b(obj);
                        if (kn4Var instanceof ytb) {
                            throw ((ytb) kn4Var).a;
                        }
                        a11 a11Var = yq8Var.e;
                        a11Var.getClass();
                        z01Var = new z01(a11Var);
                        ln4Var.a = kn4Var;
                        ln4Var.b = yq8Var;
                        ln4Var.c = z01Var;
                        ln4Var.d = z;
                        ln4Var.f = 1;
                        obj = z01Var.b(ln4Var);
                        if (obj != ey2Var) {
                        }
                        return ey2Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = ln4Var.d;
                        z01Var2 = ln4Var.c;
                        yq8Var = ln4Var.b;
                        kn4Var2 = ln4Var.a;
                        k0f.b(obj);
                        kn4 kn4Var3 = kn4Var2;
                        z01Var = z01Var2;
                        kn4Var = kn4Var3;
                        ln4Var.a = kn4Var;
                        ln4Var.b = yq8Var;
                        ln4Var.c = z01Var;
                        ln4Var.d = z;
                        ln4Var.f = 1;
                        obj = z01Var.b(ln4Var);
                        if (obj != ey2Var) {
                            z01 z01Var3 = z01Var;
                            kn4Var2 = kn4Var;
                            z01Var2 = z01Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    yq8Var.cancel(null);
                                }
                                return xbc.a;
                            }
                            Object obj2 = z01Var2.a;
                            px5 px5Var = c11.p;
                            if (obj2 == px5Var) {
                                throw new IllegalStateException("`hasNext()` has not been invoked");
                            }
                            z01Var2.a = px5Var;
                            if (obj2 == c11.l) {
                                Throwable l = z01Var2.c.l();
                                int i3 = xsa.a;
                                throw l;
                            }
                            ln4Var.a = kn4Var2;
                            ln4Var.b = yq8Var;
                            ln4Var.c = z01Var2;
                            ln4Var.d = z;
                            ln4Var.f = 2;
                        }
                        return ey2Var;
                    }
                    z = ln4Var.d;
                    z01Var2 = ln4Var.c;
                    yq8Var = ln4Var.b;
                    kn4Var2 = ln4Var.a;
                    k0f.b(obj);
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
                    yq8Var.cancel(cancellationException);
                }
                throw th2;
            }
        }
        ln4Var = new ln4(jx2Var);
        Object obj3 = ln4Var.e;
        i = ln4Var.f;
        ey2 ey2Var2 = ey2.a;
    }
}
