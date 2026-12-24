// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class m0f {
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
    public static final Object a(kq4 kq4Var, fz8 fz8Var, boolean z, oz2 oz2Var) {
        lq4 lq4Var;
        int i;
        e21 e21Var;
        e21 e21Var2;
        kq4 kq4Var2;
        try {
            if (oz2Var instanceof lq4) {
                lq4Var = (lq4) oz2Var;
                int i2 = lq4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    lq4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = lq4Var.e;
                    i = lq4Var.f;
                    j03 j03Var = j03.a;
                    if (i != 0) {
                        icf.b(obj);
                        if (kq4Var instanceof d4c) {
                            throw ((d4c) kq4Var).a;
                        }
                        f21 f21Var = fz8Var.e;
                        f21Var.getClass();
                        e21Var = new e21(f21Var);
                        lq4Var.a = kq4Var;
                        lq4Var.b = fz8Var;
                        lq4Var.c = e21Var;
                        lq4Var.d = z;
                        lq4Var.f = 1;
                        obj = e21Var.b(lq4Var);
                        if (obj != j03Var) {
                        }
                        return j03Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = lq4Var.d;
                        e21Var2 = lq4Var.c;
                        fz8Var = lq4Var.b;
                        kq4Var2 = lq4Var.a;
                        icf.b(obj);
                        kq4 kq4Var3 = kq4Var2;
                        e21Var = e21Var2;
                        kq4Var = kq4Var3;
                        lq4Var.a = kq4Var;
                        lq4Var.b = fz8Var;
                        lq4Var.c = e21Var;
                        lq4Var.d = z;
                        lq4Var.f = 1;
                        obj = e21Var.b(lq4Var);
                        if (obj != j03Var) {
                            e21 e21Var3 = e21Var;
                            kq4Var2 = kq4Var;
                            e21Var2 = e21Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    fz8Var.cancel(null);
                                }
                                return emc.a;
                            }
                            Object obj2 = e21Var2.a;
                            kf3 kf3Var = h21.p;
                            if (obj2 == kf3Var) {
                                throw new IllegalStateException("`hasNext()` has not been invoked");
                            }
                            e21Var2.a = kf3Var;
                            if (obj2 == h21.l) {
                                Throwable l = e21Var2.c.l();
                                int i3 = b2b.a;
                                throw l;
                            }
                            lq4Var.a = kq4Var2;
                            lq4Var.b = fz8Var;
                            lq4Var.c = e21Var2;
                            lq4Var.d = z;
                            lq4Var.f = 2;
                        }
                        return j03Var;
                    }
                    z = lq4Var.d;
                    e21Var2 = lq4Var.c;
                    fz8Var = lq4Var.b;
                    kq4Var2 = lq4Var.a;
                    icf.b(obj);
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
                    fz8Var.cancel(cancellationException);
                }
                throw th2;
            }
        }
        lq4Var = new lq4(oz2Var);
        Object obj3 = lq4Var.e;
        i = lq4Var.f;
        j03 j03Var2 = j03.a;
    }
}
