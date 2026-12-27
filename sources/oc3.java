// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class oc3 {
    public final /* synthetic */ qx7 a;
    public final /* synthetic */ wp9 b;
    public final /* synthetic */ zp9 c;
    public final /* synthetic */ ld3 d;

    public oc3(qx7 qx7Var, wp9 wp9Var, zp9 zp9Var, ld3 ld3Var) {
        this.a = qx7Var;
        this.b = wp9Var;
        this.c = zp9Var;
        this.d = ld3Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [qx7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(vb3 vb3Var, q13 q13Var) {
        nc3 nc3Var;
        int i;
        wp9 wp9Var;
        zp9 zp9Var;
        ld3 ld3Var;
        sx7 sx7Var;
        k15 k15Var;
        qx7 qx7Var;
        qx7 qx7Var2;
        zp9 zp9Var2;
        Object obj;
        try {
            if (q13Var instanceof nc3) {
                nc3Var = (nc3) q13Var;
                int i2 = nc3Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    nc3Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = nc3Var.f;
                    i = nc3Var.n;
                    l23 l23Var = l23.a;
                    if (i != 0) {
                        q5h.b(obj2);
                        nc3Var.a = vb3Var;
                        qx7 qx7Var3 = this.a;
                        nc3Var.b = qx7Var3;
                        wp9Var = this.b;
                        nc3Var.c = wp9Var;
                        zp9Var = this.c;
                        nc3Var.d = zp9Var;
                        ld3Var = this.d;
                        nc3Var.e = ld3Var;
                        nc3Var.n = 1;
                        sx7Var = (sx7) qx7Var3;
                        k15Var = vb3Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    dld.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = nc3Var.c;
                                zp9Var2 = (zp9) nc3Var.b;
                                qx7Var = (qx7) nc3Var.a;
                                try {
                                    q5h.b(obj2);
                                    zp9Var2.a = obj;
                                    Object obj3 = zp9Var2.a;
                                    ((sx7) qx7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((sx7) qx7Var).f(null);
                                    throw th;
                                }
                            }
                            ld3Var = (ld3) nc3Var.c;
                            zp9Var2 = (zp9) nc3Var.b;
                            qx7Var2 = (qx7) nc3Var.a;
                            try {
                                q5h.b(obj2);
                                if (!i46.a(obj2, zp9Var2.a)) {
                                    qx7Var = qx7Var2;
                                    Object obj32 = zp9Var2.a;
                                    ((sx7) qx7Var).f(null);
                                    return obj32;
                                }
                                nc3Var.a = qx7Var2;
                                nc3Var.b = zp9Var2;
                                nc3Var.c = obj2;
                                nc3Var.n = 3;
                                if (ld3Var.i(obj2, false, nc3Var) != l23Var) {
                                    obj = obj2;
                                    qx7Var = qx7Var2;
                                    zp9Var2.a = obj;
                                    Object obj322 = zp9Var2.a;
                                    ((sx7) qx7Var).f(null);
                                    return obj322;
                                }
                                return l23Var;
                            } catch (Throwable th2) {
                                th = th2;
                                qx7Var = qx7Var2;
                                ((sx7) qx7Var).f(null);
                                throw th;
                            }
                        }
                        ld3Var = nc3Var.e;
                        zp9 zp9Var3 = nc3Var.d;
                        wp9Var = (wp9) nc3Var.c;
                        ?? r4 = (qx7) nc3Var.b;
                        k15 k15Var2 = (k15) nc3Var.a;
                        q5h.b(obj2);
                        zp9Var = zp9Var3;
                        k15Var = k15Var2;
                        sx7Var = r4;
                    }
                    if (!wp9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = zp9Var.a;
                    nc3Var.a = sx7Var;
                    nc3Var.b = zp9Var;
                    nc3Var.c = ld3Var;
                    nc3Var.d = null;
                    nc3Var.e = null;
                    nc3Var.n = 2;
                    Object invoke = k15Var.invoke(obj4, nc3Var);
                    if (invoke != l23Var) {
                        qx7Var2 = sx7Var;
                        obj2 = invoke;
                        zp9Var2 = zp9Var;
                        if (!i46.a(obj2, zp9Var2.a)) {
                        }
                    }
                    return l23Var;
                }
            }
            if (!wp9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            qx7Var = sx7Var;
            ((sx7) qx7Var).f(null);
            throw th;
        }
        nc3Var = new nc3(this, q13Var);
        Object obj22 = nc3Var.f;
        i = nc3Var.n;
        l23 l23Var2 = l23.a;
        if (i != 0) {
        }
    }
}
