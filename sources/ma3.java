// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ma3 {
    public final /* synthetic */ iq7 a;
    public final /* synthetic */ mh9 b;
    public final /* synthetic */ ph9 c;
    public final /* synthetic */ jb3 d;

    public ma3(iq7 iq7Var, mh9 mh9Var, ph9 ph9Var, jb3 jb3Var) {
        this.a = iq7Var;
        this.b = mh9Var;
        this.c = ph9Var;
        this.d = jb3Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [iq7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(t93 t93Var, rz2 rz2Var) {
        la3 la3Var;
        int i;
        mh9 mh9Var;
        ph9 ph9Var;
        jb3 jb3Var;
        kq7 kq7Var;
        hw4 hw4Var;
        iq7 iq7Var;
        iq7 iq7Var2;
        ph9 ph9Var2;
        Object obj;
        try {
            if (rz2Var instanceof la3) {
                la3Var = (la3) rz2Var;
                int i2 = la3Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    la3Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = la3Var.f;
                    i = la3Var.n;
                    m03 m03Var = m03.a;
                    if (i != 0) {
                        c9f.b(obj2);
                        la3Var.a = t93Var;
                        iq7 iq7Var3 = this.a;
                        la3Var.b = iq7Var3;
                        mh9Var = this.b;
                        la3Var.c = mh9Var;
                        ph9Var = this.c;
                        la3Var.d = ph9Var;
                        jb3Var = this.d;
                        la3Var.e = jb3Var;
                        la3Var.n = 1;
                        kq7Var = (kq7) iq7Var3;
                        hw4Var = t93Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    trb.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = la3Var.c;
                                ph9Var2 = (ph9) la3Var.b;
                                iq7Var = (iq7) la3Var.a;
                                try {
                                    c9f.b(obj2);
                                    ph9Var2.a = obj;
                                    Object obj3 = ph9Var2.a;
                                    ((kq7) iq7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((kq7) iq7Var).f(null);
                                    throw th;
                                }
                            }
                            jb3Var = (jb3) la3Var.c;
                            ph9Var2 = (ph9) la3Var.b;
                            iq7Var2 = (iq7) la3Var.a;
                            try {
                                c9f.b(obj2);
                                if (!ey5.a(obj2, ph9Var2.a)) {
                                    iq7Var = iq7Var2;
                                    Object obj32 = ph9Var2.a;
                                    ((kq7) iq7Var).f(null);
                                    return obj32;
                                }
                                la3Var.a = iq7Var2;
                                la3Var.b = ph9Var2;
                                la3Var.c = obj2;
                                la3Var.n = 3;
                                if (jb3Var.i(obj2, false, la3Var) != m03Var) {
                                    obj = obj2;
                                    iq7Var = iq7Var2;
                                    ph9Var2.a = obj;
                                    Object obj322 = ph9Var2.a;
                                    ((kq7) iq7Var).f(null);
                                    return obj322;
                                }
                                return m03Var;
                            } catch (Throwable th2) {
                                th = th2;
                                iq7Var = iq7Var2;
                                ((kq7) iq7Var).f(null);
                                throw th;
                            }
                        }
                        jb3Var = la3Var.e;
                        ph9 ph9Var3 = la3Var.d;
                        mh9Var = (mh9) la3Var.c;
                        ?? r4 = (iq7) la3Var.b;
                        hw4 hw4Var2 = (hw4) la3Var.a;
                        c9f.b(obj2);
                        ph9Var = ph9Var3;
                        hw4Var = hw4Var2;
                        kq7Var = r4;
                    }
                    if (!mh9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = ph9Var.a;
                    la3Var.a = kq7Var;
                    la3Var.b = ph9Var;
                    la3Var.c = jb3Var;
                    la3Var.d = null;
                    la3Var.e = null;
                    la3Var.n = 2;
                    Object invoke = hw4Var.invoke(obj4, la3Var);
                    if (invoke != m03Var) {
                        iq7Var2 = kq7Var;
                        obj2 = invoke;
                        ph9Var2 = ph9Var;
                        if (!ey5.a(obj2, ph9Var2.a)) {
                        }
                    }
                    return m03Var;
                }
            }
            if (!mh9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            iq7Var = kq7Var;
            ((kq7) iq7Var).f(null);
            throw th;
        }
        la3Var = new la3(this, rz2Var);
        Object obj22 = la3Var.f;
        i = la3Var.n;
        m03 m03Var2 = m03.a;
        if (i != 0) {
        }
    }
}
