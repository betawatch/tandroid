// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class q93 {
    public final /* synthetic */ xn7 a;
    public final /* synthetic */ wd9 b;
    public final /* synthetic */ zd9 c;
    public final /* synthetic */ na3 d;

    public q93(xn7 xn7Var, wd9 wd9Var, zd9 zd9Var, na3 na3Var) {
        this.a = xn7Var;
        this.b = wd9Var;
        this.c = zd9Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [xn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(x83 x83Var, xy2 xy2Var) {
        p93 p93Var;
        int i;
        wd9 wd9Var;
        zd9 zd9Var;
        na3 na3Var;
        zn7 zn7Var;
        av4 av4Var;
        xn7 xn7Var;
        xn7 xn7Var2;
        zd9 zd9Var2;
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
                        k4f.b(obj2);
                        p93Var.a = x83Var;
                        xn7 xn7Var3 = this.a;
                        p93Var.b = xn7Var3;
                        wd9Var = this.b;
                        p93Var.c = wd9Var;
                        zd9Var = this.c;
                        p93Var.d = zd9Var;
                        na3Var = this.d;
                        p93Var.e = na3Var;
                        p93Var.n = 1;
                        zn7Var = (zn7) xn7Var3;
                        av4Var = x83Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    knb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = p93Var.c;
                                zd9Var2 = (zd9) p93Var.b;
                                xn7Var = (xn7) p93Var.a;
                                try {
                                    k4f.b(obj2);
                                    zd9Var2.a = obj;
                                    Object obj3 = zd9Var2.a;
                                    ((zn7) xn7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((zn7) xn7Var).f(null);
                                    throw th;
                                }
                            }
                            na3Var = (na3) p93Var.c;
                            zd9Var2 = (zd9) p93Var.b;
                            xn7Var2 = (xn7) p93Var.a;
                            try {
                                k4f.b(obj2);
                                if (!pv5.a(obj2, zd9Var2.a)) {
                                    xn7Var = xn7Var2;
                                    Object obj32 = zd9Var2.a;
                                    ((zn7) xn7Var).f(null);
                                    return obj32;
                                }
                                p93Var.a = xn7Var2;
                                p93Var.b = zd9Var2;
                                p93Var.c = obj2;
                                p93Var.n = 3;
                                if (na3Var.i(obj2, false, p93Var) != sz2Var) {
                                    obj = obj2;
                                    xn7Var = xn7Var2;
                                    zd9Var2.a = obj;
                                    Object obj322 = zd9Var2.a;
                                    ((zn7) xn7Var).f(null);
                                    return obj322;
                                }
                                return sz2Var;
                            } catch (Throwable th2) {
                                th = th2;
                                xn7Var = xn7Var2;
                                ((zn7) xn7Var).f(null);
                                throw th;
                            }
                        }
                        na3Var = p93Var.e;
                        zd9 zd9Var3 = p93Var.d;
                        wd9Var = (wd9) p93Var.c;
                        ?? r4 = (xn7) p93Var.b;
                        av4 av4Var2 = (av4) p93Var.a;
                        k4f.b(obj2);
                        zd9Var = zd9Var3;
                        av4Var = av4Var2;
                        zn7Var = r4;
                    }
                    if (!wd9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = zd9Var.a;
                    p93Var.a = zn7Var;
                    p93Var.b = zd9Var;
                    p93Var.c = na3Var;
                    p93Var.d = null;
                    p93Var.e = null;
                    p93Var.n = 2;
                    Object invoke = av4Var.invoke(obj4, p93Var);
                    if (invoke != sz2Var) {
                        xn7Var2 = zn7Var;
                        obj2 = invoke;
                        zd9Var2 = zd9Var;
                        if (!pv5.a(obj2, zd9Var2.a)) {
                        }
                    }
                    return sz2Var;
                }
            }
            if (!wd9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            xn7Var = zn7Var;
            ((zn7) xn7Var).f(null);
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
