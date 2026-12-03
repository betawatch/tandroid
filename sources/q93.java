// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class q93 {
    public final /* synthetic */ wn7 a;
    public final /* synthetic */ vd9 b;
    public final /* synthetic */ yd9 c;
    public final /* synthetic */ na3 d;

    public q93(wn7 wn7Var, vd9 vd9Var, yd9 yd9Var, na3 na3Var) {
        this.a = wn7Var;
        this.b = vd9Var;
        this.c = yd9Var;
        this.d = na3Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [wn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(x83 x83Var, xy2 xy2Var) {
        p93 p93Var;
        int i;
        vd9 vd9Var;
        yd9 yd9Var;
        na3 na3Var;
        yn7 yn7Var;
        zu4 zu4Var;
        wn7 wn7Var;
        wn7 wn7Var2;
        yd9 yd9Var2;
        Object obj;
        try {
            if (xy2Var instanceof p93) {
                p93Var = (p93) xy2Var;
                int i2 = p93Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    p93Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = p93Var.f;
                    i = p93Var.n;
                    sz2 sz2Var = sz2.a;
                    if (i != 0) {
                        j4f.b(obj2);
                        p93Var.a = x83Var;
                        wn7 wn7Var3 = this.a;
                        p93Var.b = wn7Var3;
                        vd9Var = this.b;
                        p93Var.c = vd9Var;
                        yd9Var = this.c;
                        p93Var.d = yd9Var;
                        na3Var = this.d;
                        p93Var.e = na3Var;
                        p93Var.n = 1;
                        yn7Var = (yn7) wn7Var3;
                        zu4Var = x83Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = p93Var.c;
                                yd9Var2 = (yd9) p93Var.b;
                                wn7Var = (wn7) p93Var.a;
                                try {
                                    j4f.b(obj2);
                                    yd9Var2.a = obj;
                                    Object obj3 = yd9Var2.a;
                                    ((yn7) wn7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((yn7) wn7Var).f(null);
                                    throw th;
                                }
                            }
                            na3Var = (na3) p93Var.c;
                            yd9Var2 = (yd9) p93Var.b;
                            wn7Var2 = (wn7) p93Var.a;
                            try {
                                j4f.b(obj2);
                                if (!ov5.a(obj2, yd9Var2.a)) {
                                    wn7Var = wn7Var2;
                                    Object obj32 = yd9Var2.a;
                                    ((yn7) wn7Var).f(null);
                                    return obj32;
                                }
                                p93Var.a = wn7Var2;
                                p93Var.b = yd9Var2;
                                p93Var.c = obj2;
                                p93Var.n = 3;
                                if (na3Var.i(obj2, false, p93Var) != sz2Var) {
                                    obj = obj2;
                                    wn7Var = wn7Var2;
                                    yd9Var2.a = obj;
                                    Object obj322 = yd9Var2.a;
                                    ((yn7) wn7Var).f(null);
                                    return obj322;
                                }
                                return sz2Var;
                            } catch (Throwable th2) {
                                th = th2;
                                wn7Var = wn7Var2;
                                ((yn7) wn7Var).f(null);
                                throw th;
                            }
                        }
                        na3Var = p93Var.e;
                        yd9 yd9Var3 = p93Var.d;
                        vd9Var = (vd9) p93Var.c;
                        ?? r4 = (wn7) p93Var.b;
                        zu4 zu4Var2 = (zu4) p93Var.a;
                        j4f.b(obj2);
                        yd9Var = yd9Var3;
                        zu4Var = zu4Var2;
                        yn7Var = r4;
                    }
                    if (!vd9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = yd9Var.a;
                    p93Var.a = yn7Var;
                    p93Var.b = yd9Var;
                    p93Var.c = na3Var;
                    p93Var.d = null;
                    p93Var.e = null;
                    p93Var.n = 2;
                    Object invoke = zu4Var.invoke(obj4, p93Var);
                    if (invoke != sz2Var) {
                        wn7Var2 = yn7Var;
                        obj2 = invoke;
                        yd9Var2 = yd9Var;
                        if (!ov5.a(obj2, yd9Var2.a)) {
                        }
                    }
                    return sz2Var;
                }
            }
            if (!vd9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            wn7Var = yn7Var;
            ((yn7) wn7Var).f(null);
            throw th;
        }
        p93Var = new p93(this, xy2Var);
        Object obj22 = p93Var.f;
        i = p93Var.n;
        sz2 sz2Var2 = sz2.a;
        if (i != 0) {
        }
    }
}
