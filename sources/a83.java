// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class a83 {
    public final /* synthetic */ fl7 a;
    public final /* synthetic */ ua9 b;
    public final /* synthetic */ xa9 c;
    public final /* synthetic */ x83 d;

    public a83(fl7 fl7Var, ua9 ua9Var, xa9 xa9Var, x83 x83Var) {
        this.a = fl7Var;
        this.b = ua9Var;
        this.c = xa9Var;
        this.d = x83Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [fl7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(h73 h73Var, jx2 jx2Var) {
        z73 z73Var;
        int i;
        ua9 ua9Var;
        xa9 xa9Var;
        x83 x83Var;
        hl7 hl7Var;
        ft4 ft4Var;
        fl7 fl7Var;
        fl7 fl7Var2;
        xa9 xa9Var2;
        Object obj;
        try {
            if (jx2Var instanceof z73) {
                z73Var = (z73) jx2Var;
                int i2 = z73Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    z73Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = z73Var.f;
                    i = z73Var.n;
                    ey2 ey2Var = ey2.a;
                    if (i != 0) {
                        k0f.b(obj2);
                        z73Var.a = h73Var;
                        fl7 fl7Var3 = this.a;
                        z73Var.b = fl7Var3;
                        ua9Var = this.b;
                        z73Var.c = ua9Var;
                        xa9Var = this.c;
                        z73Var.d = xa9Var;
                        x83Var = this.d;
                        z73Var.e = x83Var;
                        z73Var.n = 1;
                        hl7Var = (hl7) fl7Var3;
                        ft4Var = h73Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = z73Var.c;
                                xa9Var2 = (xa9) z73Var.b;
                                fl7Var = (fl7) z73Var.a;
                                try {
                                    k0f.b(obj2);
                                    xa9Var2.a = obj;
                                    Object obj3 = xa9Var2.a;
                                    ((hl7) fl7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((hl7) fl7Var).f(null);
                                    throw th;
                                }
                            }
                            x83Var = (x83) z73Var.c;
                            xa9Var2 = (xa9) z73Var.b;
                            fl7Var2 = (fl7) z73Var.a;
                            try {
                                k0f.b(obj2);
                                if (!us5.a(obj2, xa9Var2.a)) {
                                    fl7Var = fl7Var2;
                                    Object obj32 = xa9Var2.a;
                                    ((hl7) fl7Var).f(null);
                                    return obj32;
                                }
                                z73Var.a = fl7Var2;
                                z73Var.b = xa9Var2;
                                z73Var.c = obj2;
                                z73Var.n = 3;
                                if (x83Var.i(obj2, false, z73Var) != ey2Var) {
                                    obj = obj2;
                                    fl7Var = fl7Var2;
                                    xa9Var2.a = obj;
                                    Object obj322 = xa9Var2.a;
                                    ((hl7) fl7Var).f(null);
                                    return obj322;
                                }
                                return ey2Var;
                            } catch (Throwable th2) {
                                th = th2;
                                fl7Var = fl7Var2;
                                ((hl7) fl7Var).f(null);
                                throw th;
                            }
                        }
                        x83Var = z73Var.e;
                        xa9 xa9Var3 = z73Var.d;
                        ua9Var = (ua9) z73Var.c;
                        ?? r4 = (fl7) z73Var.b;
                        ft4 ft4Var2 = (ft4) z73Var.a;
                        k0f.b(obj2);
                        xa9Var = xa9Var3;
                        ft4Var = ft4Var2;
                        hl7Var = r4;
                    }
                    if (!ua9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = xa9Var.a;
                    z73Var.a = hl7Var;
                    z73Var.b = xa9Var;
                    z73Var.c = x83Var;
                    z73Var.d = null;
                    z73Var.e = null;
                    z73Var.n = 2;
                    Object invoke = ft4Var.invoke(obj4, z73Var);
                    if (invoke != ey2Var) {
                        fl7Var2 = hl7Var;
                        obj2 = invoke;
                        xa9Var2 = xa9Var;
                        if (!us5.a(obj2, xa9Var2.a)) {
                        }
                    }
                    return ey2Var;
                }
            }
            if (!ua9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            fl7Var = hl7Var;
            ((hl7) fl7Var).f(null);
            throw th;
        }
        z73Var = new z73(this, jx2Var);
        Object obj22 = z73Var.f;
        i = z73Var.n;
        ey2 ey2Var2 = ey2.a;
        if (i != 0) {
        }
    }
}
