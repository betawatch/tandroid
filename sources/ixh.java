// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ixh {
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
    public static final Object a(an4 an4Var, sq8 sq8Var, boolean z, jw2 jw2Var) {
        bn4 bn4Var;
        int i;
        b21 b21Var;
        b21 b21Var2;
        an4 an4Var2;
        try {
            if (jw2Var instanceof bn4) {
                bn4Var = (bn4) jw2Var;
                int i2 = bn4Var.f;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    bn4Var.f = i2 - TLObject.FLAG_31;
                    Object obj = bn4Var.e;
                    i = bn4Var.f;
                    CancellationException cancellationException = null;
                    dx2 dx2Var = dx2.a;
                    if (i != 0) {
                        d8i.b(obj);
                        if (an4Var instanceof hye) {
                            throw ((hye) an4Var).a;
                        }
                        c21 c21Var = sq8Var.e;
                        c21Var.getClass();
                        b21Var = new b21(c21Var);
                        bn4Var.a = an4Var;
                        bn4Var.b = sq8Var;
                        bn4Var.c = b21Var;
                        bn4Var.d = z;
                        bn4Var.f = 1;
                        obj = b21Var.b(bn4Var);
                        if (obj != dx2Var) {
                        }
                        return dx2Var;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = bn4Var.d;
                        b21Var2 = bn4Var.c;
                        sq8Var = bn4Var.b;
                        an4Var2 = bn4Var.a;
                        d8i.b(obj);
                        an4 an4Var3 = an4Var2;
                        b21Var = b21Var2;
                        an4Var = an4Var3;
                        bn4Var.a = an4Var;
                        bn4Var.b = sq8Var;
                        bn4Var.c = b21Var;
                        bn4Var.d = z;
                        bn4Var.f = 1;
                        obj = b21Var.b(bn4Var);
                        if (obj != dx2Var) {
                            b21 b21Var3 = b21Var;
                            an4Var2 = an4Var;
                            b21Var2 = b21Var3;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    sq8Var.cancel(null);
                                }
                                return egf.a;
                            }
                            Object obj2 = b21Var2.a;
                            za4 za4Var = e21.p;
                            if (obj2 != za4Var) {
                                b21Var2.a = za4Var;
                                if (obj2 == e21.l) {
                                    Throwable l = b21Var2.c.l();
                                    int i3 = uoa.a;
                                    throw l;
                                }
                            } else {
                                fce.b("`hasNext()` has not been invoked");
                                obj2 = null;
                            }
                            bn4Var.a = an4Var2;
                            bn4Var.b = sq8Var;
                            bn4Var.c = b21Var2;
                            bn4Var.d = z;
                            bn4Var.f = 2;
                        }
                        return dx2Var;
                    }
                    z = bn4Var.d;
                    b21Var2 = bn4Var.c;
                    sq8Var = bn4Var.b;
                    an4Var2 = bn4Var.a;
                    d8i.b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (i != 0) {
            }
        } finally {
        }
        bn4Var = new bn4(jw2Var);
        Object obj3 = bn4Var.e;
        i = bn4Var.f;
        CancellationException cancellationException2 = null;
        dx2 dx2Var2 = dx2.a;
    }
}
