// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cn4 extends spb implements ew4 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cn4(Object obj, Object obj2, qz2 qz2Var, byte b) {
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
                return new cn4((dn4) this.c, (cka) obj2, qz2Var, (byte) 0);
            case 1:
                return new cn4((fta) this.c, (qia) obj2, qz2Var, (byte) 1);
            default:
                return new cn4((wha) obj2, qz2Var);
        }
    }

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
        }
        return ((cn4) create(l03Var, qz2Var)).invokeSuspend(fjcVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x01d9, code lost:
    
        if (r0.a(r6, r20) == r7) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0222, code lost:
    
        if (r5.e(r0, cta.b, r20) == r7) goto L112;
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
        fjc fjcVar;
        uj1 uj1Var;
        Object obj2;
        i21 i21Var;
        i21 i21Var2;
        jc1 jc1Var;
        cl1 cl1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        fjc fjcVar2 = fjc.a;
        m03 m03Var = m03.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                dn4 dn4Var = (dn4) this.c;
                eka ekaVar = dn4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    q8f.b(obj);
                    jn4 jn4Var = jn4.a;
                    this.b = (byte) 1;
                    b = jn4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            irb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        q8f.b(obj);
                        Boolean b5 = ekaVar.a.b();
                        if ((b5 == null && (b5 = ekaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            gm4 gm4Var = dn4Var.a;
                            im4 im4Var = new im4((byte) 4);
                            gm4Var.a();
                            gm4Var.j.add(im4Var);
                        } else {
                            p4e.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return fjcVar2;
                    }
                    q8f.b(obj);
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
                p4e.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return fjcVar2;
            case 1:
                qia qiaVar = (qia) obj3;
                fta ftaVar = (fta) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (ftaVar.d(qiaVar)) {
                        uia a = ftaVar.b.a(qiaVar.a);
                        ftaVar.h = qia.a(qiaVar, a, null, null, 4);
                        aja ajaVar = ftaVar.c;
                        i5e.b(lpe.a(ajaVar.e), new yia(ajaVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    q8f.b(obj);
                    ja3 ja3Var = ftaVar.e;
                    dta dtaVar = new dta(ftaVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            q8f.b(obj);
                            return fjcVar2;
                        }
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q8f.b(obj);
                }
                return fjcVar2;
            default:
                wha whaVar = (wha) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    q8f.b(obj);
                    if (((AtomicInteger) ((rjd) whaVar.e).a).get() <= 0) {
                        irb.b("Check failed.");
                    }
                    i1f.a(((l03) whaVar.b).c());
                    uj1 uj1Var2 = (uj1) whaVar.c;
                    i21Var = (i21) whaVar.d;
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
                    int i = zza.a;
                    throw l;
                }
                if (b7 == 1) {
                    uj1 uj1Var3 = (uj1) this.c;
                    q8f.b(obj);
                    uj1Var = uj1Var3;
                    fjcVar = fjcVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        q8f.b(obj);
                        fjcVar = fjcVar2;
                        fjcVar2 = fjcVar;
                        if (((AtomicInteger) ((rjd) whaVar.e).a).decrementAndGet() == 0) {
                            return fjcVar2;
                        }
                        b3 = 1;
                        i1f.a(((l03) whaVar.b).c());
                        uj1 uj1Var22 = (uj1) whaVar.c;
                        i21Var = (i21) whaVar.d;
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
                            vk9 vk9Var = k21.m;
                            if (C != vk9Var) {
                                uj1 uj1Var4 = uj1Var22;
                                vk9 vk9Var2 = k21.o;
                                if (C != vk9Var2) {
                                    fjcVar = fjcVar2;
                                    if (C == k21.n) {
                                        jc1 a2 = z5e.a(t0f.a(this));
                                        try {
                                            Object C2 = i21Var.C(cl1Var3, i2, andIncrement, a2);
                                            jc1Var = a2;
                                            if (C2 != vk9Var) {
                                                if (C2 != vk9Var2) {
                                                    cl1Var3.b();
                                                    jc1Var.A(C2, null);
                                                } else {
                                                    if (andIncrement < i21Var.o()) {
                                                        cl1Var3.b();
                                                    }
                                                    cl1 cl1Var4 = (cl1) cy.a.getObjectVolatile(i21Var, j5);
                                                    while (true) {
                                                        if (i21Var.s()) {
                                                            jc1Var.resumeWith(new xm9(i21Var.l()));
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
                                irb.b("unexpected");
                            }
                        }
                        Throwable l2 = i21Var.l();
                        int i4 = zza.a;
                        throw l2;
                    }
                    irb.b("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn4(wha whaVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.a = (byte) 2;
        this.d = whaVar;
    }
}
