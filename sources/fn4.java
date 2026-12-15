// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fn4 extends dqb implements hw4 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fn4(Object obj, Object obj2, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new fn4((gn4) this.c, (gka) obj2, qz2Var, (byte) 0);
            case 1:
                return new fn4((jta) this.c, (uia) obj2, qz2Var, (byte) 1);
            default:
                return new fn4((aia) obj2, qz2Var);
        }
    }

    @Override // hw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((fn4) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x01d9, code lost:
    
        if (r0.a(r6, r20) == r7) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0222, code lost:
    
        if (r5.e(r0, gta.b, r20) == r7) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x028d, code lost:
    
        if (r4.b(r20) == r7) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0257, code lost:
    
        if (r5 != r7) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x017c, code lost:
    
        if (r2.invoke(r0, r20) != r7) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0078  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x017c -> B:8:0x0180). Please report as a decompilation issue!!! */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        ojc ojcVar;
        uj1 uj1Var;
        Object obj2;
        i21 i21Var;
        i21 i21Var2;
        jc1 jc1Var;
        cl1 cl1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        ojc ojcVar2 = ojc.a;
        m03 m03Var = m03.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                gn4 gn4Var = (gn4) this.c;
                ika ikaVar = gn4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    c9f.b(obj);
                    mn4 mn4Var = mn4.a;
                    this.b = (byte) 1;
                    b = mn4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c9f.b(obj);
                        Boolean b5 = ikaVar.a.b();
                        if ((b5 == null && (b5 = ikaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            jm4 jm4Var = gn4Var.a;
                            lm4 lm4Var = new lm4((byte) 4);
                            jm4Var.a();
                            jm4Var.j.add(lm4Var);
                        } else {
                            b5e.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return ojcVar2;
                    }
                    c9f.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((k13) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                b5e.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return ojcVar2;
            case 1:
                uia uiaVar = (uia) obj3;
                jta jtaVar = (jta) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (jtaVar.d(uiaVar)) {
                        yia a = jtaVar.b.a(uiaVar.a);
                        jtaVar.h = uia.a(uiaVar, a, null, null, 4);
                        eja ejaVar = jtaVar.c;
                        u5e.b(xpe.a(ejaVar.e), new cja(ejaVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    c9f.b(obj);
                    ja3 ja3Var = jtaVar.e;
                    hta htaVar = new hta(jtaVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            c9f.b(obj);
                            return ojcVar2;
                        }
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c9f.b(obj);
                }
                return ojcVar2;
            default:
                aia aiaVar = (aia) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    c9f.b(obj);
                    if (((AtomicInteger) ((ckd) aiaVar.e).a).get() <= 0) {
                        trb.b("Check failed.");
                    }
                    u1f.a(((l03) aiaVar.b).c());
                    uj1 uj1Var2 = (uj1) aiaVar.c;
                    i21Var = (i21) aiaVar.d;
                    this.c = uj1Var2;
                    this.b = b3;
                    i21Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = i21.c;
                    Unsafe unsafe = cy.a;
                    long j = i21.x;
                    cl1 cl1Var2 = (cl1) unsafe.getObjectVolatile(i21Var, j);
                    while (!i21Var.s()) {
                    }
                    Throwable l = i21Var.l();
                    int i = d0b.a;
                    throw l;
                }
                if (b7 == 1) {
                    uj1 uj1Var3 = (uj1) this.c;
                    c9f.b(obj);
                    uj1Var = uj1Var3;
                    ojcVar = ojcVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        c9f.b(obj);
                        ojcVar = ojcVar2;
                        ojcVar2 = ojcVar;
                        if (((AtomicInteger) ((ckd) aiaVar.e).a).decrementAndGet() == 0) {
                            return ojcVar2;
                        }
                        b3 = 1;
                        u1f.a(((l03) aiaVar.b).c());
                        uj1 uj1Var22 = (uj1) aiaVar.c;
                        i21Var = (i21) aiaVar.d;
                        this.c = uj1Var22;
                        this.b = b3;
                        i21Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = i21.c;
                        Unsafe unsafe2 = cy.a;
                        long j2 = i21.x;
                        cl1 cl1Var22 = (cl1) unsafe2.getObjectVolatile(i21Var, j2);
                        while (!i21Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(i21Var);
                            long j3 = k21.b;
                            i21 i21Var3 = i21Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (cl1Var22.d == j4) {
                                i21Var2 = i21Var3;
                            } else {
                                i21Var2 = i21Var3;
                                cl1 h = i21Var2.h(j4, cl1Var22);
                                if (h == null) {
                                    i21Var = i21Var2;
                                } else {
                                    cl1Var22 = h;
                                }
                            }
                            i21Var = i21Var2;
                            long j5 = j2;
                            cl1 cl1Var3 = cl1Var22;
                            Object C = i21Var.C(cl1Var3, i2, andIncrement, null);
                            zk9 zk9Var = k21.m;
                            if (C != zk9Var) {
                                uj1 uj1Var4 = uj1Var22;
                                zk9 zk9Var2 = k21.o;
                                if (C != zk9Var2) {
                                    ojcVar = ojcVar2;
                                    if (C == k21.n) {
                                        jc1 a2 = l6e.a(f1f.a(this));
                                        try {
                                            Object C2 = i21Var.C(cl1Var3, i2, andIncrement, a2);
                                            jc1Var = a2;
                                            if (C2 != zk9Var) {
                                                if (C2 != zk9Var2) {
                                                    cl1Var3.b();
                                                    jc1Var.A(C2, null);
                                                } else {
                                                    if (andIncrement < i21Var.o()) {
                                                        cl1Var3.b();
                                                    }
                                                    cl1 cl1Var4 = (cl1) cy.a.getObjectVolatile(i21Var, j5);
                                                    while (true) {
                                                        if (i21Var.s()) {
                                                            jc1Var.resumeWith(new bn9(i21Var.l()));
                                                        } else {
                                                            long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(i21Var);
                                                            long j6 = k21.b;
                                                            long j7 = andIncrement2 / j6;
                                                            int i3 = (int) (andIncrement2 % j6);
                                                            if (cl1Var4.d == j7) {
                                                                cl1Var = cl1Var4;
                                                            } else {
                                                                cl1 h2 = i21Var.h(j7, cl1Var4);
                                                                if (h2 != null) {
                                                                    cl1Var = h2;
                                                                } else {
                                                                    continue;
                                                                }
                                                            }
                                                            jc1 jc1Var2 = jc1Var;
                                                            Object C3 = i21Var.C(cl1Var, i3, andIncrement2, jc1Var2);
                                                            cl1 cl1Var5 = cl1Var;
                                                            jc1Var = jc1Var2;
                                                            if (C3 == k21.m) {
                                                                jc1Var.a(cl1Var5, i3);
                                                            } else if (C3 == k21.o) {
                                                                if (andIncrement2 < i21Var.o()) {
                                                                    cl1Var5.b();
                                                                }
                                                                cl1Var4 = cl1Var5;
                                                            } else {
                                                                if (C3 == k21.n) {
                                                                    throw new IllegalStateException("unexpected");
                                                                }
                                                                cl1Var5.b();
                                                                jc1Var.A(C3, null);
                                                            }
                                                        }
                                                    }
                                                }
                                                obj2 = jc1Var.q();
                                            } else {
                                                try {
                                                    jc1Var.a(cl1Var3, i2);
                                                    obj2 = jc1Var.q();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    jc1Var.z();
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            jc1Var = a2;
                                        }
                                    } else {
                                        cl1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != m03Var) {
                                        uj1Var = uj1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return m03Var;
                                }
                                if (andIncrement < i21Var.o()) {
                                    cl1Var3.b();
                                }
                                uj1Var22 = uj1Var4;
                                cl1Var22 = cl1Var3;
                                j2 = j5;
                            } else {
                                trb.b("unexpected");
                            }
                        }
                        Throwable l2 = i21Var.l();
                        int i4 = d0b.a;
                        throw l2;
                    }
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn4(aia aiaVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.a = (byte) 2;
        this.d = aiaVar;
    }
}
