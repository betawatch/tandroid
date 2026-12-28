// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class r93 {
    public final /* synthetic */ mq7 a;
    public final /* synthetic */ rg9 b;
    public final /* synthetic */ ug9 c;
    public final /* synthetic */ oa3 d;

    public r93(mq7 mq7Var, rg9 rg9Var, ug9 ug9Var, oa3 oa3Var) {
        this.a = mq7Var;
        this.b = rg9Var;
        this.c = ug9Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [mq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(y83 y83Var, vy2 vy2Var) {
        q93 q93Var;
        int i;
        rg9 rg9Var;
        ug9 ug9Var;
        oa3 oa3Var;
        oq7 oq7Var;
        kx4 kx4Var;
        mq7 mq7Var;
        mq7 mq7Var2;
        ug9 ug9Var2;
        Object obj;
        try {
            if (vy2Var instanceof q93) {
                q93Var = (q93) vy2Var;
                int i2 = q93Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    q93Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = q93Var.f;
                    i = q93Var.n;
                    qz2 qz2Var = qz2.a;
                    if (i != 0) {
                        gwh.b(obj2);
                        q93Var.a = y83Var;
                        mq7 mq7Var3 = this.a;
                        q93Var.b = mq7Var3;
                        rg9Var = this.b;
                        q93Var.c = rg9Var;
                        ug9Var = this.c;
                        q93Var.d = ug9Var;
                        oa3Var = this.d;
                        q93Var.e = oa3Var;
                        q93Var.n = 1;
                        oq7Var = (oq7) mq7Var3;
                        kx4Var = y83Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    vce.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = q93Var.c;
                                ug9Var2 = (ug9) q93Var.b;
                                mq7Var = (mq7) q93Var.a;
                                try {
                                    gwh.b(obj2);
                                    ug9Var2.a = obj;
                                    Object obj3 = ug9Var2.a;
                                    ((oq7) mq7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((oq7) mq7Var).f(null);
                                    throw th;
                                }
                            }
                            oa3Var = (oa3) q93Var.c;
                            ug9Var2 = (ug9) q93Var.b;
                            mq7Var2 = (mq7) q93Var.a;
                            try {
                                gwh.b(obj2);
                                if (!uy5.a(obj2, ug9Var2.a)) {
                                    mq7Var = mq7Var2;
                                    Object obj32 = ug9Var2.a;
                                    ((oq7) mq7Var).f(null);
                                    return obj32;
                                }
                                q93Var.a = mq7Var2;
                                q93Var.b = ug9Var2;
                                q93Var.c = obj2;
                                q93Var.n = 3;
                                if (oa3Var.i(obj2, false, q93Var) != qz2Var) {
                                    obj = obj2;
                                    mq7Var = mq7Var2;
                                    ug9Var2.a = obj;
                                    Object obj322 = ug9Var2.a;
                                    ((oq7) mq7Var).f(null);
                                    return obj322;
                                }
                                return qz2Var;
                            } catch (Throwable th2) {
                                th = th2;
                                mq7Var = mq7Var2;
                                ((oq7) mq7Var).f(null);
                                throw th;
                            }
                        }
                        oa3Var = q93Var.e;
                        ug9 ug9Var3 = q93Var.d;
                        rg9Var = (rg9) q93Var.c;
                        ?? r4 = (mq7) q93Var.b;
                        kx4 kx4Var2 = (kx4) q93Var.a;
                        gwh.b(obj2);
                        ug9Var = ug9Var3;
                        kx4Var = kx4Var2;
                        oq7Var = r4;
                    }
                    if (!rg9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = ug9Var.a;
                    q93Var.a = oq7Var;
                    q93Var.b = ug9Var;
                    q93Var.c = oa3Var;
                    q93Var.d = null;
                    q93Var.e = null;
                    q93Var.n = 2;
                    Object invoke = kx4Var.invoke(obj4, q93Var);
                    if (invoke != qz2Var) {
                        mq7Var2 = oq7Var;
                        obj2 = invoke;
                        ug9Var2 = ug9Var;
                        if (!uy5.a(obj2, ug9Var2.a)) {
                        }
                    }
                    return qz2Var;
                }
            }
            if (!rg9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            mq7Var = oq7Var;
            ((oq7) mq7Var).f(null);
            throw th;
        }
        q93Var = new q93(this, vy2Var);
        Object obj22 = q93Var.f;
        i = q93Var.n;
        qz2 qz2Var2 = qz2.a;
        if (i != 0) {
        }
    }
}
