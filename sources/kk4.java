// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class kk4 extends yib implements kt4 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kk4(Object obj, Object obj2, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new kk4((lk4) this.c, (sda) obj2, fy2Var, (byte) 0);
            case 1:
                return new kk4((tma) this.c, (hca) obj2, fy2Var, (byte) 1);
            default:
                return new kk4((t1d) obj2, fy2Var);
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        az2 az2Var = (az2) obj;
        fy2 fy2Var = (fy2) obj2;
        switch (b) {
        }
        return ((kk4) create(az2Var, fy2Var)).invokeSuspend(iccVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x01d9, code lost:
    
        if (r0.a(r6, r20) == r7) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0222, code lost:
    
        if (r5.e(r0, qma.b, r20) == r7) goto L112;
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
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        icc iccVar;
        ij1 ij1Var;
        Object obj2;
        z11 z11Var;
        z11 z11Var2;
        xb1 xb1Var;
        qk1 qk1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        icc iccVar2 = icc.a;
        bz2 bz2Var = bz2.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                lk4 lk4Var = (lk4) this.c;
                uda udaVar = lk4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    w0f.b(obj);
                    sk4 sk4Var = sk4.a;
                    this.b = (byte) 1;
                    b = sk4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        w0f.b(obj);
                        Boolean b5 = udaVar.a.b();
                        if ((b5 == null && (b5 = udaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            oj4 oj4Var = lk4Var.a;
                            qj4 qj4Var = new qj4((byte) 4);
                            oj4Var.a();
                            oj4Var.j.add(qj4Var);
                        } else {
                            zwd.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return iccVar2;
                    }
                    w0f.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((zz2) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                zwd.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return iccVar2;
            case 1:
                hca hcaVar = (hca) obj3;
                tma tmaVar = (tma) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (tmaVar.d(hcaVar)) {
                        lca a = tmaVar.b.a(hcaVar.a);
                        tmaVar.h = hca.a(hcaVar, a, null, null, 4);
                        rca rcaVar = tmaVar.c;
                        vxd.b(nhe.a(rcaVar.e), new pca(rcaVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    w0f.b(obj);
                    w83 w83Var = tmaVar.e;
                    rma rmaVar = new rma(tmaVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            w0f.b(obj);
                            return iccVar2;
                        }
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w0f.b(obj);
                }
                return iccVar2;
            default:
                t1d t1dVar = (t1d) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    w0f.b(obj);
                    if (((AtomicInteger) ((jcd) t1dVar.e).b).get() <= 0) {
                        okb.g("Check failed.");
                    }
                    qte.a(((az2) t1dVar.b).c());
                    ij1 ij1Var2 = (ij1) t1dVar.c;
                    z11Var = (z11) t1dVar.d;
                    this.c = ij1Var2;
                    this.b = b3;
                    z11Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = z11.c;
                    Unsafe unsafe = fy.a;
                    long j = z11.x;
                    qk1 qk1Var2 = (qk1) unsafe.getObjectVolatile(z11Var, j);
                    while (!z11Var.s()) {
                    }
                    Throwable l = z11Var.l();
                    int i = gta.a;
                    throw l;
                }
                if (b7 == 1) {
                    ij1 ij1Var3 = (ij1) this.c;
                    w0f.b(obj);
                    ij1Var = ij1Var3;
                    iccVar = iccVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        w0f.b(obj);
                        iccVar = iccVar2;
                        iccVar2 = iccVar;
                        if (((AtomicInteger) ((jcd) t1dVar.e).b).decrementAndGet() == 0) {
                            return iccVar2;
                        }
                        b3 = 1;
                        qte.a(((az2) t1dVar.b).c());
                        ij1 ij1Var22 = (ij1) t1dVar.c;
                        z11Var = (z11) t1dVar.d;
                        this.c = ij1Var22;
                        this.b = b3;
                        z11Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = z11.c;
                        Unsafe unsafe2 = fy.a;
                        long j2 = z11.x;
                        qk1 qk1Var22 = (qk1) unsafe2.getObjectVolatile(z11Var, j2);
                        while (!z11Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(z11Var);
                            long j3 = b21.b;
                            z11 z11Var3 = z11Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (qk1Var22.d == j4) {
                                z11Var2 = z11Var3;
                            } else {
                                z11Var2 = z11Var3;
                                qk1 h = z11Var2.h(j4, qk1Var22);
                                if (h == null) {
                                    z11Var = z11Var2;
                                } else {
                                    qk1Var22 = h;
                                }
                            }
                            z11Var = z11Var2;
                            long j5 = j2;
                            qk1 qk1Var3 = qk1Var22;
                            Object C = z11Var.C(qk1Var3, i2, andIncrement, null);
                            ky5 ky5Var = b21.m;
                            if (C != ky5Var) {
                                ij1 ij1Var4 = ij1Var22;
                                ky5 ky5Var2 = b21.o;
                                if (C != ky5Var2) {
                                    iccVar = iccVar2;
                                    if (C == b21.n) {
                                        xb1 a2 = lyd.a(hte.a(this));
                                        try {
                                            Object C2 = z11Var.C(qk1Var3, i2, andIncrement, a2);
                                            xb1Var = a2;
                                            if (C2 != ky5Var) {
                                                if (C2 != ky5Var2) {
                                                    qk1Var3.b();
                                                    xb1Var.A(C2, null);
                                                } else {
                                                    if (andIncrement < z11Var.o()) {
                                                        qk1Var3.b();
                                                    }
                                                    qk1 qk1Var4 = (qk1) fy.a.getObjectVolatile(z11Var, j5);
                                                    while (true) {
                                                        if (z11Var.s()) {
                                                            xb1Var.resumeWith(new ah9(z11Var.l()));
                                                        } else {
                                                            long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(z11Var);
                                                            long j6 = b21.b;
                                                            long j7 = andIncrement2 / j6;
                                                            int i3 = (int) (andIncrement2 % j6);
                                                            if (qk1Var4.d == j7) {
                                                                qk1Var = qk1Var4;
                                                            } else {
                                                                qk1 h2 = z11Var.h(j7, qk1Var4);
                                                                if (h2 != null) {
                                                                    qk1Var = h2;
                                                                } else {
                                                                    continue;
                                                                }
                                                            }
                                                            xb1 xb1Var2 = xb1Var;
                                                            Object C3 = z11Var.C(qk1Var, i3, andIncrement2, xb1Var2);
                                                            qk1 qk1Var5 = qk1Var;
                                                            xb1Var = xb1Var2;
                                                            if (C3 == b21.m) {
                                                                xb1Var.a(qk1Var5, i3);
                                                            } else if (C3 == b21.o) {
                                                                if (andIncrement2 < z11Var.o()) {
                                                                    qk1Var5.b();
                                                                }
                                                                qk1Var4 = qk1Var5;
                                                            } else {
                                                                if (C3 == b21.n) {
                                                                    throw new IllegalStateException("unexpected");
                                                                }
                                                                qk1Var5.b();
                                                                xb1Var.A(C3, null);
                                                            }
                                                        }
                                                    }
                                                }
                                                obj2 = xb1Var.q();
                                            } else {
                                                try {
                                                    xb1Var.a(qk1Var3, i2);
                                                    obj2 = xb1Var.q();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    xb1Var.z();
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            xb1Var = a2;
                                        }
                                    } else {
                                        qk1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != bz2Var) {
                                        ij1Var = ij1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return bz2Var;
                                }
                                if (andIncrement < z11Var.o()) {
                                    qk1Var3.b();
                                }
                                ij1Var22 = ij1Var4;
                                qk1Var22 = qk1Var3;
                                j2 = j5;
                            } else {
                                okb.g("unexpected");
                            }
                        }
                        Throwable l2 = z11Var.l();
                        int i4 = gta.a;
                        throw l2;
                    }
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk4(t1d t1dVar, fy2 fy2Var) {
        super(2, fy2Var);
        this.a = (byte) 2;
        this.d = t1dVar;
    }
}
