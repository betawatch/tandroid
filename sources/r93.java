// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class r93 {
    public final /* synthetic */ xn7 a;
    public final /* synthetic */ wd9 b;
    public final /* synthetic */ zd9 c;
    public final /* synthetic */ oa3 d;

    public r93(xn7 xn7Var, wd9 wd9Var, zd9 zd9Var, oa3 oa3Var) {
        this.a = xn7Var;
        this.b = wd9Var;
        this.c = zd9Var;
        this.d = oa3Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [xn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(y83 y83Var, yy2 yy2Var) {
        q93 q93Var;
        int i;
        wd9 wd9Var;
        zd9 zd9Var;
        oa3 oa3Var;
        zn7 zn7Var;
        bv4 bv4Var;
        xn7 xn7Var;
        xn7 xn7Var2;
        zd9 zd9Var2;
        Object obj;
        try {
            if (yy2Var instanceof q93) {
                q93Var = (q93) yy2Var;
                int i2 = q93Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    q93Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = q93Var.f;
                    i = q93Var.n;
                    tz2 tz2Var = tz2.a;
                    if (i != 0) {
                        j4f.b(obj2);
                        q93Var.a = y83Var;
                        xn7 xn7Var3 = this.a;
                        q93Var.b = xn7Var3;
                        wd9Var = this.b;
                        q93Var.c = wd9Var;
                        zd9Var = this.c;
                        q93Var.d = zd9Var;
                        oa3Var = this.d;
                        q93Var.e = oa3Var;
                        q93Var.n = 1;
                        zn7Var = (zn7) xn7Var3;
                        bv4Var = y83Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    knb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = q93Var.c;
                                zd9Var2 = (zd9) q93Var.b;
                                xn7Var = (xn7) q93Var.a;
                                try {
                                    j4f.b(obj2);
                                    zd9Var2.a = obj;
                                    Object obj3 = zd9Var2.a;
                                    ((zn7) xn7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((zn7) xn7Var).f(null);
                                    throw th;
                                }
                            }
                            oa3Var = (oa3) q93Var.c;
                            zd9Var2 = (zd9) q93Var.b;
                            xn7Var2 = (xn7) q93Var.a;
                            try {
                                j4f.b(obj2);
                                if (!qv5.a(obj2, zd9Var2.a)) {
                                    xn7Var = xn7Var2;
                                    Object obj32 = zd9Var2.a;
                                    ((zn7) xn7Var).f(null);
                                    return obj32;
                                }
                                q93Var.a = xn7Var2;
                                q93Var.b = zd9Var2;
                                q93Var.c = obj2;
                                q93Var.n = 3;
                                if (oa3Var.i(obj2, false, q93Var) != tz2Var) {
                                    obj = obj2;
                                    xn7Var = xn7Var2;
                                    zd9Var2.a = obj;
                                    Object obj322 = zd9Var2.a;
                                    ((zn7) xn7Var).f(null);
                                    return obj322;
                                }
                                return tz2Var;
                            } catch (Throwable th2) {
                                th = th2;
                                xn7Var = xn7Var2;
                                ((zn7) xn7Var).f(null);
                                throw th;
                            }
                        }
                        oa3Var = q93Var.e;
                        zd9 zd9Var3 = q93Var.d;
                        wd9Var = (wd9) q93Var.c;
                        ?? r4 = (xn7) q93Var.b;
                        bv4 bv4Var2 = (bv4) q93Var.a;
                        j4f.b(obj2);
                        zd9Var = zd9Var3;
                        bv4Var = bv4Var2;
                        zn7Var = r4;
                    }
                    if (!wd9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = zd9Var.a;
                    q93Var.a = zn7Var;
                    q93Var.b = zd9Var;
                    q93Var.c = oa3Var;
                    q93Var.d = null;
                    q93Var.e = null;
                    q93Var.n = 2;
                    Object invoke = bv4Var.invoke(obj4, q93Var);
                    if (invoke != tz2Var) {
                        xn7Var2 = zn7Var;
                        obj2 = invoke;
                        zd9Var2 = zd9Var;
                        if (!qv5.a(obj2, zd9Var2.a)) {
                        }
                    }
                    return tz2Var;
                }
            }
            if (!wd9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            xn7Var = zn7Var;
            ((zn7) xn7Var).f(null);
            throw th;
        }
        q93Var = new q93(this, yy2Var);
        Object obj22 = q93Var.f;
        i = q93Var.n;
        tz2 tz2Var2 = tz2.a;
        if (i != 0) {
        }
    }
}
