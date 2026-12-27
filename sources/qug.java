// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class qug {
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
    public static final Object a(dv4 dv4Var, s59 s59Var, boolean z, q13 q13Var) {
        ev4 ev4Var;
        int i;
        t31 t31Var;
        t31 t31Var2;
        dv4 dv4Var2;
        try {
            if (q13Var instanceof ev4) {
                ev4Var = (ev4) q13Var;
                int i2 = ev4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    ev4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = ev4Var.e;
                    i = ev4Var.f;
                    CancellationException cancellationException = null;
                    l23 l23Var = l23.a;
                    if (i != 0) {
                        q5h.b(obj);
                        if (dv4Var instanceof evd) {
                            throw ((evd) dv4Var).a;
                        }
                        u31 u31Var = s59Var.e;
                        u31Var.getClass();
                        t31Var = new t31(u31Var);
                        ev4Var.a = dv4Var;
                        ev4Var.b = s59Var;
                        ev4Var.c = t31Var;
                        ev4Var.d = z;
                        ev4Var.f = 1;
                        obj = t31Var.b(ev4Var);
                        if (obj != l23Var) {
                        }
                        return l23Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = ev4Var.d;
                        t31Var2 = ev4Var.c;
                        s59Var = ev4Var.b;
                        dv4Var2 = ev4Var.a;
                        q5h.b(obj);
                        dv4 dv4Var3 = dv4Var2;
                        t31Var = t31Var2;
                        dv4Var = dv4Var3;
                        ev4Var.a = dv4Var;
                        ev4Var.b = s59Var;
                        ev4Var.c = t31Var;
                        ev4Var.d = z;
                        ev4Var.f = 1;
                        obj = t31Var.b(ev4Var);
                        if (obj != l23Var) {
                            t31 t31Var3 = t31Var;
                            dv4Var2 = dv4Var;
                            t31Var2 = t31Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    s59Var.cancel(null);
                                }
                                return rde.a;
                            }
                            Object obj2 = t31Var2.a;
                            dy2 dy2Var = w31.p;
                            if (obj2 != dy2Var) {
                                t31Var2.a = dy2Var;
                                if (obj2 == w31.l) {
                                    Throwable l = t31Var2.c.l();
                                    int i3 = p9b.a;
                                    throw l;
                                }
                            } else {
                                dld.b("`hasNext()` has not been invoked");
                                obj2 = null;
                            }
                            ev4Var.a = dv4Var2;
                            ev4Var.b = s59Var;
                            ev4Var.c = t31Var2;
                            ev4Var.d = z;
                            ev4Var.f = 2;
                        }
                        return l23Var;
                    }
                    z = ev4Var.d;
                    t31Var2 = ev4Var.c;
                    s59Var = ev4Var.b;
                    dv4Var2 = ev4Var.a;
                    q5h.b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (i != 0) {
            }
        } finally {
        }
        ev4Var = new ev4(q13Var);
        Object obj3 = ev4Var.e;
        i = ev4Var.f;
        CancellationException cancellationException2 = null;
        l23 l23Var2 = l23.a;
    }
}
