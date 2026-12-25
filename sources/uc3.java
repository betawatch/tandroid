// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class uc3 {
    public final /* synthetic */ gx7 a;
    public final /* synthetic */ cp9 b;
    public final /* synthetic */ fp9 c;
    public final /* synthetic */ rd3 d;

    public uc3(gx7 gx7Var, cp9 cp9Var, fp9 fp9Var, rd3 rd3Var) {
        this.a = gx7Var;
        this.b = cp9Var;
        this.c = fp9Var;
        this.d = rd3Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [gx7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bc3 bc3Var, w13 w13Var) {
        tc3 tc3Var;
        int i;
        cp9 cp9Var;
        fp9 fp9Var;
        rd3 rd3Var;
        ix7 ix7Var;
        o15 o15Var;
        gx7 gx7Var;
        gx7 gx7Var2;
        fp9 fp9Var2;
        Object obj;
        try {
            if (w13Var instanceof tc3) {
                tc3Var = (tc3) w13Var;
                int i2 = tc3Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    tc3Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = tc3Var.f;
                    i = tc3Var.n;
                    r23 r23Var = r23.a;
                    if (i != 0) {
                        blf.b(obj2);
                        tc3Var.a = bc3Var;
                        gx7 gx7Var3 = this.a;
                        tc3Var.b = gx7Var3;
                        cp9Var = this.b;
                        tc3Var.c = cp9Var;
                        fp9Var = this.c;
                        tc3Var.d = fp9Var;
                        rd3Var = this.d;
                        tc3Var.e = rd3Var;
                        tc3Var.n = 1;
                        ix7Var = (ix7) gx7Var3;
                        o15Var = bc3Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    qac.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = tc3Var.c;
                                fp9Var2 = (fp9) tc3Var.b;
                                gx7Var = (gx7) tc3Var.a;
                                try {
                                    blf.b(obj2);
                                    fp9Var2.a = obj;
                                    Object obj3 = fp9Var2.a;
                                    ((ix7) gx7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((ix7) gx7Var).f(null);
                                    throw th;
                                }
                            }
                            rd3Var = (rd3) tc3Var.c;
                            fp9Var2 = (fp9) tc3Var.b;
                            gx7Var2 = (gx7) tc3Var.a;
                            try {
                                blf.b(obj2);
                                if (!n46.a(obj2, fp9Var2.a)) {
                                    gx7Var = gx7Var2;
                                    Object obj32 = fp9Var2.a;
                                    ((ix7) gx7Var).f(null);
                                    return obj32;
                                }
                                tc3Var.a = gx7Var2;
                                tc3Var.b = fp9Var2;
                                tc3Var.c = obj2;
                                tc3Var.n = 3;
                                if (rd3Var.i(obj2, false, tc3Var) != r23Var) {
                                    obj = obj2;
                                    gx7Var = gx7Var2;
                                    fp9Var2.a = obj;
                                    Object obj322 = fp9Var2.a;
                                    ((ix7) gx7Var).f(null);
                                    return obj322;
                                }
                                return r23Var;
                            } catch (Throwable th2) {
                                th = th2;
                                gx7Var = gx7Var2;
                                ((ix7) gx7Var).f(null);
                                throw th;
                            }
                        }
                        rd3Var = tc3Var.e;
                        fp9 fp9Var3 = tc3Var.d;
                        cp9Var = (cp9) tc3Var.c;
                        ?? r4 = (gx7) tc3Var.b;
                        o15 o15Var2 = (o15) tc3Var.a;
                        blf.b(obj2);
                        fp9Var = fp9Var3;
                        o15Var = o15Var2;
                        ix7Var = r4;
                    }
                    if (!cp9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = fp9Var.a;
                    tc3Var.a = ix7Var;
                    tc3Var.b = fp9Var;
                    tc3Var.c = rd3Var;
                    tc3Var.d = null;
                    tc3Var.e = null;
                    tc3Var.n = 2;
                    Object invoke = o15Var.invoke(obj4, tc3Var);
                    if (invoke != r23Var) {
                        gx7Var2 = ix7Var;
                        obj2 = invoke;
                        fp9Var2 = fp9Var;
                        if (!n46.a(obj2, fp9Var2.a)) {
                        }
                    }
                    return r23Var;
                }
            }
            if (!cp9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            gx7Var = ix7Var;
            ((ix7) gx7Var).f(null);
            throw th;
        }
        tc3Var = new tc3(this, w13Var);
        Object obj22 = tc3Var.f;
        i = tc3Var.n;
        r23 r23Var2 = r23.a;
        if (i != 0) {
        }
    }
}
