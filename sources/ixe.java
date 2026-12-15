// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class ixe {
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
    public static final Object a(iq4 iq4Var, kx8 kx8Var, boolean z, rz2 rz2Var) {
        jq4 jq4Var;
        int i;
        h21 h21Var;
        h21 h21Var2;
        iq4 iq4Var2;
        try {
            if (rz2Var instanceof jq4) {
                jq4Var = (jq4) rz2Var;
                int i2 = jq4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    jq4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = jq4Var.e;
                    i = jq4Var.f;
                    m03 m03Var = m03.a;
                    if (i != 0) {
                        q8f.b(obj);
                        if (iq4Var instanceof i1c) {
                            throw ((i1c) iq4Var).a;
                        }
                        i21 i21Var = kx8Var.e;
                        i21Var.getClass();
                        h21Var = new h21(i21Var);
                        jq4Var.a = iq4Var;
                        jq4Var.b = kx8Var;
                        jq4Var.c = h21Var;
                        jq4Var.d = z;
                        jq4Var.f = 1;
                        obj = h21Var.b(jq4Var);
                        if (obj != m03Var) {
                        }
                        return m03Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            irb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = jq4Var.d;
                        h21Var2 = jq4Var.c;
                        kx8Var = jq4Var.b;
                        iq4Var2 = jq4Var.a;
                        q8f.b(obj);
                        iq4 iq4Var3 = iq4Var2;
                        h21Var = h21Var2;
                        iq4Var = iq4Var3;
                        jq4Var.a = iq4Var;
                        jq4Var.b = kx8Var;
                        jq4Var.c = h21Var;
                        jq4Var.d = z;
                        jq4Var.f = 1;
                        obj = h21Var.b(jq4Var);
                        if (obj != m03Var) {
                            h21 h21Var3 = h21Var;
                            iq4Var2 = iq4Var;
                            h21Var2 = h21Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    kx8Var.cancel(null);
                                }
                                return fjc.a;
                            }
                            Object obj2 = h21Var2.a;
                            vk9 vk9Var = k21.p;
                            if (obj2 == vk9Var) {
                                throw new IllegalStateException("`hasNext()` has not been invoked");
                            }
                            h21Var2.a = vk9Var;
                            if (obj2 == k21.l) {
                                Throwable l = h21Var2.c.l();
                                int i3 = zza.a;
                                throw l;
                            }
                            jq4Var.a = iq4Var2;
                            jq4Var.b = kx8Var;
                            jq4Var.c = h21Var2;
                            jq4Var.d = z;
                            jq4Var.f = 2;
                        }
                        return m03Var;
                    }
                    z = jq4Var.d;
                    h21Var2 = jq4Var.c;
                    kx8Var = jq4Var.b;
                    iq4Var2 = jq4Var.a;
                    q8f.b(obj);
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
                    kx8Var.cancel(cancellationException);
                }
                throw th2;
            }
        }
        jq4Var = new jq4(rz2Var);
        Object obj3 = jq4Var.e;
        i = jq4Var.f;
        m03 m03Var2 = m03.a;
    }
}
