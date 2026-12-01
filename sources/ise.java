// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class ise {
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
    public static final Object a(mo4 mo4Var, lt8 lt8Var, boolean z, ey2 ey2Var) {
        no4 no4Var;
        int i;
        k11 k11Var;
        k11 k11Var2;
        mo4 mo4Var2;
        try {
            if (ey2Var instanceof no4) {
                no4Var = (no4) ey2Var;
                int i2 = no4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    no4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = no4Var.e;
                    i = no4Var.f;
                    zy2 zy2Var = zy2.a;
                    if (i != 0) {
                        m3f.b(obj);
                        if (mo4Var instanceof mwb) {
                            throw ((mwb) mo4Var).a;
                        }
                        l11 l11Var = lt8Var.e;
                        l11Var.getClass();
                        k11Var = new k11(l11Var);
                        no4Var.a = mo4Var;
                        no4Var.b = lt8Var;
                        no4Var.c = k11Var;
                        no4Var.d = z;
                        no4Var.f = 1;
                        obj = k11Var.b(no4Var);
                        if (obj != zy2Var) {
                        }
                        return zy2Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            rmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = no4Var.d;
                        k11Var2 = no4Var.c;
                        lt8Var = no4Var.b;
                        mo4Var2 = no4Var.a;
                        m3f.b(obj);
                        mo4 mo4Var3 = mo4Var2;
                        k11Var = k11Var2;
                        mo4Var = mo4Var3;
                        no4Var.a = mo4Var;
                        no4Var.b = lt8Var;
                        no4Var.c = k11Var;
                        no4Var.d = z;
                        no4Var.f = 1;
                        obj = k11Var.b(no4Var);
                        if (obj != zy2Var) {
                            k11 k11Var3 = k11Var;
                            mo4Var2 = mo4Var;
                            k11Var2 = k11Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    lt8Var.cancel(null);
                                }
                                return lec.a;
                            }
                            Object obj2 = k11Var2.a;
                            yd3 yd3Var = n11.p;
                            if (obj2 == yd3Var) {
                                throw new IllegalStateException("`hasNext()` has not been invoked");
                            }
                            k11Var2.a = yd3Var;
                            if (obj2 == n11.l) {
                                Throwable l = k11Var2.c.l();
                                int i3 = kva.a;
                                throw l;
                            }
                            no4Var.a = mo4Var2;
                            no4Var.b = lt8Var;
                            no4Var.c = k11Var2;
                            no4Var.d = z;
                            no4Var.f = 2;
                        }
                        return zy2Var;
                    }
                    z = no4Var.d;
                    k11Var2 = no4Var.c;
                    lt8Var = no4Var.b;
                    mo4Var2 = no4Var.a;
                    m3f.b(obj);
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
                    lt8Var.cancel(cancellationException);
                }
                throw th2;
            }
        }
        no4Var = new no4(ey2Var);
        Object obj3 = no4Var.e;
        i = no4Var.f;
        zy2 zy2Var2 = zy2.a;
    }
}
