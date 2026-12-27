// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class p5b implements b46 {
    public final sx7 a = new sx7();
    public final mgf b = new mgf((byte) 7);
    public final zl8 c = new zl8(new o5b(2, null), 16);

    public p5b(String str) {
    }

    @Override // b46
    public final Object a(kd3 kd3Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override // b46
    public final Object b(p13 p13Var) {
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
    /* JADX WARN: Type inference failed for: r6v0, types: [p5b] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [sx7] */
    @Override // b46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(w05 w05Var, p13 p13Var) {
        m5b m5bVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (p13Var instanceof m5b) {
                m5bVar = (m5b) p13Var;
                int i2 = m5bVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    m5bVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = m5bVar.c;
                    i = m5bVar.e;
                    l23 l23Var = l23.a;
                    if (i != 0) {
                        q5h.b(obj3);
                        m5bVar.a = w05Var;
                        sx7 sx7Var = this.a;
                        m5bVar.b = sx7Var;
                        m5bVar.e = 1;
                        Object d = sx7Var.d(m5bVar);
                        obj = sx7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                dld.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (qx7) m5bVar.a;
                            q5h.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = m5bVar.b;
                        w05Var = (w05) m5bVar.a;
                        q5h.b(obj3);
                        obj = obj5;
                    }
                    m5bVar.a = obj;
                    m5bVar.b = null;
                    m5bVar.e = 2;
                    obj3 = w05Var.invoke(m5bVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            m5bVar.a = obj;
            m5bVar.b = null;
            m5bVar.e = 2;
            obj3 = w05Var.invoke(m5bVar);
            obj2 = obj;
        } finally {
            ((sx7) this).f(null);
        }
        m5bVar = new m5b(this, p13Var);
        Object obj32 = m5bVar.c;
        i = m5bVar.e;
        l23 l23Var2 = l23.a;
    }

    @Override // b46
    public final cv4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // b46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(k15 k15Var, p13 p13Var) {
        n5b n5bVar;
        int i;
        sx7 sx7Var;
        boolean z;
        Throwable th;
        if (p13Var instanceof n5b) {
            n5bVar = (n5b) p13Var;
            int i2 = n5bVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                n5bVar.e = i2 - TLObject.FLAG_31;
                Object obj = n5bVar.c;
                i = n5bVar.e;
                if (i != 0) {
                    q5h.b(obj);
                    sx7 sx7Var2 = this.a;
                    boolean e = sx7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        n5bVar.a = sx7Var2;
                        n5bVar.b = e;
                        n5bVar.e = 1;
                        Object invoke = k15Var.invoke(valueOf, n5bVar);
                        Object obj2 = l23.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        sx7Var = sx7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        sx7Var = sx7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            sx7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = n5bVar.b;
                    sx7Var = n5bVar.a;
                    try {
                        q5h.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    sx7Var.f(null);
                }
                return obj;
            }
        }
        n5bVar = new n5b(this, p13Var);
        Object obj3 = n5bVar.c;
        i = n5bVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
