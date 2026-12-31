// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class jxh {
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
    public static final Object a(uo4 uo4Var, vt8 vt8Var, boolean z, ix2 ix2Var) {
        vo4 vo4Var;
        int i;
        g21 g21Var;
        g21 g21Var2;
        uo4 uo4Var2;
        try {
            if (ix2Var instanceof vo4) {
                vo4Var = (vo4) ix2Var;
                int i2 = vo4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    vo4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = vo4Var.e;
                    i = vo4Var.f;
                    CancellationException cancellationException = null;
                    dy2 dy2Var = dy2.a;
                    if (i != 0) {
                        x7i.b(obj);
                        if (uo4Var instanceof dye) {
                            throw ((dye) uo4Var).a;
                        }
                        h21 h21Var = vt8Var.e;
                        h21Var.getClass();
                        g21Var = new g21(h21Var);
                        vo4Var.a = uo4Var;
                        vo4Var.b = vt8Var;
                        vo4Var.c = g21Var;
                        vo4Var.d = z;
                        vo4Var.f = 1;
                        obj = g21Var.b(vo4Var);
                        if (obj != dy2Var) {
                        }
                        return dy2Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = vo4Var.d;
                        g21Var2 = vo4Var.c;
                        vt8Var = vo4Var.b;
                        uo4Var2 = vo4Var.a;
                        x7i.b(obj);
                        uo4 uo4Var3 = uo4Var2;
                        g21Var = g21Var2;
                        uo4Var = uo4Var3;
                        vo4Var.a = uo4Var;
                        vo4Var.b = vt8Var;
                        vo4Var.c = g21Var;
                        vo4Var.d = z;
                        vo4Var.f = 1;
                        obj = g21Var.b(vo4Var);
                        if (obj != dy2Var) {
                            g21 g21Var3 = g21Var;
                            uo4Var2 = uo4Var;
                            g21Var2 = g21Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    vt8Var.cancel(null);
                                }
                                return fgf.a;
                            }
                            Object obj2 = g21Var2.a;
                            xt2 xt2Var = j21.p;
                            if (obj2 != xt2Var) {
                                g21Var2.a = xt2Var;
                                if (obj2 == j21.l) {
                                    Throwable l = g21Var2.c.l();
                                    int i3 = qta.a;
                                    throw l;
                                }
                            } else {
                                une.b("`hasNext()` has not been invoked");
                                obj2 = null;
                            }
                            vo4Var.a = uo4Var2;
                            vo4Var.b = vt8Var;
                            vo4Var.c = g21Var2;
                            vo4Var.d = z;
                            vo4Var.f = 2;
                        }
                        return dy2Var;
                    }
                    z = vo4Var.d;
                    g21Var2 = vo4Var.c;
                    vt8Var = vo4Var.b;
                    uo4Var2 = vo4Var.a;
                    x7i.b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (i != 0) {
            }
        } finally {
        }
        vo4Var = new vo4(ix2Var);
        Object obj3 = vo4Var.e;
        i = vo4Var.f;
        CancellationException cancellationException2 = null;
        dy2 dy2Var2 = dy2.a;
    }
}
