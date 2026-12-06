// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class bve {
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
    public static final Object a(rp4 rp4Var, ov8 ov8Var, boolean z, cz2 cz2Var) {
        sp4 sp4Var;
        int i;
        c21 c21Var;
        c21 c21Var2;
        rp4 rp4Var2;
        try {
            if (cz2Var instanceof sp4) {
                sp4Var = (sp4) cz2Var;
                int i2 = sp4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    sp4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = sp4Var.e;
                    i = sp4Var.f;
                    xz2 xz2Var = xz2.a;
                    if (i != 0) {
                        i6f.b(obj);
                        if (rp4Var instanceof czb) {
                            throw ((czb) rp4Var).a;
                        }
                        d21 d21Var = ov8Var.e;
                        d21Var.getClass();
                        c21Var = new c21(d21Var);
                        sp4Var.a = rp4Var;
                        sp4Var.b = ov8Var;
                        sp4Var.c = c21Var;
                        sp4Var.d = z;
                        sp4Var.f = 1;
                        obj = c21Var.b(sp4Var);
                        if (obj != xz2Var) {
                        }
                        return xz2Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = sp4Var.d;
                        c21Var2 = sp4Var.c;
                        ov8Var = sp4Var.b;
                        rp4Var2 = sp4Var.a;
                        i6f.b(obj);
                        rp4 rp4Var3 = rp4Var2;
                        c21Var = c21Var2;
                        rp4Var = rp4Var3;
                        sp4Var.a = rp4Var;
                        sp4Var.b = ov8Var;
                        sp4Var.c = c21Var;
                        sp4Var.d = z;
                        sp4Var.f = 1;
                        obj = c21Var.b(sp4Var);
                        if (obj != xz2Var) {
                            c21 c21Var3 = c21Var;
                            rp4Var2 = rp4Var;
                            c21Var2 = c21Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    ov8Var.cancel(null);
                                }
                                return chc.a;
                            }
                            Object obj2 = c21Var2.a;
                            xu5 xu5Var = f21.p;
                            if (obj2 == xu5Var) {
                                throw new IllegalStateException("`hasNext()` has not been invoked");
                            }
                            c21Var2.a = xu5Var;
                            if (obj2 == f21.l) {
                                Throwable l = c21Var2.c.l();
                                int i3 = zxa.a;
                                throw l;
                            }
                            sp4Var.a = rp4Var2;
                            sp4Var.b = ov8Var;
                            sp4Var.c = c21Var2;
                            sp4Var.d = z;
                            sp4Var.f = 2;
                        }
                        return xz2Var;
                    }
                    z = sp4Var.d;
                    c21Var2 = sp4Var.c;
                    ov8Var = sp4Var.b;
                    rp4Var2 = sp4Var.a;
                    i6f.b(obj);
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
                    ov8Var.cancel(cancellationException);
                }
                throw th2;
            }
        }
        sp4Var = new sp4(cz2Var);
        Object obj3 = sp4Var.e;
        i = sp4Var.f;
        xz2 xz2Var2 = xz2.a;
    }
}
