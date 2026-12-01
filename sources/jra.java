// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jra implements ou5 {
    public final jn7 a = new jn7();
    public final red b = new red((byte) 7);
    public final qu8 c = new qu8(new ira(2, null), 9);

    public jra(String str) {
    }

    @Override // ou5
    public final Object a(t93 t93Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override // ou5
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
    /* JADX WARN: Type inference failed for: r6v0, types: [jra] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [jn7] */
    @Override // ou5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(tt4 tt4Var, dy2 dy2Var) {
        gra graVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (dy2Var instanceof gra) {
                graVar = (gra) dy2Var;
                int i2 = graVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    graVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = graVar.c;
                    i = graVar.e;
                    zy2 zy2Var = zy2.a;
                    if (i != 0) {
                        l3f.b(obj3);
                        graVar.a = tt4Var;
                        jn7 jn7Var = this.a;
                        graVar.b = jn7Var;
                        graVar.e = 1;
                        Object d = jn7Var.d(graVar);
                        obj = jn7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                qmb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (hn7) graVar.a;
                            l3f.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = graVar.b;
                        tt4Var = (tt4) graVar.a;
                        l3f.b(obj3);
                        obj = obj5;
                    }
                    graVar.a = obj;
                    graVar.b = null;
                    graVar.e = 2;
                    obj3 = tt4Var.invoke(graVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            graVar.a = obj;
            graVar.b = null;
            graVar.e = 2;
            obj3 = tt4Var.invoke(graVar);
            obj2 = obj;
        } finally {
            ((jn7) this).f(null);
        }
        graVar = new gra(this, dy2Var);
        Object obj32 = graVar.c;
        i = graVar.e;
        zy2 zy2Var2 = zy2.a;
    }

    @Override // ou5
    public final mo4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // ou5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(hu4 hu4Var, dy2 dy2Var) {
        hra hraVar;
        int i;
        jn7 jn7Var;
        boolean z;
        Throwable th;
        if (dy2Var instanceof hra) {
            hraVar = (hra) dy2Var;
            int i2 = hraVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                hraVar.e = i2 - TLObject.FLAG_31;
                Object obj = hraVar.c;
                i = hraVar.e;
                if (i != 0) {
                    l3f.b(obj);
                    jn7 jn7Var2 = this.a;
                    boolean e = jn7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        hraVar.a = jn7Var2;
                        hraVar.b = e;
                        hraVar.e = 1;
                        Object invoke = hu4Var.invoke(valueOf, hraVar);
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
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = hraVar.b;
                    jn7Var = hraVar.a;
                    try {
                        l3f.b(obj);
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
        hraVar = new hra(this, dy2Var);
        Object obj3 = hraVar.c;
        i = hraVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
