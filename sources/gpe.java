// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class gpe {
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
    public static final Object a(qn4 qn4Var, gr8 gr8Var, boolean z, gy2 gy2Var) {
        rn4 rn4Var;
        int i;
        y11 y11Var;
        y11 y11Var2;
        qn4 qn4Var2;
        try {
            if (gy2Var instanceof rn4) {
                rn4Var = (rn4) gy2Var;
                int i2 = rn4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    rn4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = rn4Var.e;
                    i = rn4Var.f;
                    bz2 bz2Var = bz2.a;
                    if (i != 0) {
                        w0f.b(obj);
                        if (qn4Var instanceof kub) {
                            throw ((kub) qn4Var).a;
                        }
                        z11 z11Var = gr8Var.e;
                        z11Var.getClass();
                        y11Var = new y11(z11Var);
                        rn4Var.a = qn4Var;
                        rn4Var.b = gr8Var;
                        rn4Var.c = y11Var;
                        rn4Var.d = z;
                        rn4Var.f = 1;
                        obj = y11Var.b(rn4Var);
                        if (obj != bz2Var) {
                        }
                        return bz2Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = rn4Var.d;
                        y11Var2 = rn4Var.c;
                        gr8Var = rn4Var.b;
                        qn4Var2 = rn4Var.a;
                        w0f.b(obj);
                        qn4 qn4Var3 = qn4Var2;
                        y11Var = y11Var2;
                        qn4Var = qn4Var3;
                        rn4Var.a = qn4Var;
                        rn4Var.b = gr8Var;
                        rn4Var.c = y11Var;
                        rn4Var.d = z;
                        rn4Var.f = 1;
                        obj = y11Var.b(rn4Var);
                        if (obj != bz2Var) {
                            y11 y11Var3 = y11Var;
                            qn4Var2 = qn4Var;
                            y11Var2 = y11Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    gr8Var.cancel(null);
                                }
                                return icc.a;
                            }
                            Object obj2 = y11Var2.a;
                            ky5 ky5Var = b21.p;
                            if (obj2 == ky5Var) {
                                throw new IllegalStateException("`hasNext()` has not been invoked");
                            }
                            y11Var2.a = ky5Var;
                            if (obj2 == b21.l) {
                                Throwable l = y11Var2.c.l();
                                int i3 = gta.a;
                                throw l;
                            }
                            rn4Var.a = qn4Var2;
                            rn4Var.b = gr8Var;
                            rn4Var.c = y11Var2;
                            rn4Var.d = z;
                            rn4Var.f = 2;
                        }
                        return bz2Var;
                    }
                    z = rn4Var.d;
                    y11Var2 = rn4Var.c;
                    gr8Var = rn4Var.b;
                    qn4Var2 = rn4Var.a;
                    w0f.b(obj);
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
                    gr8Var.cancel(cancellationException);
                }
                throw th2;
            }
        }
        rn4Var = new rn4(gy2Var);
        Object obj3 = rn4Var.e;
        i = rn4Var.f;
        bz2 bz2Var2 = bz2.a;
    }
}
