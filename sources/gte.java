// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
    public static final Object a(fp4 fp4Var, au8 au8Var, boolean z, xy2 xy2Var) {
        gp4 gp4Var;
        int i;
        w11 w11Var;
        w11 w11Var2;
        fp4 fp4Var2;
        try {
            if (xy2Var instanceof gp4) {
                gp4Var = (gp4) xy2Var;
                int i2 = gp4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    gp4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = gp4Var.e;
                    i = gp4Var.f;
                    sz2 sz2Var = sz2.a;
                    if (i != 0) {
                        j4f.b(obj);
                        if (fp4Var instanceof exb) {
                            throw ((exb) fp4Var).a;
                        }
                        x11 x11Var = au8Var.e;
                        x11Var.getClass();
                        w11Var = new w11(x11Var);
                        gp4Var.a = fp4Var;
                        gp4Var.b = au8Var;
                        gp4Var.c = w11Var;
                        gp4Var.d = z;
                        gp4Var.f = 1;
                        obj = w11Var.b(gp4Var);
                        if (obj != sz2Var) {
                        }
                        return sz2Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            jnb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = gp4Var.d;
                        w11Var2 = gp4Var.c;
                        au8Var = gp4Var.b;
                        fp4Var2 = gp4Var.a;
                        j4f.b(obj);
                        fp4 fp4Var3 = fp4Var2;
                        w11Var = w11Var2;
                        fp4Var = fp4Var3;
                        gp4Var.a = fp4Var;
                        gp4Var.b = au8Var;
                        gp4Var.c = w11Var;
                        gp4Var.d = z;
                        gp4Var.f = 1;
                        obj = w11Var.b(gp4Var);
                        if (obj != sz2Var) {
                            w11 w11Var3 = w11Var;
                            fp4Var2 = fp4Var;
                            w11Var2 = w11Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    au8Var.cancel(null);
                                }
                                return ffc.a;
                            }
                            Object obj2 = w11Var2.a;
                            hu5 hu5Var = z11.p;
                            if (obj2 == hu5Var) {
                                throw new IllegalStateException("`hasNext()` has not been invoked");
                            }
                            w11Var2.a = hu5Var;
                            if (obj2 == z11.l) {
                                Throwable l = w11Var2.c.l();
                                int i3 = cwa.a;
                                throw l;
                            }
                            gp4Var.a = fp4Var2;
                            gp4Var.b = au8Var;
                            gp4Var.c = w11Var2;
                            gp4Var.d = z;
                            gp4Var.f = 2;
                        }
                        return sz2Var;
                    }
                    z = gp4Var.d;
                    w11Var2 = gp4Var.c;
                    au8Var = gp4Var.b;
                    fp4Var2 = gp4Var.a;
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
                    au8Var.cancel(cancellationException);
                }
                throw th2;
            }
        }
        gp4Var = new gp4(xy2Var);
        Object obj3 = gp4Var.e;
        i = gp4Var.f;
        sz2 sz2Var2 = sz2.a;
    }
}
