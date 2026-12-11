// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class mve {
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
    public static final Object a(vp4 vp4Var, kw8 kw8Var, boolean z, ez2 ez2Var) {
        wp4 wp4Var;
        int i;
        h21 h21Var;
        h21 h21Var2;
        vp4 vp4Var2;
        try {
            if (ez2Var instanceof wp4) {
                wp4Var = (wp4) ez2Var;
                int i2 = wp4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    wp4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = wp4Var.e;
                    i = wp4Var.f;
                    zz2 zz2Var = zz2.a;
                    if (i != 0) {
                        w6f.b(obj);
                        if (vp4Var instanceof rzb) {
                            throw ((rzb) vp4Var).a;
                        }
                        i21 i21Var = kw8Var.e;
                        i21Var.getClass();
                        h21Var = new h21(i21Var);
                        wp4Var.a = vp4Var;
                        wp4Var.b = kw8Var;
                        wp4Var.c = h21Var;
                        wp4Var.d = z;
                        wp4Var.f = 1;
                        obj = h21Var.b(wp4Var);
                        if (obj != zz2Var) {
                        }
                        return zz2Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = wp4Var.d;
                        h21Var2 = wp4Var.c;
                        kw8Var = wp4Var.b;
                        vp4Var2 = wp4Var.a;
                        w6f.b(obj);
                        vp4 vp4Var3 = vp4Var2;
                        h21Var = h21Var2;
                        vp4Var = vp4Var3;
                        wp4Var.a = vp4Var;
                        wp4Var.b = kw8Var;
                        wp4Var.c = h21Var;
                        wp4Var.d = z;
                        wp4Var.f = 1;
                        obj = h21Var.b(wp4Var);
                        if (obj != zz2Var) {
                            h21 h21Var3 = h21Var;
                            vp4Var2 = vp4Var;
                            h21Var2 = h21Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    kw8Var.cancel(null);
                                }
                                return mhc.a;
                            }
                            Object obj2 = h21Var2.a;
                            qv2 qv2Var = k21.p;
                            if (obj2 == qv2Var) {
                                throw new IllegalStateException("`hasNext()` has not been invoked");
                            }
                            h21Var2.a = qv2Var;
                            if (obj2 == k21.l) {
                                Throwable l = h21Var2.c.l();
                                int i3 = pya.a;
                                throw l;
                            }
                            wp4Var.a = vp4Var2;
                            wp4Var.b = kw8Var;
                            wp4Var.c = h21Var2;
                            wp4Var.d = z;
                            wp4Var.f = 2;
                        }
                        return zz2Var;
                    }
                    z = wp4Var.d;
                    h21Var2 = wp4Var.c;
                    kw8Var = wp4Var.b;
                    vp4Var2 = wp4Var.a;
                    w6f.b(obj);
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
                    kw8Var.cancel(cancellationException);
                }
                throw th2;
            }
        }
        wp4Var = new wp4(ez2Var);
        Object obj3 = wp4Var.e;
        i = wp4Var.f;
        zz2 zz2Var2 = zz2.a;
    }
}
