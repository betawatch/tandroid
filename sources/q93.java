// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class q93 {
    public final /* synthetic */ io7 a;
    public final /* synthetic */ bf9 b;
    public final /* synthetic */ ef9 c;
    public final /* synthetic */ na3 d;

    public q93(io7 io7Var, bf9 bf9Var, ef9 ef9Var, na3 na3Var) {
        this.a = io7Var;
        this.b = bf9Var;
        this.c = ef9Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [io7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(x83 x83Var, xy2 xy2Var) {
        p93 p93Var;
        int i;
        bf9 bf9Var;
        ef9 ef9Var;
        na3 na3Var;
        ko7 ko7Var;
        jv4 jv4Var;
        io7 io7Var;
        io7 io7Var2;
        ef9 ef9Var2;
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
                        e6f.b(obj2);
                        p93Var.a = x83Var;
                        io7 io7Var3 = this.a;
                        p93Var.b = io7Var3;
                        bf9Var = this.b;
                        p93Var.c = bf9Var;
                        ef9Var = this.c;
                        p93Var.d = ef9Var;
                        na3Var = this.d;
                        p93Var.e = na3Var;
                        p93Var.n = 1;
                        ko7Var = (ko7) io7Var3;
                        jv4Var = x83Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    xob.c("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = p93Var.c;
                                ef9Var2 = (ef9) p93Var.b;
                                io7Var = (io7) p93Var.a;
                                try {
                                    e6f.b(obj2);
                                    ef9Var2.a = obj;
                                    Object obj3 = ef9Var2.a;
                                    ((ko7) io7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((ko7) io7Var).f(null);
                                    throw th;
                                }
                            }
                            na3Var = (na3) p93Var.c;
                            ef9Var2 = (ef9) p93Var.b;
                            io7Var2 = (io7) p93Var.a;
                            try {
                                e6f.b(obj2);
                                if (!yv5.a(obj2, ef9Var2.a)) {
                                    io7Var = io7Var2;
                                    Object obj32 = ef9Var2.a;
                                    ((ko7) io7Var).f(null);
                                    return obj32;
                                }
                                p93Var.a = io7Var2;
                                p93Var.b = ef9Var2;
                                p93Var.c = obj2;
                                p93Var.n = 3;
                                if (na3Var.i(obj2, false, p93Var) != sz2Var) {
                                    obj = obj2;
                                    io7Var = io7Var2;
                                    ef9Var2.a = obj;
                                    Object obj322 = ef9Var2.a;
                                    ((ko7) io7Var).f(null);
                                    return obj322;
                                }
                                return sz2Var;
                            } catch (Throwable th2) {
                                th = th2;
                                io7Var = io7Var2;
                                ((ko7) io7Var).f(null);
                                throw th;
                            }
                        }
                        na3Var = p93Var.e;
                        ef9 ef9Var3 = p93Var.d;
                        bf9Var = (bf9) p93Var.c;
                        ?? r4 = (io7) p93Var.b;
                        jv4 jv4Var2 = (jv4) p93Var.a;
                        e6f.b(obj2);
                        ef9Var = ef9Var3;
                        jv4Var = jv4Var2;
                        ko7Var = r4;
                    }
                    if (!bf9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = ef9Var.a;
                    p93Var.a = ko7Var;
                    p93Var.b = ef9Var;
                    p93Var.c = na3Var;
                    p93Var.d = null;
                    p93Var.e = null;
                    p93Var.n = 2;
                    Object invoke = jv4Var.invoke(obj4, p93Var);
                    if (invoke != sz2Var) {
                        io7Var2 = ko7Var;
                        obj2 = invoke;
                        ef9Var2 = ef9Var;
                        if (!yv5.a(obj2, ef9Var2.a)) {
                        }
                    }
                    return sz2Var;
                }
            }
            if (!bf9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            io7Var = ko7Var;
            ((ko7) io7Var).f(null);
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
