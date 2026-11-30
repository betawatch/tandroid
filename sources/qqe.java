// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class qqe {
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
    public static final Object a(pn4 pn4Var, hs8 hs8Var, boolean z, lx2 lx2Var) {
        qn4 qn4Var;
        int i;
        z01 z01Var;
        z01 z01Var2;
        pn4 pn4Var2;
        try {
            if (lx2Var instanceof qn4) {
                qn4Var = (qn4) lx2Var;
                int i2 = qn4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    qn4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = qn4Var.e;
                    i = qn4Var.f;
                    gy2 gy2Var = gy2.a;
                    if (i != 0) {
                        e2f.b(obj);
                        if (pn4Var instanceof fvb) {
                            throw ((fvb) pn4Var).a;
                        }
                        a11 a11Var = hs8Var.e;
                        a11Var.getClass();
                        z01Var = new z01(a11Var);
                        qn4Var.a = pn4Var;
                        qn4Var.b = hs8Var;
                        qn4Var.c = z01Var;
                        qn4Var.d = z;
                        qn4Var.f = 1;
                        obj = z01Var.b(qn4Var);
                        if (obj != gy2Var) {
                        }
                        return gy2Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = qn4Var.d;
                        z01Var2 = qn4Var.c;
                        hs8Var = qn4Var.b;
                        pn4Var2 = qn4Var.a;
                        e2f.b(obj);
                        pn4 pn4Var3 = pn4Var2;
                        z01Var = z01Var2;
                        pn4Var = pn4Var3;
                        qn4Var.a = pn4Var;
                        qn4Var.b = hs8Var;
                        qn4Var.c = z01Var;
                        qn4Var.d = z;
                        qn4Var.f = 1;
                        obj = z01Var.b(qn4Var);
                        if (obj != gy2Var) {
                            z01 z01Var3 = z01Var;
                            pn4Var2 = pn4Var;
                            z01Var2 = z01Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    hs8Var.cancel(null);
                                }
                                return edc.a;
                            }
                            Object obj2 = z01Var2.a;
                            sy5 sy5Var = c11.p;
                            if (obj2 == sy5Var) {
                                throw new IllegalStateException("`hasNext()` has not been invoked");
                            }
                            z01Var2.a = sy5Var;
                            if (obj2 == c11.l) {
                                Throwable l = z01Var2.c.l();
                                int i3 = fua.a;
                                throw l;
                            }
                            qn4Var.a = pn4Var2;
                            qn4Var.b = hs8Var;
                            qn4Var.c = z01Var2;
                            qn4Var.d = z;
                            qn4Var.f = 2;
                        }
                        return gy2Var;
                    }
                    z = qn4Var.d;
                    z01Var2 = qn4Var.c;
                    hs8Var = qn4Var.b;
                    pn4Var2 = qn4Var.a;
                    e2f.b(obj);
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
                    hs8Var.cancel(cancellationException);
                }
                throw th2;
            }
        }
        qn4Var = new qn4(lx2Var);
        Object obj3 = qn4Var.e;
        i = qn4Var.f;
        gy2 gy2Var2 = gy2.a;
    }
}
