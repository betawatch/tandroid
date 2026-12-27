// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nc3 {
    public final /* synthetic */ cx7 a;
    public final /* synthetic */ xo9 b;
    public final /* synthetic */ ap9 c;
    public final /* synthetic */ kd3 d;

    public nc3(cx7 cx7Var, xo9 xo9Var, ap9 ap9Var, kd3 kd3Var) {
        this.a = cx7Var;
        this.b = xo9Var;
        this.c = ap9Var;
        this.d = kd3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0084, code lost:
    
        if (r10.d(r0) != r6) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a9 A[Catch: all -> 0x00c9, TRY_LEAVE, TryCatch #2 {all -> 0x00c9, blocks: (B:27:0x004b, B:28:0x00a1, B:30:0x00a9), top: B:26:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008a A[Catch: all -> 0x00d4, TRY_LEAVE, TryCatch #0 {all -> 0x00d4, blocks: (B:40:0x0086, B:42:0x008a, B:45:0x00cc, B:46:0x00d3), top: B:39:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cc A[Catch: all -> 0x00d4, TRY_ENTER, TryCatch #0 {all -> 0x00d4, blocks: (B:40:0x0086, B:42:0x008a, B:45:0x00cc, B:46:0x00d3), top: B:39:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r4v3, types: [cx7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ub3 ub3Var, p13 p13Var) {
        mc3 mc3Var;
        int i;
        xo9 xo9Var;
        ap9 ap9Var;
        kd3 kd3Var;
        ex7 ex7Var;
        j15 j15Var;
        cx7 cx7Var;
        cx7 cx7Var2;
        ap9 ap9Var2;
        Object obj;
        try {
            if (p13Var instanceof mc3) {
                mc3Var = (mc3) p13Var;
                int i2 = mc3Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    mc3Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = mc3Var.f;
                    i = mc3Var.n;
                    k23 k23Var = k23.a;
                    if (i != 0) {
                        c4h.b(obj2);
                        mc3Var.a = ub3Var;
                        cx7 cx7Var3 = this.a;
                        mc3Var.b = cx7Var3;
                        xo9Var = this.b;
                        mc3Var.c = xo9Var;
                        ap9Var = this.c;
                        mc3Var.d = ap9Var;
                        kd3Var = this.d;
                        mc3Var.e = kd3Var;
                        mc3Var.n = 1;
                        ex7Var = (ex7) cx7Var3;
                        j15Var = ub3Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = mc3Var.c;
                                ap9Var2 = (ap9) mc3Var.b;
                                cx7Var = (cx7) mc3Var.a;
                                try {
                                    c4h.b(obj2);
                                    ap9Var2.a = obj;
                                    Object obj3 = ap9Var2.a;
                                    ((ex7) cx7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((ex7) cx7Var).f(null);
                                    throw th;
                                }
                            }
                            kd3Var = (kd3) mc3Var.c;
                            ap9Var2 = (ap9) mc3Var.b;
                            cx7Var2 = (cx7) mc3Var.a;
                            try {
                                c4h.b(obj2);
                                if (!g46.a(obj2, ap9Var2.a)) {
                                    cx7Var = cx7Var2;
                                    Object obj32 = ap9Var2.a;
                                    ((ex7) cx7Var).f(null);
                                    return obj32;
                                }
                                mc3Var.a = cx7Var2;
                                mc3Var.b = ap9Var2;
                                mc3Var.c = obj2;
                                mc3Var.n = 3;
                                if (kd3Var.i(obj2, false, mc3Var) != k23Var) {
                                    obj = obj2;
                                    cx7Var = cx7Var2;
                                    ap9Var2.a = obj;
                                    Object obj322 = ap9Var2.a;
                                    ((ex7) cx7Var).f(null);
                                    return obj322;
                                }
                                return k23Var;
                            } catch (Throwable th2) {
                                th = th2;
                                cx7Var = cx7Var2;
                                ((ex7) cx7Var).f(null);
                                throw th;
                            }
                        }
                        kd3Var = mc3Var.e;
                        ap9 ap9Var3 = mc3Var.d;
                        xo9Var = (xo9) mc3Var.c;
                        ?? r4 = (cx7) mc3Var.b;
                        j15 j15Var2 = (j15) mc3Var.a;
                        c4h.b(obj2);
                        ap9Var = ap9Var3;
                        j15Var = j15Var2;
                        ex7Var = r4;
                    }
                    if (!xo9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = ap9Var.a;
                    mc3Var.a = ex7Var;
                    mc3Var.b = ap9Var;
                    mc3Var.c = kd3Var;
                    mc3Var.d = null;
                    mc3Var.e = null;
                    mc3Var.n = 2;
                    Object invoke = j15Var.invoke(obj4, mc3Var);
                    if (invoke != k23Var) {
                        cx7Var2 = ex7Var;
                        obj2 = invoke;
                        ap9Var2 = ap9Var;
                        if (!g46.a(obj2, ap9Var2.a)) {
                        }
                    }
                    return k23Var;
                }
            }
            if (!xo9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            cx7Var = ex7Var;
            ((ex7) cx7Var).f(null);
            throw th;
        }
        mc3Var = new mc3(this, p13Var);
        Object obj22 = mc3Var.f;
        i = mc3Var.n;
        k23 k23Var2 = k23.a;
        if (i != 0) {
        }
    }
}
