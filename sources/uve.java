// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class uve {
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
    public static final Object a(xp4 xp4Var, tw8 tw8Var, boolean z, hz2 hz2Var) {
        yp4 yp4Var;
        int i;
        h21 h21Var;
        h21 h21Var2;
        xp4 xp4Var2;
        try {
            if (hz2Var instanceof yp4) {
                yp4Var = (yp4) hz2Var;
                int i2 = yp4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    yp4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = yp4Var.e;
                    i = yp4Var.f;
                    c03 c03Var = c03.a;
                    if (i != 0) {
                        f7f.b(obj);
                        if (xp4Var instanceof wzb) {
                            throw ((wzb) xp4Var).a;
                        }
                        i21 i21Var = tw8Var.e;
                        i21Var.getClass();
                        h21Var = new h21(i21Var);
                        yp4Var.a = xp4Var;
                        yp4Var.b = tw8Var;
                        yp4Var.c = h21Var;
                        yp4Var.d = z;
                        yp4Var.f = 1;
                        obj = h21Var.b(yp4Var);
                        if (obj != c03Var) {
                        }
                        return c03Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = yp4Var.d;
                        h21Var2 = yp4Var.c;
                        tw8Var = yp4Var.b;
                        xp4Var2 = yp4Var.a;
                        f7f.b(obj);
                        xp4 xp4Var3 = xp4Var2;
                        h21Var = h21Var2;
                        xp4Var = xp4Var3;
                        yp4Var.a = xp4Var;
                        yp4Var.b = tw8Var;
                        yp4Var.c = h21Var;
                        yp4Var.d = z;
                        yp4Var.f = 1;
                        obj = h21Var.b(yp4Var);
                        if (obj != c03Var) {
                            h21 h21Var3 = h21Var;
                            xp4Var2 = xp4Var;
                            h21Var2 = h21Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    tw8Var.cancel(null);
                                }
                                return whc.a;
                            }
                            Object obj2 = h21Var2.a;
                            sv2 sv2Var = k21.p;
                            if (obj2 == sv2Var) {
                                throw new IllegalStateException("`hasNext()` has not been invoked");
                            }
                            h21Var2.a = sv2Var;
                            if (obj2 == k21.l) {
                                Throwable l = h21Var2.c.l();
                                int i3 = vya.a;
                                throw l;
                            }
                            yp4Var.a = xp4Var2;
                            yp4Var.b = tw8Var;
                            yp4Var.c = h21Var2;
                            yp4Var.d = z;
                            yp4Var.f = 2;
                        }
                        return c03Var;
                    }
                    z = yp4Var.d;
                    h21Var2 = yp4Var.c;
                    tw8Var = yp4Var.b;
                    xp4Var2 = yp4Var.a;
                    f7f.b(obj);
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
                    tw8Var.cancel(cancellationException);
                }
                throw th2;
            }
        }
        yp4Var = new yp4(hz2Var);
        Object obj3 = yp4Var.e;
        i = yp4Var.f;
        c03 c03Var2 = c03.a;
    }
}
