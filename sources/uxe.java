// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class uxe {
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
    public static final Object a(lq4 lq4Var, ox8 ox8Var, boolean z, rz2 rz2Var) {
        mq4 mq4Var;
        int i;
        h21 h21Var;
        h21 h21Var2;
        lq4 lq4Var2;
        try {
            if (rz2Var instanceof mq4) {
                mq4Var = (mq4) rz2Var;
                int i2 = mq4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    mq4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = mq4Var.e;
                    i = mq4Var.f;
                    m03 m03Var = m03.a;
                    if (i != 0) {
                        c9f.b(obj);
                        if (lq4Var instanceof r1c) {
                            throw ((r1c) lq4Var).a;
                        }
                        i21 i21Var = ox8Var.e;
                        i21Var.getClass();
                        h21Var = new h21(i21Var);
                        mq4Var.a = lq4Var;
                        mq4Var.b = ox8Var;
                        mq4Var.c = h21Var;
                        mq4Var.d = z;
                        mq4Var.f = 1;
                        obj = h21Var.b(mq4Var);
                        if (obj != m03Var) {
                        }
                        return m03Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = mq4Var.d;
                        h21Var2 = mq4Var.c;
                        ox8Var = mq4Var.b;
                        lq4Var2 = mq4Var.a;
                        c9f.b(obj);
                        lq4 lq4Var3 = lq4Var2;
                        h21Var = h21Var2;
                        lq4Var = lq4Var3;
                        mq4Var.a = lq4Var;
                        mq4Var.b = ox8Var;
                        mq4Var.c = h21Var;
                        mq4Var.d = z;
                        mq4Var.f = 1;
                        obj = h21Var.b(mq4Var);
                        if (obj != m03Var) {
                            h21 h21Var3 = h21Var;
                            lq4Var2 = lq4Var;
                            h21Var2 = h21Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    ox8Var.cancel(null);
                                }
                                return ojc.a;
                            }
                            Object obj2 = h21Var2.a;
                            zk9 zk9Var = k21.p;
                            if (obj2 == zk9Var) {
                                throw new IllegalStateException("`hasNext()` has not been invoked");
                            }
                            h21Var2.a = zk9Var;
                            if (obj2 == k21.l) {
                                Throwable l = h21Var2.c.l();
                                int i3 = d0b.a;
                                throw l;
                            }
                            mq4Var.a = lq4Var2;
                            mq4Var.b = ox8Var;
                            mq4Var.c = h21Var2;
                            mq4Var.d = z;
                            mq4Var.f = 2;
                        }
                        return m03Var;
                    }
                    z = mq4Var.d;
                    h21Var2 = mq4Var.c;
                    ox8Var = mq4Var.b;
                    lq4Var2 = mq4Var.a;
                    c9f.b(obj);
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
                    ox8Var.cancel(cancellationException);
                }
                throw th2;
            }
        }
        mq4Var = new mq4(rz2Var);
        Object obj3 = mq4Var.e;
        i = mq4Var.f;
        m03 m03Var2 = m03.a;
    }
}
