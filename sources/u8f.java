// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class u8f {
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
    public static final Object a(eu4 eu4Var, i49 i49Var, boolean z, w03 w03Var) {
        fu4 fu4Var;
        int i;
        z21 z21Var;
        z21 z21Var2;
        eu4 eu4Var2;
        try {
            if (w03Var instanceof fu4) {
                fu4Var = (fu4) w03Var;
                int i2 = fu4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    fu4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = fu4Var.e;
                    i = fu4Var.f;
                    CancellationException cancellationException = null;
                    r13 r13Var = r13.a;
                    if (i != 0) {
                        wjf.b(obj);
                        if (eu4Var instanceof y9c) {
                            throw ((y9c) eu4Var).a;
                        }
                        a31 a31Var = i49Var.e;
                        a31Var.getClass();
                        z21Var = new z21(a31Var);
                        fu4Var.a = eu4Var;
                        fu4Var.b = i49Var;
                        fu4Var.c = z21Var;
                        fu4Var.d = z;
                        fu4Var.f = 1;
                        obj = z21Var.b(fu4Var);
                        if (obj != r13Var) {
                        }
                        return r13Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = fu4Var.d;
                        z21Var2 = fu4Var.c;
                        i49Var = fu4Var.b;
                        eu4Var2 = fu4Var.a;
                        wjf.b(obj);
                        eu4 eu4Var3 = eu4Var2;
                        z21Var = z21Var2;
                        eu4Var = eu4Var3;
                        fu4Var.a = eu4Var;
                        fu4Var.b = i49Var;
                        fu4Var.c = z21Var;
                        fu4Var.d = z;
                        fu4Var.f = 1;
                        obj = z21Var.b(fu4Var);
                        if (obj != r13Var) {
                            z21 z21Var3 = z21Var;
                            eu4Var2 = eu4Var;
                            z21Var2 = z21Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    i49Var.cancel(null);
                                }
                                return fsc.a;
                            }
                            Object obj2 = z21Var2.a;
                            cv3 cv3Var = c31.p;
                            if (obj2 != cv3Var) {
                                z21Var2.a = cv3Var;
                                if (obj2 == c31.l) {
                                    Throwable l = z21Var2.c.l();
                                    int i3 = z7b.a;
                                    throw l;
                                }
                            } else {
                                wzb.b("`hasNext()` has not been invoked");
                                obj2 = null;
                            }
                            fu4Var.a = eu4Var2;
                            fu4Var.b = i49Var;
                            fu4Var.c = z21Var2;
                            fu4Var.d = z;
                            fu4Var.f = 2;
                        }
                        return r13Var;
                    }
                    z = fu4Var.d;
                    z21Var2 = fu4Var.c;
                    i49Var = fu4Var.b;
                    eu4Var2 = fu4Var.a;
                    wjf.b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (i != 0) {
            }
        } finally {
        }
        fu4Var = new fu4(w03Var);
        Object obj3 = fu4Var.e;
        i = fu4Var.f;
        CancellationException cancellationException2 = null;
        r13 r13Var2 = r13.a;
    }
}
