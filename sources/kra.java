// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class kra implements nu5 {
    public final jn7 a = new jn7();
    public final sed b = new sed((byte) 7);
    public final ru8 c = new ru8(new jra(2, null), 9);

    public kra(String str) {
    }

    @Override // nu5
    public final Object a(t93 t93Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override // nu5
    public final Object b(dy2 dy2Var) {
        return new Integer(((AtomicInteger) this.b.a).get());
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
    /* JADX WARN: Type inference failed for: r6v0, types: [kra] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [jn7] */
    @Override // nu5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(st4 st4Var, dy2 dy2Var) {
        hra hraVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (dy2Var instanceof hra) {
                hraVar = (hra) dy2Var;
                int i2 = hraVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    hraVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = hraVar.c;
                    i = hraVar.e;
                    zy2 zy2Var = zy2.a;
                    if (i != 0) {
                        m3f.b(obj3);
                        hraVar.a = st4Var;
                        jn7 jn7Var = this.a;
                        hraVar.b = jn7Var;
                        hraVar.e = 1;
                        Object d = jn7Var.d(hraVar);
                        obj = jn7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                rmb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (hn7) hraVar.a;
                            m3f.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = hraVar.b;
                        st4Var = (st4) hraVar.a;
                        m3f.b(obj3);
                        obj = obj5;
                    }
                    hraVar.a = obj;
                    hraVar.b = null;
                    hraVar.e = 2;
                    obj3 = st4Var.invoke(hraVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            hraVar.a = obj;
            hraVar.b = null;
            hraVar.e = 2;
            obj3 = st4Var.invoke(hraVar);
            obj2 = obj;
        } finally {
            ((jn7) this).f(null);
        }
        hraVar = new hra(this, dy2Var);
        Object obj32 = hraVar.c;
        i = hraVar.e;
        zy2 zy2Var2 = zy2.a;
    }

    @Override // nu5
    public final lo4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // nu5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(gu4 gu4Var, dy2 dy2Var) {
        ira iraVar;
        int i;
        jn7 jn7Var;
        boolean z;
        Throwable th;
        if (dy2Var instanceof ira) {
            iraVar = (ira) dy2Var;
            int i2 = iraVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                iraVar.e = i2 - TLObject.FLAG_31;
                Object obj = iraVar.c;
                i = iraVar.e;
                if (i != 0) {
                    m3f.b(obj);
                    jn7 jn7Var2 = this.a;
                    boolean e = jn7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        iraVar.a = jn7Var2;
                        iraVar.b = e;
                        iraVar.e = 1;
                        Object invoke = gu4Var.invoke(valueOf, iraVar);
                        Object obj2 = zy2.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        jn7Var = jn7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        jn7Var = jn7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            jn7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = iraVar.b;
                    jn7Var = iraVar.a;
                    try {
                        m3f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    jn7Var.f(null);
                }
                return obj;
            }
        }
        iraVar = new ira(this, dy2Var);
        Object obj3 = iraVar.c;
        i = iraVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
