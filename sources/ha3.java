// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ha3 {
    public final /* synthetic */ mr7 a;
    public final /* synthetic */ jj9 b;
    public final /* synthetic */ mj9 c;
    public final /* synthetic */ eb3 d;

    public ha3(mr7 mr7Var, jj9 jj9Var, mj9 mj9Var, eb3 eb3Var) {
        this.a = mr7Var;
        this.b = jj9Var;
        this.c = mj9Var;
        this.d = eb3Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [mr7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(o93 o93Var, oz2 oz2Var) {
        ga3 ga3Var;
        int i;
        jj9 jj9Var;
        mj9 mj9Var;
        eb3 eb3Var;
        or7 or7Var;
        ow4 ow4Var;
        mr7 mr7Var;
        mr7 mr7Var2;
        mj9 mj9Var2;
        Object obj;
        try {
            if (oz2Var instanceof ga3) {
                ga3Var = (ga3) oz2Var;
                int i2 = ga3Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    ga3Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = ga3Var.f;
                    i = ga3Var.n;
                    j03 j03Var = j03.a;
                    if (i != 0) {
                        icf.b(obj2);
                        ga3Var.a = o93Var;
                        mr7 mr7Var3 = this.a;
                        ga3Var.b = mr7Var3;
                        jj9Var = this.b;
                        ga3Var.c = jj9Var;
                        mj9Var = this.c;
                        ga3Var.d = mj9Var;
                        eb3Var = this.d;
                        ga3Var.e = eb3Var;
                        ga3Var.n = 1;
                        or7Var = (or7) mr7Var3;
                        ow4Var = o93Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    cub.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = ga3Var.c;
                                mj9Var2 = (mj9) ga3Var.b;
                                mr7Var = (mr7) ga3Var.a;
                                try {
                                    icf.b(obj2);
                                    mj9Var2.a = obj;
                                    Object obj3 = mj9Var2.a;
                                    ((or7) mr7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((or7) mr7Var).f(null);
                                    throw th;
                                }
                            }
                            eb3Var = (eb3) ga3Var.c;
                            mj9Var2 = (mj9) ga3Var.b;
                            mr7Var2 = (mr7) ga3Var.a;
                            try {
                                icf.b(obj2);
                                if (!ry5.a(obj2, mj9Var2.a)) {
                                    mr7Var = mr7Var2;
                                    Object obj32 = mj9Var2.a;
                                    ((or7) mr7Var).f(null);
                                    return obj32;
                                }
                                ga3Var.a = mr7Var2;
                                ga3Var.b = mj9Var2;
                                ga3Var.c = obj2;
                                ga3Var.n = 3;
                                if (eb3Var.i(obj2, false, ga3Var) != j03Var) {
                                    obj = obj2;
                                    mr7Var = mr7Var2;
                                    mj9Var2.a = obj;
                                    Object obj322 = mj9Var2.a;
                                    ((or7) mr7Var).f(null);
                                    return obj322;
                                }
                                return j03Var;
                            } catch (Throwable th2) {
                                th = th2;
                                mr7Var = mr7Var2;
                                ((or7) mr7Var).f(null);
                                throw th;
                            }
                        }
                        eb3Var = ga3Var.e;
                        mj9 mj9Var3 = ga3Var.d;
                        jj9Var = (jj9) ga3Var.c;
                        ?? r4 = (mr7) ga3Var.b;
                        ow4 ow4Var2 = (ow4) ga3Var.a;
                        icf.b(obj2);
                        mj9Var = mj9Var3;
                        ow4Var = ow4Var2;
                        or7Var = r4;
                    }
                    if (!jj9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = mj9Var.a;
                    ga3Var.a = or7Var;
                    ga3Var.b = mj9Var;
                    ga3Var.c = eb3Var;
                    ga3Var.d = null;
                    ga3Var.e = null;
                    ga3Var.n = 2;
                    Object invoke = ow4Var.invoke(obj4, ga3Var);
                    if (invoke != j03Var) {
                        mr7Var2 = or7Var;
                        obj2 = invoke;
                        mj9Var2 = mj9Var;
                        if (!ry5.a(obj2, mj9Var2.a)) {
                        }
                    }
                    return j03Var;
                }
            }
            if (!jj9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            mr7Var = or7Var;
            ((or7) mr7Var).f(null);
            throw th;
        }
        ga3Var = new ga3(this, oz2Var);
        Object obj22 = ga3Var.f;
        i = ga3Var.n;
        j03 j03Var2 = j03.a;
        if (i != 0) {
        }
    }
}
