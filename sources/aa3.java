// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class aa3 {
    public final /* synthetic */ vp7 a;
    public final /* synthetic */ pg9 b;
    public final /* synthetic */ sg9 c;
    public final /* synthetic */ xa3 d;

    public aa3(vp7 vp7Var, pg9 pg9Var, sg9 sg9Var, xa3 xa3Var) {
        this.a = vp7Var;
        this.b = pg9Var;
        this.c = sg9Var;
        this.d = xa3Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [vp7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(h93 h93Var, hz2 hz2Var) {
        z93 z93Var;
        int i;
        pg9 pg9Var;
        sg9 sg9Var;
        xa3 xa3Var;
        xp7 xp7Var;
        tv4 tv4Var;
        vp7 vp7Var;
        vp7 vp7Var2;
        sg9 sg9Var2;
        Object obj;
        try {
            if (hz2Var instanceof z93) {
                z93Var = (z93) hz2Var;
                int i2 = z93Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    z93Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = z93Var.f;
                    i = z93Var.n;
                    c03 c03Var = c03.a;
                    if (i != 0) {
                        f7f.b(obj2);
                        z93Var.a = h93Var;
                        vp7 vp7Var3 = this.a;
                        z93Var.b = vp7Var3;
                        pg9Var = this.b;
                        z93Var.c = pg9Var;
                        sg9Var = this.c;
                        z93Var.d = sg9Var;
                        xa3Var = this.d;
                        z93Var.e = xa3Var;
                        z93Var.n = 1;
                        xp7Var = (xp7) vp7Var3;
                        tv4Var = h93Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = z93Var.c;
                                sg9Var2 = (sg9) z93Var.b;
                                vp7Var = (vp7) z93Var.a;
                                try {
                                    f7f.b(obj2);
                                    sg9Var2.a = obj;
                                    Object obj3 = sg9Var2.a;
                                    ((xp7) vp7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((xp7) vp7Var).f(null);
                                    throw th;
                                }
                            }
                            xa3Var = (xa3) z93Var.c;
                            sg9Var2 = (sg9) z93Var.b;
                            vp7Var2 = (vp7) z93Var.a;
                            try {
                                f7f.b(obj2);
                                if (!hx5.a(obj2, sg9Var2.a)) {
                                    vp7Var = vp7Var2;
                                    Object obj32 = sg9Var2.a;
                                    ((xp7) vp7Var).f(null);
                                    return obj32;
                                }
                                z93Var.a = vp7Var2;
                                z93Var.b = sg9Var2;
                                z93Var.c = obj2;
                                z93Var.n = 3;
                                if (xa3Var.i(obj2, false, z93Var) != c03Var) {
                                    obj = obj2;
                                    vp7Var = vp7Var2;
                                    sg9Var2.a = obj;
                                    Object obj322 = sg9Var2.a;
                                    ((xp7) vp7Var).f(null);
                                    return obj322;
                                }
                                return c03Var;
                            } catch (Throwable th2) {
                                th = th2;
                                vp7Var = vp7Var2;
                                ((xp7) vp7Var).f(null);
                                throw th;
                            }
                        }
                        xa3Var = z93Var.e;
                        sg9 sg9Var3 = z93Var.d;
                        pg9Var = (pg9) z93Var.c;
                        ?? r4 = (vp7) z93Var.b;
                        tv4 tv4Var2 = (tv4) z93Var.a;
                        f7f.b(obj2);
                        sg9Var = sg9Var3;
                        tv4Var = tv4Var2;
                        xp7Var = r4;
                    }
                    if (!pg9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = sg9Var.a;
                    z93Var.a = xp7Var;
                    z93Var.b = sg9Var;
                    z93Var.c = xa3Var;
                    z93Var.d = null;
                    z93Var.e = null;
                    z93Var.n = 2;
                    Object invoke = tv4Var.invoke(obj4, z93Var);
                    if (invoke != c03Var) {
                        vp7Var2 = xp7Var;
                        obj2 = invoke;
                        sg9Var2 = sg9Var;
                        if (!hx5.a(obj2, sg9Var2.a)) {
                        }
                    }
                    return c03Var;
                }
            }
            if (!pg9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            vp7Var = xp7Var;
            ((xp7) vp7Var).f(null);
            throw th;
        }
        z93Var = new z93(this, hz2Var);
        Object obj22 = z93Var.f;
        i = z93Var.n;
        c03 c03Var2 = c03.a;
        if (i != 0) {
        }
    }
}
