// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class d83 {
    public final /* synthetic */ hm7 a;
    public final /* synthetic */ bc9 b;
    public final /* synthetic */ ec9 c;
    public final /* synthetic */ a93 d;

    public d83(hm7 hm7Var, bc9 bc9Var, ec9 ec9Var, a93 a93Var) {
        this.a = hm7Var;
        this.b = bc9Var;
        this.c = ec9Var;
        this.d = a93Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [hm7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(k73 k73Var, lx2 lx2Var) {
        c83 c83Var;
        int i;
        bc9 bc9Var;
        ec9 ec9Var;
        a93 a93Var;
        jm7 jm7Var;
        kt4 kt4Var;
        hm7 hm7Var;
        hm7 hm7Var2;
        ec9 ec9Var2;
        Object obj;
        try {
            if (lx2Var instanceof c83) {
                c83Var = (c83) lx2Var;
                int i2 = c83Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    c83Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = c83Var.f;
                    i = c83Var.n;
                    gy2 gy2Var = gy2.a;
                    if (i != 0) {
                        e2f.b(obj2);
                        c83Var.a = k73Var;
                        hm7 hm7Var3 = this.a;
                        c83Var.b = hm7Var3;
                        bc9Var = this.b;
                        c83Var.c = bc9Var;
                        ec9Var = this.c;
                        c83Var.d = ec9Var;
                        a93Var = this.d;
                        c83Var.e = a93Var;
                        c83Var.n = 1;
                        jm7Var = (jm7) hm7Var3;
                        kt4Var = k73Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    llb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = c83Var.c;
                                ec9Var2 = (ec9) c83Var.b;
                                hm7Var = (hm7) c83Var.a;
                                try {
                                    e2f.b(obj2);
                                    ec9Var2.a = obj;
                                    Object obj3 = ec9Var2.a;
                                    ((jm7) hm7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((jm7) hm7Var).f(null);
                                    throw th;
                                }
                            }
                            a93Var = (a93) c83Var.c;
                            ec9Var2 = (ec9) c83Var.b;
                            hm7Var2 = (hm7) c83Var.a;
                            try {
                                e2f.b(obj2);
                                if (!xt5.a(obj2, ec9Var2.a)) {
                                    hm7Var = hm7Var2;
                                    Object obj32 = ec9Var2.a;
                                    ((jm7) hm7Var).f(null);
                                    return obj32;
                                }
                                c83Var.a = hm7Var2;
                                c83Var.b = ec9Var2;
                                c83Var.c = obj2;
                                c83Var.n = 3;
                                if (a93Var.i(obj2, false, c83Var) != gy2Var) {
                                    obj = obj2;
                                    hm7Var = hm7Var2;
                                    ec9Var2.a = obj;
                                    Object obj322 = ec9Var2.a;
                                    ((jm7) hm7Var).f(null);
                                    return obj322;
                                }
                                return gy2Var;
                            } catch (Throwable th2) {
                                th = th2;
                                hm7Var = hm7Var2;
                                ((jm7) hm7Var).f(null);
                                throw th;
                            }
                        }
                        a93Var = c83Var.e;
                        ec9 ec9Var3 = c83Var.d;
                        bc9Var = (bc9) c83Var.c;
                        ?? r4 = (hm7) c83Var.b;
                        kt4 kt4Var2 = (kt4) c83Var.a;
                        e2f.b(obj2);
                        ec9Var = ec9Var3;
                        kt4Var = kt4Var2;
                        jm7Var = r4;
                    }
                    if (!bc9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = ec9Var.a;
                    c83Var.a = jm7Var;
                    c83Var.b = ec9Var;
                    c83Var.c = a93Var;
                    c83Var.d = null;
                    c83Var.e = null;
                    c83Var.n = 2;
                    Object invoke = kt4Var.invoke(obj4, c83Var);
                    if (invoke != gy2Var) {
                        hm7Var2 = jm7Var;
                        obj2 = invoke;
                        ec9Var2 = ec9Var;
                        if (!xt5.a(obj2, ec9Var2.a)) {
                        }
                    }
                    return gy2Var;
                }
            }
            if (!bc9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            hm7Var = jm7Var;
            ((jm7) hm7Var).f(null);
            throw th;
        }
        c83Var = new c83(this, lx2Var);
        Object obj22 = c83Var.f;
        i = c83Var.n;
        gy2 gy2Var2 = gy2.a;
        if (i != 0) {
        }
    }
}
