// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class sxe {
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
    public static final Object a(kq4 kq4Var, nx8 nx8Var, boolean z, rz2 rz2Var) {
        lq4 lq4Var;
        int i;
        h21 h21Var;
        h21 h21Var2;
        kq4 kq4Var2;
        try {
            if (rz2Var instanceof lq4) {
                lq4Var = (lq4) rz2Var;
                int i2 = lq4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    lq4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = lq4Var.e;
                    i = lq4Var.f;
                    m03 m03Var = m03.a;
                    if (i != 0) {
                        a9f.b(obj);
                        if (kq4Var instanceof p1c) {
                            throw ((p1c) kq4Var).a;
                        }
                        i21 i21Var = nx8Var.e;
                        i21Var.getClass();
                        h21Var = new h21(i21Var);
                        lq4Var.a = kq4Var;
                        lq4Var.b = nx8Var;
                        lq4Var.c = h21Var;
                        lq4Var.d = z;
                        lq4Var.f = 1;
                        obj = h21Var.b(lq4Var);
                        if (obj != m03Var) {
                        }
                        return m03Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            prb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = lq4Var.d;
                        h21Var2 = lq4Var.c;
                        nx8Var = lq4Var.b;
                        kq4Var2 = lq4Var.a;
                        a9f.b(obj);
                        kq4 kq4Var3 = kq4Var2;
                        h21Var = h21Var2;
                        kq4Var = kq4Var3;
                        lq4Var.a = kq4Var;
                        lq4Var.b = nx8Var;
                        lq4Var.c = h21Var;
                        lq4Var.d = z;
                        lq4Var.f = 1;
                        obj = h21Var.b(lq4Var);
                        if (obj != m03Var) {
                            h21 h21Var3 = h21Var;
                            kq4Var2 = kq4Var;
                            h21Var2 = h21Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    nx8Var.cancel(null);
                                }
                                return mjc.a;
                            }
                            Object obj2 = h21Var2.a;
                            yk9 yk9Var = k21.p;
                            if (obj2 == yk9Var) {
                                throw new IllegalStateException("`hasNext()` has not been invoked");
                            }
                            h21Var2.a = yk9Var;
                            if (obj2 == k21.l) {
                                Throwable l = h21Var2.c.l();
                                int i3 = c0b.a;
                                throw l;
                            }
                            lq4Var.a = kq4Var2;
                            lq4Var.b = nx8Var;
                            lq4Var.c = h21Var2;
                            lq4Var.d = z;
                            lq4Var.f = 2;
                        }
                        return m03Var;
                    }
                    z = lq4Var.d;
                    h21Var2 = lq4Var.c;
                    nx8Var = lq4Var.b;
                    kq4Var2 = lq4Var.a;
                    a9f.b(obj);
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
                    nx8Var.cancel(cancellationException);
                }
                throw th2;
            }
        }
        lq4Var = new lq4(rz2Var);
        Object obj3 = lq4Var.e;
        i = lq4Var.f;
        m03 m03Var2 = m03.a;
    }
}
