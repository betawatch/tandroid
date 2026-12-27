// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ur4 extends b0c implements k15 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ur4(Object obj, Object obj2, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new ur4((vr4) this.c, (pta) obj2, p13Var, (byte) 0);
            case 1:
                return new ur4((k2b) this.c, (csa) obj2, p13Var, (byte) 1);
            default:
                return new ur4((ira) obj2, p13Var);
        }
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        k23 k23Var = (k23) obj;
        p13 p13Var = (p13) obj2;
        switch (b) {
        }
        return ((ur4) create(k23Var, p13Var)).invokeSuspend(rdeVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d5, code lost:
    
        if (r0.a(r5, r20) == r6) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x021f, code lost:
    
        if (r4.e(r0, h2b.b, r20) == r6) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x028a, code lost:
    
        if (r3.b(r20) == r6) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0254, code lost:
    
        if (r4 != r6) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0177, code lost:
    
        if (r2.invoke(r0, r20) != r6) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0077  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0177 -> B:8:0x017b). Please report as a decompilation issue!!! */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        rde rdeVar;
        hl1 hl1Var;
        Object obj2;
        u31 u31Var;
        u31 u31Var2;
        qm1 qm1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        rde rdeVar2 = rde.a;
        l23 l23Var = l23.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                vr4 vr4Var = (vr4) this.c;
                rta rtaVar = vr4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    q5h.b(obj);
                    cs4 cs4Var = cs4.a;
                    this.b = (byte) 1;
                    b = cs4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        q5h.b(obj);
                        Boolean b5 = rtaVar.a.b();
                        if ((b5 == null && (b5 = rtaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            yq4 yq4Var = vr4Var.a;
                            ar4 ar4Var = new ar4((byte) 8);
                            yq4Var.a();
                            yq4Var.j.add(ar4Var);
                        } else {
                            y1g.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return rdeVar2;
                    }
                    q5h.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((j33) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                y1g.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return rdeVar2;
            case 1:
                csa csaVar = (csa) obj3;
                k2b k2bVar = (k2b) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (k2bVar.d(csaVar)) {
                        gsa a = k2bVar.b.a(csaVar.a);
                        k2bVar.h = csa.a(csaVar, a, null, null, 4);
                        msa msaVar = k2bVar.c;
                        i2g.b(fng.a(msaVar.e), new ksa(msaVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    q5h.b(obj);
                    lc3 lc3Var = k2bVar.e;
                    i2b i2bVar = new i2b(k2bVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            q5h.b(obj);
                            return rdeVar2;
                        }
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    q5h.b(obj);
                }
                return rdeVar2;
            default:
                ira iraVar = (ira) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    q5h.b(obj);
                    if (((AtomicInteger) ((mgf) iraVar.e).b).get() <= 0) {
                        dld.b("Check failed.");
                    }
                    xyg.a(((k23) iraVar.b).c());
                    hl1 hl1Var2 = (hl1) iraVar.c;
                    u31Var = (u31) iraVar.d;
                    this.c = hl1Var2;
                    this.b = b3;
                    u31Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = u31.c;
                    Unsafe unsafe = cz.a;
                    long j = u31.x;
                    qm1 qm1Var2 = (qm1) unsafe.getObjectVolatile(u31Var, j);
                    while (!u31Var.s()) {
                    }
                    Throwable l = u31Var.l();
                    int i = p9b.a;
                    throw l;
                }
                if (b7 == 1) {
                    hl1 hl1Var3 = (hl1) this.c;
                    q5h.b(obj);
                    hl1Var = hl1Var3;
                    rdeVar = rdeVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        q5h.b(obj);
                        rdeVar = rdeVar2;
                        rdeVar2 = rdeVar;
                        if (((AtomicInteger) ((mgf) iraVar.e).b).decrementAndGet() == 0) {
                            return rdeVar2;
                        }
                        b3 = 1;
                        xyg.a(((k23) iraVar.b).c());
                        hl1 hl1Var22 = (hl1) iraVar.c;
                        u31Var = (u31) iraVar.d;
                        this.c = hl1Var22;
                        this.b = b3;
                        u31Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = u31.c;
                        Unsafe unsafe2 = cz.a;
                        long j2 = u31.x;
                        qm1 qm1Var22 = (qm1) unsafe2.getObjectVolatile(u31Var, j2);
                        while (!u31Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(u31Var);
                            long j3 = w31.b;
                            u31 u31Var3 = u31Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (qm1Var22.d == j4) {
                                u31Var2 = u31Var3;
                            } else {
                                u31Var2 = u31Var3;
                                qm1 h = u31Var2.h(j4, qm1Var22);
                                if (h == null) {
                                    u31Var = u31Var2;
                                } else {
                                    qm1Var22 = h;
                                }
                            }
                            long j5 = j2;
                            qm1 qm1Var3 = qm1Var22;
                            u31Var = u31Var2;
                            Object C = u31Var.C(qm1Var3, i2, andIncrement, null);
                            dy2 dy2Var = w31.m;
                            if (C != dy2Var) {
                                hl1 hl1Var4 = hl1Var22;
                                dy2 dy2Var2 = w31.o;
                                if (C != dy2Var2) {
                                    rdeVar = rdeVar2;
                                    if (C == w31.n) {
                                        td1 a2 = a3g.a(uxg.a(this));
                                        try {
                                            Object C2 = u31Var.C(qm1Var3, i2, andIncrement, a2);
                                            if (C2 == dy2Var) {
                                                a2.a(qm1Var3, i2);
                                            } else if (C2 != dy2Var2) {
                                                qm1Var3.b();
                                                a2.A(C2, null);
                                            } else {
                                                if (andIncrement < u31Var.o()) {
                                                    qm1Var3.b();
                                                }
                                                qm1 qm1Var4 = (qm1) cz.a.getObjectVolatile(u31Var, j5);
                                                while (true) {
                                                    if (u31Var.s()) {
                                                        a2.resumeWith(new ov9(u31Var.l()));
                                                    } else {
                                                        long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(u31Var);
                                                        long j6 = w31.b;
                                                        long j7 = andIncrement2 / j6;
                                                        int i3 = (int) (andIncrement2 % j6);
                                                        if (qm1Var4.d == j7) {
                                                            qm1Var = qm1Var4;
                                                        } else {
                                                            qm1 h2 = u31Var.h(j7, qm1Var4);
                                                            if (h2 != null) {
                                                                qm1Var = h2;
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                        Object C3 = u31Var.C(qm1Var, i3, andIncrement2, a2);
                                                        qm1 qm1Var5 = qm1Var;
                                                        if (C3 == w31.m) {
                                                            a2.a(qm1Var5, i3);
                                                        } else if (C3 == w31.o) {
                                                            if (andIncrement2 < u31Var.o()) {
                                                                qm1Var5.b();
                                                            }
                                                            qm1Var4 = qm1Var5;
                                                        } else {
                                                            if (C3 == w31.n) {
                                                                throw new IllegalStateException("unexpected");
                                                            }
                                                            qm1Var5.b();
                                                            a2.A(C3, null);
                                                        }
                                                    }
                                                }
                                            }
                                            obj2 = a2.q();
                                        } catch (Throwable th) {
                                            a2.z();
                                            throw th;
                                        }
                                    } else {
                                        qm1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != l23Var) {
                                        hl1Var = hl1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return l23Var;
                                }
                                if (andIncrement < u31Var.o()) {
                                    qm1Var3.b();
                                }
                                hl1Var22 = hl1Var4;
                                qm1Var22 = qm1Var3;
                                j2 = j5;
                            } else {
                                dld.b("unexpected");
                            }
                        }
                        Throwable l2 = u31Var.l();
                        int i4 = p9b.a;
                        throw l2;
                    }
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur4(ira iraVar, p13 p13Var) {
        super(2, p13Var);
        this.a = (byte) 2;
        this.d = iraVar;
    }
}
