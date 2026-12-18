// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class sb3 {
    public final /* synthetic */ jw7 a;
    public final /* synthetic */ jo9 b;
    public final /* synthetic */ mo9 c;
    public final /* synthetic */ pc3 d;

    public sb3(jw7 jw7Var, jo9 jo9Var, mo9 mo9Var, pc3 pc3Var) {
        this.a = jw7Var;
        this.b = jo9Var;
        this.c = mo9Var;
        this.d = pc3Var;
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
    /* JADX WARN: Type inference failed for: r4v3, types: [jw7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(za3 za3Var, w03 w03Var) {
        rb3 rb3Var;
        int i;
        jo9 jo9Var;
        mo9 mo9Var;
        pc3 pc3Var;
        lw7 lw7Var;
        l05 l05Var;
        jw7 jw7Var;
        jw7 jw7Var2;
        mo9 mo9Var2;
        Object obj;
        try {
            if (w03Var instanceof rb3) {
                rb3Var = (rb3) w03Var;
                int i2 = rb3Var.n;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    rb3Var.n = i2 - TLObject.FLAG_31;
                    Object obj2 = rb3Var.f;
                    i = rb3Var.n;
                    r13 r13Var = r13.a;
                    if (i != 0) {
                        wjf.b(obj2);
                        rb3Var.a = za3Var;
                        jw7 jw7Var3 = this.a;
                        rb3Var.b = jw7Var3;
                        jo9Var = this.b;
                        rb3Var.c = jo9Var;
                        mo9Var = this.c;
                        rb3Var.d = mo9Var;
                        pc3Var = this.d;
                        rb3Var.e = pc3Var;
                        rb3Var.n = 1;
                        lw7Var = (lw7) jw7Var3;
                        l05Var = za3Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = rb3Var.c;
                                mo9Var2 = (mo9) rb3Var.b;
                                jw7Var = (jw7) rb3Var.a;
                                try {
                                    wjf.b(obj2);
                                    mo9Var2.a = obj;
                                    Object obj3 = mo9Var2.a;
                                    ((lw7) jw7Var).f(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((lw7) jw7Var).f(null);
                                    throw th;
                                }
                            }
                            pc3Var = (pc3) rb3Var.c;
                            mo9Var2 = (mo9) rb3Var.b;
                            jw7Var2 = (jw7) rb3Var.a;
                            try {
                                wjf.b(obj2);
                                if (!j36.a(obj2, mo9Var2.a)) {
                                    jw7Var = jw7Var2;
                                    Object obj32 = mo9Var2.a;
                                    ((lw7) jw7Var).f(null);
                                    return obj32;
                                }
                                rb3Var.a = jw7Var2;
                                rb3Var.b = mo9Var2;
                                rb3Var.c = obj2;
                                rb3Var.n = 3;
                                if (pc3Var.i(obj2, false, rb3Var) != r13Var) {
                                    obj = obj2;
                                    jw7Var = jw7Var2;
                                    mo9Var2.a = obj;
                                    Object obj322 = mo9Var2.a;
                                    ((lw7) jw7Var).f(null);
                                    return obj322;
                                }
                                return r13Var;
                            } catch (Throwable th2) {
                                th = th2;
                                jw7Var = jw7Var2;
                                ((lw7) jw7Var).f(null);
                                throw th;
                            }
                        }
                        pc3Var = rb3Var.e;
                        mo9 mo9Var3 = rb3Var.d;
                        jo9Var = (jo9) rb3Var.c;
                        ?? r4 = (jw7) rb3Var.b;
                        l05 l05Var2 = (l05) rb3Var.a;
                        wjf.b(obj2);
                        mo9Var = mo9Var3;
                        l05Var = l05Var2;
                        lw7Var = r4;
                    }
                    if (!jo9Var.a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = mo9Var.a;
                    rb3Var.a = lw7Var;
                    rb3Var.b = mo9Var;
                    rb3Var.c = pc3Var;
                    rb3Var.d = null;
                    rb3Var.e = null;
                    rb3Var.n = 2;
                    Object invoke = l05Var.invoke(obj4, rb3Var);
                    if (invoke != r13Var) {
                        jw7Var2 = lw7Var;
                        obj2 = invoke;
                        mo9Var2 = mo9Var;
                        if (!j36.a(obj2, mo9Var2.a)) {
                        }
                    }
                    return r13Var;
                }
            }
            if (!jo9Var.a) {
            }
        } catch (Throwable th3) {
            th = th3;
            jw7Var = lw7Var;
            ((lw7) jw7Var).f(null);
            throw th;
        }
        rb3Var = new rb3(this, w03Var);
        Object obj22 = rb3Var.f;
        i = rb3Var.n;
        r13 r13Var2 = r13.a;
        if (i != 0) {
        }
    }
}
