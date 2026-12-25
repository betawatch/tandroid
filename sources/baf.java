// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class baf {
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
    public static final Object a(hv4 hv4Var, y49 y49Var, boolean z, w13 w13Var) {
        iv4 iv4Var;
        int i;
        x31 x31Var;
        x31 x31Var2;
        hv4 hv4Var2;
        try {
            if (w13Var instanceof iv4) {
                iv4Var = (iv4) w13Var;
                int i2 = iv4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    iv4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = iv4Var.e;
                    i = iv4Var.f;
                    CancellationException cancellationException = null;
                    r23 r23Var = r23.a;
                    if (i != 0) {
                        blf.b(obj);
                        if (hv4Var instanceof sac) {
                            throw ((sac) hv4Var).a;
                        }
                        y31 y31Var = y49Var.e;
                        y31Var.getClass();
                        x31Var = new x31(y31Var);
                        iv4Var.a = hv4Var;
                        iv4Var.b = y49Var;
                        iv4Var.c = x31Var;
                        iv4Var.d = z;
                        iv4Var.f = 1;
                        obj = x31Var.b(iv4Var);
                        if (obj != r23Var) {
                        }
                        return r23Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = iv4Var.d;
                        x31Var2 = iv4Var.c;
                        y49Var = iv4Var.b;
                        hv4Var2 = iv4Var.a;
                        blf.b(obj);
                        hv4 hv4Var3 = hv4Var2;
                        x31Var = x31Var2;
                        hv4Var = hv4Var3;
                        iv4Var.a = hv4Var;
                        iv4Var.b = y49Var;
                        iv4Var.c = x31Var;
                        iv4Var.d = z;
                        iv4Var.f = 1;
                        obj = x31Var.b(iv4Var);
                        if (obj != r23Var) {
                            x31 x31Var3 = x31Var;
                            hv4Var2 = hv4Var;
                            x31Var2 = x31Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    y49Var.cancel(null);
                                }
                                return etc.a;
                            }
                            Object obj2 = x31Var2.a;
                            a36 a36Var = a41.p;
                            if (obj2 != a36Var) {
                                x31Var2.a = a36Var;
                                if (obj2 == a41.l) {
                                    Throwable l = x31Var2.c.l();
                                    int i3 = x8b.a;
                                    throw l;
                                }
                            } else {
                                qac.g("`hasNext()` has not been invoked");
                                obj2 = null;
                            }
                            iv4Var.a = hv4Var2;
                            iv4Var.b = y49Var;
                            iv4Var.c = x31Var2;
                            iv4Var.d = z;
                            iv4Var.f = 2;
                        }
                        return r23Var;
                    }
                    z = iv4Var.d;
                    x31Var2 = iv4Var.c;
                    y49Var = iv4Var.b;
                    hv4Var2 = iv4Var.a;
                    blf.b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (i != 0) {
            }
        } finally {
        }
        iv4Var = new iv4(w13Var);
        Object obj3 = iv4Var.e;
        i = iv4Var.f;
        CancellationException cancellationException2 = null;
        r23 r23Var2 = r23.a;
    }
}
