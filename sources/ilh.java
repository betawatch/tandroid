// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class ilh {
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
    public static final Object a(fr4 fr4Var, ex8 ex8Var, boolean z, vy2 vy2Var) {
        gr4 gr4Var;
        int i;
        r21 r21Var;
        r21 r21Var2;
        fr4 fr4Var2;
        try {
            if (vy2Var instanceof gr4) {
                gr4Var = (gr4) vy2Var;
                int i2 = gr4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    gr4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = gr4Var.e;
                    i = gr4Var.f;
                    CancellationException cancellationException = null;
                    qz2 qz2Var = qz2.a;
                    if (i != 0) {
                        gwh.b(obj);
                        if (fr4Var instanceof jme) {
                            throw ((jme) fr4Var).a;
                        }
                        s21 s21Var = ex8Var.e;
                        s21Var.getClass();
                        r21Var = new r21(s21Var);
                        gr4Var.a = fr4Var;
                        gr4Var.b = ex8Var;
                        gr4Var.c = r21Var;
                        gr4Var.d = z;
                        gr4Var.f = 1;
                        obj = r21Var.b(gr4Var);
                        if (obj != qz2Var) {
                        }
                        return qz2Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = gr4Var.d;
                        r21Var2 = gr4Var.c;
                        ex8Var = gr4Var.b;
                        fr4Var2 = gr4Var.a;
                        gwh.b(obj);
                        fr4 fr4Var3 = fr4Var2;
                        r21Var = r21Var2;
                        fr4Var = fr4Var3;
                        gr4Var.a = fr4Var;
                        gr4Var.b = ex8Var;
                        gr4Var.c = r21Var;
                        gr4Var.d = z;
                        gr4Var.f = 1;
                        obj = r21Var.b(gr4Var);
                        if (obj != qz2Var) {
                            r21 r21Var3 = r21Var;
                            fr4Var2 = fr4Var;
                            r21Var2 = r21Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    ex8Var.cancel(null);
                                }
                                return j4f.a;
                            }
                            Object obj2 = r21Var2.a;
                            lv2 lv2Var = u21.p;
                            if (obj2 != lv2Var) {
                                r21Var2.a = lv2Var;
                                if (obj2 == u21.l) {
                                    Throwable l = r21Var2.c.l();
                                    int i3 = nya.a;
                                    throw l;
                                }
                            } else {
                                vce.b("`hasNext()` has not been invoked");
                                obj2 = null;
                            }
                            gr4Var.a = fr4Var2;
                            gr4Var.b = ex8Var;
                            gr4Var.c = r21Var2;
                            gr4Var.d = z;
                            gr4Var.f = 2;
                        }
                        return qz2Var;
                    }
                    z = gr4Var.d;
                    r21Var2 = gr4Var.c;
                    ex8Var = gr4Var.b;
                    fr4Var2 = gr4Var.a;
                    gwh.b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (i != 0) {
            }
        } finally {
        }
        gr4Var = new gr4(vy2Var);
        Object obj3 = gr4Var.e;
        i = gr4Var.f;
        CancellationException cancellationException2 = null;
        qz2 qz2Var2 = qz2.a;
    }
}
