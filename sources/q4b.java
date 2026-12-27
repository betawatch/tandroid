// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q4b implements z36 {
    public final ex7 a = new ex7();
    public final xef b = new xef((byte) 7);
    public final zk8 c = new zk8(new p4b(2, null), 16);

    public q4b(String str) {
    }

    @Override // z36
    public final Object a(jd3 jd3Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override // z36
    public final Object b(o13 o13Var) {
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
    /* JADX WARN: Type inference failed for: r6v0, types: [q4b] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [ex7] */
    @Override // z36
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(v05 v05Var, o13 o13Var) {
        n4b n4bVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (o13Var instanceof n4b) {
                n4bVar = (n4b) o13Var;
                int i2 = n4bVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    n4bVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = n4bVar.c;
                    i = n4bVar.e;
                    k23 k23Var = k23.a;
                    if (i != 0) {
                        c4h.b(obj3);
                        n4bVar.a = v05Var;
                        ex7 ex7Var = this.a;
                        n4bVar.b = ex7Var;
                        n4bVar.e = 1;
                        Object d = ex7Var.d(n4bVar);
                        obj = ex7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                ujd.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (cx7) n4bVar.a;
                            c4h.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = n4bVar.b;
                        v05Var = (v05) n4bVar.a;
                        c4h.b(obj3);
                        obj = obj5;
                    }
                    n4bVar.a = obj;
                    n4bVar.b = null;
                    n4bVar.e = 2;
                    obj3 = v05Var.invoke(n4bVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            n4bVar.a = obj;
            n4bVar.b = null;
            n4bVar.e = 2;
            obj3 = v05Var.invoke(n4bVar);
            obj2 = obj;
        } finally {
            ((ex7) this).f(null);
        }
        n4bVar = new n4b(this, o13Var);
        Object obj32 = n4bVar.c;
        i = n4bVar.e;
        k23 k23Var2 = k23.a;
    }

    @Override // z36
    public final bv4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // z36
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(j15 j15Var, o13 o13Var) {
        o4b o4bVar;
        int i;
        ex7 ex7Var;
        boolean z;
        Throwable th;
        if (o13Var instanceof o4b) {
            o4bVar = (o4b) o13Var;
            int i2 = o4bVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                o4bVar.e = i2 - TLObject.FLAG_31;
                Object obj = o4bVar.c;
                i = o4bVar.e;
                if (i != 0) {
                    c4h.b(obj);
                    ex7 ex7Var2 = this.a;
                    boolean e = ex7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        o4bVar.a = ex7Var2;
                        o4bVar.b = e;
                        o4bVar.e = 1;
                        Object invoke = j15Var.invoke(valueOf, o4bVar);
                        Object obj2 = k23.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        ex7Var = ex7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        ex7Var = ex7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            ex7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = o4bVar.b;
                    ex7Var = o4bVar.a;
                    try {
                        c4h.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    ex7Var.f(null);
                }
                return obj;
            }
        }
        o4bVar = new o4b(this, o13Var);
        Object obj3 = o4bVar.c;
        i = o4bVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
