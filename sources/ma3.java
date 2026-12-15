// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ma3 {
    public final /* synthetic */ kq7 a;
    public final /* synthetic */ oh9 b;
    public final /* synthetic */ rh9 c;
    public final /* synthetic */ jb3 d;

    public ma3(kq7 kq7Var, oh9 oh9Var, rh9 rh9Var, jb3 jb3Var) {
        this.a = kq7Var;
        this.b = oh9Var;
        this.c = rh9Var;
        this.d = jb3Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [kq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(t93 t93Var, rz2 rz2Var) {
        la3 la3Var;
        int i;
        oh9 oh9Var;
        rh9 rh9Var;
        jb3 jb3Var;
        mq7 mq7Var;
        jw4 jw4Var;
        kq7 kq7Var;
        kq7 kq7Var2;
        rh9 rh9Var2;
        Object obj;
        try {
            if (rz2Var instanceof la3) {
                la3Var = (la3) rz2Var;
                int i2 = la3Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    la3Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = la3Var.f;
                    i = la3Var.n;
                    m03 m03Var = m03.a;
                    if (i != 0) {
                        e9f.b(obj2);
                        la3Var.a = t93Var;
                        kq7 kq7Var3 = this.a;
                        la3Var.b = kq7Var3;
                        oh9Var = this.b;
                        la3Var.c = oh9Var;
                        rh9Var = this.c;
                        la3Var.d = rh9Var;
                        jb3Var = this.d;
                        la3Var.e = jb3Var;
                        la3Var.n = 1;
                        mq7Var = (mq7) kq7Var3;
                        jw4Var = t93Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = la3Var.c;
                                rh9Var2 = (rh9) la3Var.b;
                                kq7Var = (kq7) la3Var.a;
                                try {
                                    e9f.b(obj2);
                                    rh9Var2.a = obj;
                                    Object obj3 = rh9Var2.a;
                                    ((mq7) kq7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((mq7) kq7Var).f(null);
                                    throw th;
                                }
                            }
                            jb3Var = (jb3) la3Var.c;
                            rh9Var2 = (rh9) la3Var.b;
                            kq7Var2 = (kq7) la3Var.a;
                            try {
                                e9f.b(obj2);
                                if (!gy5.a(obj2, rh9Var2.a)) {
                                    kq7Var = kq7Var2;
                                    Object obj32 = rh9Var2.a;
                                    ((mq7) kq7Var).f(null);
                                    return obj32;
                                }
                                la3Var.a = kq7Var2;
                                la3Var.b = rh9Var2;
                                la3Var.c = obj2;
                                la3Var.n = 3;
                                if (jb3Var.i(obj2, false, la3Var) != m03Var) {
                                    obj = obj2;
                                    kq7Var = kq7Var2;
                                    rh9Var2.a = obj;
                                    Object obj322 = rh9Var2.a;
                                    ((mq7) kq7Var).f(null);
                                    return obj322;
                                }
                                return m03Var;
                            } catch (Throwable th2) {
                                th = th2;
                                kq7Var = kq7Var2;
                                ((mq7) kq7Var).f(null);
                                throw th;
                            }
                        }
                        jb3Var = la3Var.e;
                        rh9 rh9Var3 = la3Var.d;
                        oh9Var = (oh9) la3Var.c;
                        ?? r4 = (kq7) la3Var.b;
                        jw4 jw4Var2 = (jw4) la3Var.a;
                        e9f.b(obj2);
                        rh9Var = rh9Var3;
                        jw4Var = jw4Var2;
                        mq7Var = r4;
                    }
                    if (!oh9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = rh9Var.a;
                    la3Var.a = mq7Var;
                    la3Var.b = rh9Var;
                    la3Var.c = jb3Var;
                    la3Var.d = null;
                    la3Var.e = null;
                    la3Var.n = 2;
                    Object invoke = jw4Var.invoke(obj4, la3Var);
                    if (invoke != m03Var) {
                        kq7Var2 = mq7Var;
                        obj2 = invoke;
                        rh9Var2 = rh9Var;
                        if (!gy5.a(obj2, rh9Var2.a)) {
                        }
                    }
                    return m03Var;
                }
            }
            if (!oh9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            kq7Var = mq7Var;
            ((mq7) kq7Var).f(null);
            throw th;
        }
        la3Var = new la3(this, rz2Var);
        Object obj22 = la3Var.f;
        i = la3Var.n;
        m03 m03Var2 = m03.a;
        if (i != 0) {
        }
    }
}
