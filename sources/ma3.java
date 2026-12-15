// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ma3 {
    public final /* synthetic */ eq7 a;
    public final /* synthetic */ ih9 b;
    public final /* synthetic */ lh9 c;
    public final /* synthetic */ jb3 d;

    public ma3(eq7 eq7Var, ih9 ih9Var, lh9 lh9Var, jb3 jb3Var) {
        this.a = eq7Var;
        this.b = ih9Var;
        this.c = lh9Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [eq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(t93 t93Var, rz2 rz2Var) {
        la3 la3Var;
        int i;
        ih9 ih9Var;
        lh9 lh9Var;
        jb3 jb3Var;
        gq7 gq7Var;
        ew4 ew4Var;
        eq7 eq7Var;
        eq7 eq7Var2;
        lh9 lh9Var2;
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
                        q8f.b(obj2);
                        la3Var.a = t93Var;
                        eq7 eq7Var3 = this.a;
                        la3Var.b = eq7Var3;
                        ih9Var = this.b;
                        la3Var.c = ih9Var;
                        lh9Var = this.c;
                        la3Var.d = lh9Var;
                        jb3Var = this.d;
                        la3Var.e = jb3Var;
                        la3Var.n = 1;
                        gq7Var = (gq7) eq7Var3;
                        ew4Var = t93Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    irb.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = la3Var.c;
                                lh9Var2 = (lh9) la3Var.b;
                                eq7Var = (eq7) la3Var.a;
                                try {
                                    q8f.b(obj2);
                                    lh9Var2.a = obj;
                                    Object obj3 = lh9Var2.a;
                                    ((gq7) eq7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((gq7) eq7Var).f(null);
                                    throw th;
                                }
                            }
                            jb3Var = (jb3) la3Var.c;
                            lh9Var2 = (lh9) la3Var.b;
                            eq7Var2 = (eq7) la3Var.a;
                            try {
                                q8f.b(obj2);
                                if (!by5.a(obj2, lh9Var2.a)) {
                                    eq7Var = eq7Var2;
                                    Object obj32 = lh9Var2.a;
                                    ((gq7) eq7Var).f(null);
                                    return obj32;
                                }
                                la3Var.a = eq7Var2;
                                la3Var.b = lh9Var2;
                                la3Var.c = obj2;
                                la3Var.n = 3;
                                if (jb3Var.i(obj2, false, la3Var) != m03Var) {
                                    obj = obj2;
                                    eq7Var = eq7Var2;
                                    lh9Var2.a = obj;
                                    Object obj322 = lh9Var2.a;
                                    ((gq7) eq7Var).f(null);
                                    return obj322;
                                }
                                return m03Var;
                            } catch (Throwable th2) {
                                th = th2;
                                eq7Var = eq7Var2;
                                ((gq7) eq7Var).f(null);
                                throw th;
                            }
                        }
                        jb3Var = la3Var.e;
                        lh9 lh9Var3 = la3Var.d;
                        ih9Var = (ih9) la3Var.c;
                        ?? r4 = (eq7) la3Var.b;
                        ew4 ew4Var2 = (ew4) la3Var.a;
                        q8f.b(obj2);
                        lh9Var = lh9Var3;
                        ew4Var = ew4Var2;
                        gq7Var = r4;
                    }
                    if (!ih9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = lh9Var.a;
                    la3Var.a = gq7Var;
                    la3Var.b = lh9Var;
                    la3Var.c = jb3Var;
                    la3Var.d = null;
                    la3Var.e = null;
                    la3Var.n = 2;
                    Object invoke = ew4Var.invoke(obj4, la3Var);
                    if (invoke != m03Var) {
                        eq7Var2 = gq7Var;
                        obj2 = invoke;
                        lh9Var2 = lh9Var;
                        if (!by5.a(obj2, lh9Var2.a)) {
                        }
                    }
                    return m03Var;
                }
            }
            if (!ih9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            eq7Var = gq7Var;
            ((gq7) eq7Var).f(null);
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
