// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bwa implements wx5 {
    public final jq7 a = new jq7();
    public final akd b = new akd((byte) 7);
    public final zz8 c = new zz8(new awa(2, null), 9);

    public bwa(String str) {
    }

    @Override // wx5
    public final Object a(ib3 ib3Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override // wx5
    public final Object b(qz2 qz2Var) {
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
    /* JADX WARN: Type inference failed for: r6v0, types: [bwa] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [jq7] */
    @Override // wx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(sv4 sv4Var, qz2 qz2Var) {
        yva yvaVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (qz2Var instanceof yva) {
                yvaVar = (yva) qz2Var;
                int i2 = yvaVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    yvaVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = yvaVar.c;
                    i = yvaVar.e;
                    m03 m03Var = m03.a;
                    if (i != 0) {
                        a9f.b(obj3);
                        yvaVar.a = sv4Var;
                        jq7 jq7Var = this.a;
                        yvaVar.b = jq7Var;
                        yvaVar.e = 1;
                        Object d = jq7Var.d(yvaVar);
                        obj = jq7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                prb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (hq7) yvaVar.a;
                            a9f.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = yvaVar.b;
                        sv4Var = (sv4) yvaVar.a;
                        a9f.b(obj3);
                        obj = obj5;
                    }
                    yvaVar.a = obj;
                    yvaVar.b = null;
                    yvaVar.e = 2;
                    obj3 = sv4Var.invoke(yvaVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            yvaVar.a = obj;
            yvaVar.b = null;
            yvaVar.e = 2;
            obj3 = sv4Var.invoke(yvaVar);
            obj2 = obj;
        } finally {
            ((jq7) this).f(null);
        }
        yvaVar = new yva(this, qz2Var);
        Object obj32 = yvaVar.c;
        i = yvaVar.e;
        m03 m03Var2 = m03.a;
    }

    @Override // wx5
    public final jq4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // wx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(gw4 gw4Var, qz2 qz2Var) {
        zva zvaVar;
        int i;
        jq7 jq7Var;
        boolean z;
        Throwable th;
        if (qz2Var instanceof zva) {
            zvaVar = (zva) qz2Var;
            int i2 = zvaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zvaVar.e = i2 - TLObject.FLAG_31;
                Object obj = zvaVar.c;
                i = zvaVar.e;
                if (i != 0) {
                    a9f.b(obj);
                    jq7 jq7Var2 = this.a;
                    boolean e = jq7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        zvaVar.a = jq7Var2;
                        zvaVar.b = e;
                        zvaVar.e = 1;
                        Object invoke = gw4Var.invoke(valueOf, zvaVar);
                        Object obj2 = m03.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        jq7Var = jq7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        jq7Var = jq7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            jq7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = zvaVar.b;
                    jq7Var = zvaVar.a;
                    try {
                        a9f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    jq7Var.f(null);
                }
                return obj;
            }
        }
        zvaVar = new zva(this, qz2Var);
        Object obj3 = zvaVar.c;
        i = zvaVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
