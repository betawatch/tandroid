// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class s93 {
    public final /* synthetic */ rr7 a;
    public final /* synthetic */ ji9 b;
    public final /* synthetic */ mi9 c;
    public final /* synthetic */ pa3 d;

    public s93(rr7 rr7Var, ji9 ji9Var, mi9 mi9Var, pa3 pa3Var) {
        this.a = rr7Var;
        this.b = ji9Var;
        this.c = mi9Var;
        this.d = pa3Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [rr7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(z83 z83Var, xy2 xy2Var) {
        r93 r93Var;
        int i;
        ji9 ji9Var;
        mi9 mi9Var;
        pa3 pa3Var;
        tr7 tr7Var;
        lx4 lx4Var;
        rr7 rr7Var;
        rr7 rr7Var2;
        mi9 mi9Var2;
        Object obj;
        try {
            if (xy2Var instanceof r93) {
                r93Var = (r93) xy2Var;
                int i2 = r93Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    r93Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = r93Var.f;
                    i = r93Var.n;
                    sz2 sz2Var = sz2.a;
                    if (i != 0) {
                        wzh.b(obj2);
                        r93Var.a = z83Var;
                        rr7 rr7Var3 = this.a;
                        r93Var.b = rr7Var3;
                        ji9Var = this.b;
                        r93Var.c = ji9Var;
                        mi9Var = this.c;
                        r93Var.d = mi9Var;
                        pa3Var = this.d;
                        r93Var.e = pa3Var;
                        r93Var.n = 1;
                        tr7Var = (tr7) rr7Var3;
                        lx4Var = z83Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = r93Var.c;
                                mi9Var2 = (mi9) r93Var.b;
                                rr7Var = (rr7) r93Var.a;
                                try {
                                    wzh.b(obj2);
                                    mi9Var2.a = obj;
                                    Object obj3 = mi9Var2.a;
                                    ((tr7) rr7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((tr7) rr7Var).f(null);
                                    throw th;
                                }
                            }
                            pa3Var = (pa3) r93Var.c;
                            mi9Var2 = (mi9) r93Var.b;
                            rr7Var2 = (rr7) r93Var.a;
                            try {
                                wzh.b(obj2);
                                if (!vy5.a(obj2, mi9Var2.a)) {
                                    rr7Var = rr7Var2;
                                    Object obj32 = mi9Var2.a;
                                    ((tr7) rr7Var).f(null);
                                    return obj32;
                                }
                                r93Var.a = rr7Var2;
                                r93Var.b = mi9Var2;
                                r93Var.c = obj2;
                                r93Var.n = 3;
                                if (pa3Var.i(obj2, false, r93Var) != sz2Var) {
                                    obj = obj2;
                                    rr7Var = rr7Var2;
                                    mi9Var2.a = obj;
                                    Object obj322 = mi9Var2.a;
                                    ((tr7) rr7Var).f(null);
                                    return obj322;
                                }
                                return sz2Var;
                            } catch (Throwable th2) {
                                th = th2;
                                rr7Var = rr7Var2;
                                ((tr7) rr7Var).f(null);
                                throw th;
                            }
                        }
                        pa3Var = r93Var.e;
                        mi9 mi9Var3 = r93Var.d;
                        ji9Var = (ji9) r93Var.c;
                        ?? r4 = (rr7) r93Var.b;
                        lx4 lx4Var2 = (lx4) r93Var.a;
                        wzh.b(obj2);
                        mi9Var = mi9Var3;
                        lx4Var = lx4Var2;
                        tr7Var = r4;
                    }
                    if (!ji9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = mi9Var.a;
                    r93Var.a = tr7Var;
                    r93Var.b = mi9Var;
                    r93Var.c = pa3Var;
                    r93Var.d = null;
                    r93Var.e = null;
                    r93Var.n = 2;
                    Object invoke = lx4Var.invoke(obj4, r93Var);
                    if (invoke != sz2Var) {
                        rr7Var2 = tr7Var;
                        obj2 = invoke;
                        mi9Var2 = mi9Var;
                        if (!vy5.a(obj2, mi9Var2.a)) {
                        }
                    }
                    return sz2Var;
                }
            }
            if (!ji9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            rr7Var = tr7Var;
            ((tr7) rr7Var).f(null);
            throw th;
        }
        r93Var = new r93(this, xy2Var);
        Object obj22 = r93Var.f;
        i = r93Var.n;
        sz2 sz2Var2 = sz2.a;
        if (i != 0) {
        }
    }
}
