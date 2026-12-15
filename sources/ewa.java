// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ewa implements zx5 {
    public final mq7 a = new mq7();
    public final ekd b = new ekd((byte) 7);
    public final c09 c = new c09(new dwa(2, null), 9);

    public ewa(String str) {
    }

    @Override // zx5
    public final Object a(ib3 ib3Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override // zx5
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
    /* JADX WARN: Type inference failed for: r6v0, types: [ewa] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [mq7] */
    @Override // zx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(vv4 vv4Var, qz2 qz2Var) {
        bwa bwaVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (qz2Var instanceof bwa) {
                bwaVar = (bwa) qz2Var;
                int i2 = bwaVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    bwaVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = bwaVar.c;
                    i = bwaVar.e;
                    m03 m03Var = m03.a;
                    if (i != 0) {
                        e9f.b(obj3);
                        bwaVar.a = vv4Var;
                        mq7 mq7Var = this.a;
                        bwaVar.b = mq7Var;
                        bwaVar.e = 1;
                        Object d = mq7Var.d(bwaVar);
                        obj = mq7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                vrb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (kq7) bwaVar.a;
                            e9f.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = bwaVar.b;
                        vv4Var = (vv4) bwaVar.a;
                        e9f.b(obj3);
                        obj = obj5;
                    }
                    bwaVar.a = obj;
                    bwaVar.b = null;
                    bwaVar.e = 2;
                    obj3 = vv4Var.invoke(bwaVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            bwaVar.a = obj;
            bwaVar.b = null;
            bwaVar.e = 2;
            obj3 = vv4Var.invoke(bwaVar);
            obj2 = obj;
        } finally {
            ((mq7) this).f(null);
        }
        bwaVar = new bwa(this, qz2Var);
        Object obj32 = bwaVar.c;
        i = bwaVar.e;
        m03 m03Var2 = m03.a;
    }

    @Override // zx5
    public final kq4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // zx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(jw4 jw4Var, qz2 qz2Var) {
        cwa cwaVar;
        int i;
        mq7 mq7Var;
        boolean z;
        Throwable th;
        if (qz2Var instanceof cwa) {
            cwaVar = (cwa) qz2Var;
            int i2 = cwaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                cwaVar.e = i2 - TLObject.FLAG_31;
                Object obj = cwaVar.c;
                i = cwaVar.e;
                if (i != 0) {
                    e9f.b(obj);
                    mq7 mq7Var2 = this.a;
                    boolean e = mq7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        cwaVar.a = mq7Var2;
                        cwaVar.b = e;
                        cwaVar.e = 1;
                        Object invoke = jw4Var.invoke(valueOf, cwaVar);
                        Object obj2 = m03.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        mq7Var = mq7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        mq7Var = mq7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            mq7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = cwaVar.b;
                    mq7Var = cwaVar.a;
                    try {
                        e9f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    mq7Var.f(null);
                }
                return obj;
            }
        }
        cwaVar = new cwa(this, qz2Var);
        Object obj3 = cwaVar.c;
        i = cwaVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
