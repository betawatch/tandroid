// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class d83 {
    public final /* synthetic */ mn7 a;
    public final /* synthetic */ zc9 b;
    public final /* synthetic */ cd9 c;
    public final /* synthetic */ a93 d;

    public d83(mn7 mn7Var, zc9 zc9Var, cd9 cd9Var, a93 a93Var) {
        this.a = mn7Var;
        this.b = zc9Var;
        this.c = cd9Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [mn7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(k73 k73Var, ix2 ix2Var) {
        c83 c83Var;
        int i;
        zc9 zc9Var;
        cd9 cd9Var;
        a93 a93Var;
        on7 on7Var;
        vu4 vu4Var;
        mn7 mn7Var;
        mn7 mn7Var2;
        cd9 cd9Var2;
        Object obj;
        try {
            if (ix2Var instanceof c83) {
                c83Var = (c83) ix2Var;
                int i2 = c83Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    c83Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = c83Var.f;
                    i = c83Var.n;
                    dy2 dy2Var = dy2.a;
                    if (i != 0) {
                        x7i.b(obj2);
                        c83Var.a = k73Var;
                        mn7 mn7Var3 = this.a;
                        c83Var.b = mn7Var3;
                        zc9Var = this.b;
                        c83Var.c = zc9Var;
                        cd9Var = this.c;
                        c83Var.d = cd9Var;
                        a93Var = this.d;
                        c83Var.e = a93Var;
                        c83Var.n = 1;
                        on7Var = (on7) mn7Var3;
                        vu4Var = k73Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    une.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = c83Var.c;
                                cd9Var2 = (cd9) c83Var.b;
                                mn7Var = (mn7) c83Var.a;
                                try {
                                    x7i.b(obj2);
                                    cd9Var2.a = obj;
                                    Object obj3 = cd9Var2.a;
                                    ((on7) mn7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((on7) mn7Var).f(null);
                                    throw th;
                                }
                            }
                            a93Var = (a93) c83Var.c;
                            cd9Var2 = (cd9) c83Var.b;
                            mn7Var2 = (mn7) c83Var.a;
                            try {
                                x7i.b(obj2);
                                if (!lv5.a(obj2, cd9Var2.a)) {
                                    mn7Var = mn7Var2;
                                    Object obj32 = cd9Var2.a;
                                    ((on7) mn7Var).f(null);
                                    return obj32;
                                }
                                c83Var.a = mn7Var2;
                                c83Var.b = cd9Var2;
                                c83Var.c = obj2;
                                c83Var.n = 3;
                                if (a93Var.i(obj2, false, c83Var) != dy2Var) {
                                    obj = obj2;
                                    mn7Var = mn7Var2;
                                    cd9Var2.a = obj;
                                    Object obj322 = cd9Var2.a;
                                    ((on7) mn7Var).f(null);
                                    return obj322;
                                }
                                return dy2Var;
                            } catch (Throwable th2) {
                                th = th2;
                                mn7Var = mn7Var2;
                                ((on7) mn7Var).f(null);
                                throw th;
                            }
                        }
                        a93Var = c83Var.e;
                        cd9 cd9Var3 = c83Var.d;
                        zc9Var = (zc9) c83Var.c;
                        ?? r4 = (mn7) c83Var.b;
                        vu4 vu4Var2 = (vu4) c83Var.a;
                        x7i.b(obj2);
                        cd9Var = cd9Var3;
                        vu4Var = vu4Var2;
                        on7Var = r4;
                    }
                    if (!zc9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = cd9Var.a;
                    c83Var.a = on7Var;
                    c83Var.b = cd9Var;
                    c83Var.c = a93Var;
                    c83Var.d = null;
                    c83Var.e = null;
                    c83Var.n = 2;
                    Object invoke = vu4Var.invoke(obj4, c83Var);
                    if (invoke != dy2Var) {
                        mn7Var2 = on7Var;
                        obj2 = invoke;
                        cd9Var2 = cd9Var;
                        if (!lv5.a(obj2, cd9Var2.a)) {
                        }
                    }
                    return dy2Var;
                }
            }
            if (!zc9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            mn7Var = on7Var;
            ((on7) mn7Var).f(null);
            throw th;
        }
        c83Var = new c83(this, ix2Var);
        Object obj22 = c83Var.f;
        i = c83Var.n;
        dy2 dy2Var2 = dy2.a;
        if (i != 0) {
        }
    }
}
