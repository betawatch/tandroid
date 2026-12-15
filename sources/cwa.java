// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cwa implements xx5 {
    public final kq7 a = new kq7();
    public final ckd b = new ckd((byte) 7);
    public final a09 c = new a09(new bwa(2, null), 9);

    public cwa(String str) {
    }

    @Override // xx5
    public final Object a(ib3 ib3Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override // xx5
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
    /* JADX WARN: Type inference failed for: r6v0, types: [cwa] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [kq7] */
    @Override // xx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(tv4 tv4Var, qz2 qz2Var) {
        zva zvaVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (qz2Var instanceof zva) {
                zvaVar = (zva) qz2Var;
                int i2 = zvaVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    zvaVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = zvaVar.c;
                    i = zvaVar.e;
                    m03 m03Var = m03.a;
                    if (i != 0) {
                        c9f.b(obj3);
                        zvaVar.a = tv4Var;
                        kq7 kq7Var = this.a;
                        zvaVar.b = kq7Var;
                        zvaVar.e = 1;
                        Object d = kq7Var.d(zvaVar);
                        obj = kq7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                trb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (iq7) zvaVar.a;
                            c9f.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = zvaVar.b;
                        tv4Var = (tv4) zvaVar.a;
                        c9f.b(obj3);
                        obj = obj5;
                    }
                    zvaVar.a = obj;
                    zvaVar.b = null;
                    zvaVar.e = 2;
                    obj3 = tv4Var.invoke(zvaVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            zvaVar.a = obj;
            zvaVar.b = null;
            zvaVar.e = 2;
            obj3 = tv4Var.invoke(zvaVar);
            obj2 = obj;
        } finally {
            ((kq7) this).f(null);
        }
        zvaVar = new zva(this, qz2Var);
        Object obj32 = zvaVar.c;
        i = zvaVar.e;
        m03 m03Var2 = m03.a;
    }

    @Override // xx5
    public final kq4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // xx5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(hw4 hw4Var, qz2 qz2Var) {
        awa awaVar;
        int i;
        kq7 kq7Var;
        boolean z;
        Throwable th;
        if (qz2Var instanceof awa) {
            awaVar = (awa) qz2Var;
            int i2 = awaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                awaVar.e = i2 - TLObject.FLAG_31;
                Object obj = awaVar.c;
                i = awaVar.e;
                if (i != 0) {
                    c9f.b(obj);
                    kq7 kq7Var2 = this.a;
                    boolean e = kq7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        awaVar.a = kq7Var2;
                        awaVar.b = e;
                        awaVar.e = 1;
                        Object invoke = hw4Var.invoke(valueOf, awaVar);
                        Object obj2 = m03.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        kq7Var = kq7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        kq7Var = kq7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            kq7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = awaVar.b;
                    kq7Var = awaVar.a;
                    try {
                        c9f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    kq7Var.f(null);
                }
                return obj;
            }
        }
        awaVar = new awa(this, qz2Var);
        Object obj3 = awaVar.c;
        i = awaVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
