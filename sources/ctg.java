// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ctg {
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
    public static final Object a(cv4 cv4Var, t49 t49Var, boolean z, p13 p13Var) {
        dv4 dv4Var;
        int i;
        s31 s31Var;
        s31 s31Var2;
        cv4 cv4Var2;
        try {
            if (p13Var instanceof dv4) {
                dv4Var = (dv4) p13Var;
                int i2 = dv4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    dv4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = dv4Var.e;
                    i = dv4Var.f;
                    CancellationException cancellationException = null;
                    k23 k23Var = k23.a;
                    if (i != 0) {
                        c4h.b(obj);
                        if (cv4Var instanceof utd) {
                            throw ((utd) cv4Var).a;
                        }
                        t31 t31Var = t49Var.e;
                        t31Var.getClass();
                        s31Var = new s31(t31Var);
                        dv4Var.a = cv4Var;
                        dv4Var.b = t49Var;
                        dv4Var.c = s31Var;
                        dv4Var.d = z;
                        dv4Var.f = 1;
                        obj = s31Var.b(dv4Var);
                        if (obj != k23Var) {
                        }
                        return k23Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = dv4Var.d;
                        s31Var2 = dv4Var.c;
                        t49Var = dv4Var.b;
                        cv4Var2 = dv4Var.a;
                        c4h.b(obj);
                        cv4 cv4Var3 = cv4Var2;
                        s31Var = s31Var2;
                        cv4Var = cv4Var3;
                        dv4Var.a = cv4Var;
                        dv4Var.b = t49Var;
                        dv4Var.c = s31Var;
                        dv4Var.d = z;
                        dv4Var.f = 1;
                        obj = s31Var.b(dv4Var);
                        if (obj != k23Var) {
                            s31 s31Var3 = s31Var;
                            cv4Var2 = cv4Var;
                            s31Var2 = s31Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    t49Var.cancel(null);
                                }
                                return fce.a;
                            }
                            Object obj2 = s31Var2.a;
                            cy2 cy2Var = v31.p;
                            if (obj2 != cy2Var) {
                                s31Var2.a = cy2Var;
                                if (obj2 == v31.l) {
                                    Throwable l = s31Var2.c.l();
                                    int i3 = q8b.a;
                                    throw l;
                                }
                            } else {
                                ujd.b("`hasNext()` has not been invoked");
                                obj2 = null;
                            }
                            dv4Var.a = cv4Var2;
                            dv4Var.b = t49Var;
                            dv4Var.c = s31Var2;
                            dv4Var.d = z;
                            dv4Var.f = 2;
                        }
                        return k23Var;
                    }
                    z = dv4Var.d;
                    s31Var2 = dv4Var.c;
                    t49Var = dv4Var.b;
                    cv4Var2 = dv4Var.a;
                    c4h.b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (i != 0) {
            }
        } finally {
        }
        dv4Var = new dv4(p13Var);
        Object obj3 = dv4Var.e;
        i = dv4Var.f;
        CancellationException cancellationException2 = null;
        k23 k23Var2 = k23.a;
    }
}
