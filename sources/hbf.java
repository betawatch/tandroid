// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class hbf {
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009a, code lost:
    
        if (r1.c(r11, r0) == r5) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0071 A[Catch: all -> 0x00a9, TryCatch #0 {all -> 0x00a9, blocks: (B:12:0x002f, B:14:0x0056, B:17:0x0069, B:19:0x0071, B:21:0x0077, B:23:0x007d, B:24:0x0085, B:27:0x008c, B:29:0x0086, B:38:0x0041, B:41:0x004c), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009a -> B:13:0x009d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(jv4 jv4Var, x59 x59Var, boolean z, y13 y13Var) {
        kv4 kv4Var;
        int i;
        z31 z31Var;
        z31 z31Var2;
        jv4 jv4Var2;
        try {
            if (y13Var instanceof kv4) {
                kv4Var = (kv4) y13Var;
                int i2 = kv4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    kv4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = kv4Var.e;
                    i = kv4Var.f;
                    CancellationException cancellationException = null;
                    t23 t23Var = t23.a;
                    if (i != 0) {
                        jmf.b(obj);
                        if (jv4Var instanceof acc) {
                            throw ((acc) jv4Var).a;
                        }
                        a41 a41Var = x59Var.e;
                        a41Var.getClass();
                        z31Var = new z31(a41Var);
                        kv4Var.a = jv4Var;
                        kv4Var.b = x59Var;
                        kv4Var.c = z31Var;
                        kv4Var.d = z;
                        kv4Var.f = 1;
                        obj = z31Var.b(kv4Var);
                        if (obj != t23Var) {
                        }
                        return t23Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = kv4Var.d;
                        z31Var2 = kv4Var.c;
                        x59Var = kv4Var.b;
                        jv4Var2 = kv4Var.a;
                        jmf.b(obj);
                        jv4 jv4Var3 = jv4Var2;
                        z31Var = z31Var2;
                        jv4Var = jv4Var3;
                        kv4Var.a = jv4Var;
                        kv4Var.b = x59Var;
                        kv4Var.c = z31Var;
                        kv4Var.d = z;
                        kv4Var.f = 1;
                        obj = z31Var.b(kv4Var);
                        if (obj != t23Var) {
                            z31 z31Var3 = z31Var;
                            jv4Var2 = jv4Var;
                            z31Var2 = z31Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    x59Var.cancel(null);
                                }
                                return nuc.a;
                            }
                            Object obj2 = z31Var2.a;
                            e36 e36Var = c41.p;
                            if (obj2 != e36Var) {
                                z31Var2.a = e36Var;
                                if (obj2 == c41.l) {
                                    Throwable l = z31Var2.c.l();
                                    int i3 = w9b.a;
                                    throw l;
                                }
                            } else {
                                w5c.h("`hasNext()` has not been invoked");
                                obj2 = null;
                            }
                            kv4Var.a = jv4Var2;
                            kv4Var.b = x59Var;
                            kv4Var.c = z31Var2;
                            kv4Var.d = z;
                            kv4Var.f = 2;
                        }
                        return t23Var;
                    }
                    z = kv4Var.d;
                    z31Var2 = kv4Var.c;
                    x59Var = kv4Var.b;
                    jv4Var2 = kv4Var.a;
                    jmf.b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (i != 0) {
            }
        } finally {
        }
        kv4Var = new kv4(y13Var);
        Object obj3 = kv4Var.e;
        i = kv4Var.f;
        CancellationException cancellationException2 = null;
        t23 t23Var2 = t23.a;
    }
}
