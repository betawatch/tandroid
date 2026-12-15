// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ma3 {
    public final /* synthetic */ hq7 a;
    public final /* synthetic */ lh9 b;
    public final /* synthetic */ oh9 c;
    public final /* synthetic */ jb3 d;

    public ma3(hq7 hq7Var, lh9 lh9Var, oh9 oh9Var, jb3 jb3Var) {
        this.a = hq7Var;
        this.b = lh9Var;
        this.c = oh9Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [hq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(t93 t93Var, rz2 rz2Var) {
        la3 la3Var;
        int i;
        lh9 lh9Var;
        oh9 oh9Var;
        jb3 jb3Var;
        jq7 jq7Var;
        gw4 gw4Var;
        hq7 hq7Var;
        hq7 hq7Var2;
        oh9 oh9Var2;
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
                        a9f.b(obj2);
                        la3Var.a = t93Var;
                        hq7 hq7Var3 = this.a;
                        la3Var.b = hq7Var3;
                        lh9Var = this.b;
                        la3Var.c = lh9Var;
                        oh9Var = this.c;
                        la3Var.d = oh9Var;
                        jb3Var = this.d;
                        la3Var.e = jb3Var;
                        la3Var.n = 1;
                        jq7Var = (jq7) hq7Var3;
                        gw4Var = t93Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    prb.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = la3Var.c;
                                oh9Var2 = (oh9) la3Var.b;
                                hq7Var = (hq7) la3Var.a;
                                try {
                                    a9f.b(obj2);
                                    oh9Var2.a = obj;
                                    Object obj3 = oh9Var2.a;
                                    ((jq7) hq7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((jq7) hq7Var).f(null);
                                    throw th;
                                }
                            }
                            jb3Var = (jb3) la3Var.c;
                            oh9Var2 = (oh9) la3Var.b;
                            hq7Var2 = (hq7) la3Var.a;
                            try {
                                a9f.b(obj2);
                                if (!dy5.a(obj2, oh9Var2.a)) {
                                    hq7Var = hq7Var2;
                                    Object obj32 = oh9Var2.a;
                                    ((jq7) hq7Var).f(null);
                                    return obj32;
                                }
                                la3Var.a = hq7Var2;
                                la3Var.b = oh9Var2;
                                la3Var.c = obj2;
                                la3Var.n = 3;
                                if (jb3Var.i(obj2, false, la3Var) != m03Var) {
                                    obj = obj2;
                                    hq7Var = hq7Var2;
                                    oh9Var2.a = obj;
                                    Object obj322 = oh9Var2.a;
                                    ((jq7) hq7Var).f(null);
                                    return obj322;
                                }
                                return m03Var;
                            } catch (Throwable th2) {
                                th = th2;
                                hq7Var = hq7Var2;
                                ((jq7) hq7Var).f(null);
                                throw th;
                            }
                        }
                        jb3Var = la3Var.e;
                        oh9 oh9Var3 = la3Var.d;
                        lh9Var = (lh9) la3Var.c;
                        ?? r4 = (hq7) la3Var.b;
                        gw4 gw4Var2 = (gw4) la3Var.a;
                        a9f.b(obj2);
                        oh9Var = oh9Var3;
                        gw4Var = gw4Var2;
                        jq7Var = r4;
                    }
                    if (!lh9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = oh9Var.a;
                    la3Var.a = jq7Var;
                    la3Var.b = oh9Var;
                    la3Var.c = jb3Var;
                    la3Var.d = null;
                    la3Var.e = null;
                    la3Var.n = 2;
                    Object invoke = gw4Var.invoke(obj4, la3Var);
                    if (invoke != m03Var) {
                        hq7Var2 = jq7Var;
                        obj2 = invoke;
                        oh9Var2 = oh9Var;
                        if (!dy5.a(obj2, oh9Var2.a)) {
                        }
                    }
                    return m03Var;
                }
            }
            if (!lh9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            hq7Var = jq7Var;
            ((jq7) hq7Var).f(null);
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
