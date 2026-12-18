// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a4b implements c36 {
    public final lw7 a = new lw7();
    public final sud b = new sud((byte) 7);
    public final d99 c = new d99((Object) new z3b(2, null), (byte) 8);

    public a4b(String str) {
    }

    @Override // c36
    public final Object a(oc3 oc3Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override // c36
    public final Object b(v03 v03Var) {
        return new Integer(((AtomicInteger) this.b.b).get());
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r8 != r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        if (r8 != r5) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r6v0, types: [a4b] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [lw7] */
    @Override // c36
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(xz4 xz4Var, v03 v03Var) {
        x3b x3bVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (v03Var instanceof x3b) {
                x3bVar = (x3b) v03Var;
                int i2 = x3bVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    x3bVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = x3bVar.c;
                    i = x3bVar.e;
                    r13 r13Var = r13.a;
                    if (i != 0) {
                        wjf.b(obj3);
                        x3bVar.a = xz4Var;
                        lw7 lw7Var = this.a;
                        x3bVar.b = lw7Var;
                        x3bVar.e = 1;
                        Object d = lw7Var.d(x3bVar);
                        obj = lw7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                wzb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (jw7) x3bVar.a;
                            wjf.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = x3bVar.b;
                        xz4Var = (xz4) x3bVar.a;
                        wjf.b(obj3);
                        obj = obj5;
                    }
                    x3bVar.a = obj;
                    x3bVar.b = null;
                    x3bVar.e = 2;
                    obj3 = xz4Var.invoke(x3bVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            x3bVar.a = obj;
            x3bVar.b = null;
            x3bVar.e = 2;
            obj3 = xz4Var.invoke(x3bVar);
            obj2 = obj;
        } finally {
            ((lw7) this).f(null);
        }
        x3bVar = new x3b(this, v03Var);
        Object obj32 = x3bVar.c;
        i = x3bVar.e;
        r13 r13Var2 = r13.a;
    }

    @Override // c36
    public final du4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // c36
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(l05 l05Var, v03 v03Var) {
        y3b y3bVar;
        int i;
        lw7 lw7Var;
        boolean z;
        Throwable th;
        if (v03Var instanceof y3b) {
            y3bVar = (y3b) v03Var;
            int i2 = y3bVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                y3bVar.e = i2 - TLObject.FLAG_31;
                Object obj = y3bVar.c;
                i = y3bVar.e;
                if (i != 0) {
                    wjf.b(obj);
                    lw7 lw7Var2 = this.a;
                    boolean e = lw7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        y3bVar.a = lw7Var2;
                        y3bVar.b = e;
                        y3bVar.e = 1;
                        Object invoke = l05Var.invoke(valueOf, y3bVar);
                        Object obj2 = r13.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        lw7Var = lw7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        lw7Var = lw7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            lw7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = y3bVar.b;
                    lw7Var = y3bVar.a;
                    try {
                        wjf.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    lw7Var.f(null);
                }
                return obj;
            }
        }
        y3bVar = new y3b(this, v03Var);
        Object obj3 = y3bVar.c;
        i = y3bVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
