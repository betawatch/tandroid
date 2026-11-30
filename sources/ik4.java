// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ik4 extends vjb implements kt4 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ik4(Object obj, Object obj2, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new ik4((jk4) this.c, (sea) obj2, kx2Var, (byte) 0);
            case 1:
                return new ik4((rna) this.c, (hda) obj2, kx2Var, (byte) 1);
            default:
                return new ik4((a3d) obj2, kx2Var);
        }
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        fy2 fy2Var = (fy2) obj;
        kx2 kx2Var = (kx2) obj2;
        switch (b) {
        }
        return ((ik4) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x01d9, code lost:
    
        if (r0.a(r6, r20) == r7) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0222, code lost:
    
        if (r5.e(r0, ona.b, r20) == r7) goto L112;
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
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        edc edcVar;
        ki1 ki1Var;
        Object obj2;
        a11 a11Var;
        a11 a11Var2;
        xa1 xa1Var;
        sj1 sj1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        edc edcVar2 = edc.a;
        gy2 gy2Var = gy2.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                jk4 jk4Var = (jk4) this.c;
                uea ueaVar = jk4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    e2f.b(obj);
                    pk4 pk4Var = pk4.a;
                    this.b = (byte) 1;
                    b = pk4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            llb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        e2f.b(obj);
                        Boolean b5 = ueaVar.a.b();
                        if ((b5 == null && (b5 = ueaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            mj4 mj4Var = jk4Var.a;
                            oj4 oj4Var = new oj4((byte) 4);
                            mj4Var.a();
                            mj4Var.j.add(oj4Var);
                        } else {
                            jyd.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return edcVar2;
                    }
                    e2f.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((ez2) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                jyd.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return edcVar2;
            case 1:
                hda hdaVar = (hda) obj3;
                rna rnaVar = (rna) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (rnaVar.d(hdaVar)) {
                        lda a = rnaVar.b.a(hdaVar.a);
                        rnaVar.h = hda.a(hdaVar, a, null, null, 4);
                        rda rdaVar = rnaVar.c;
                        czd.b(yie.a(rdaVar.e), new pda(rdaVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    e2f.b(obj);
                    a83 a83Var = rnaVar.e;
                    pna pnaVar = new pna(rnaVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            e2f.b(obj);
                            return edcVar2;
                        }
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e2f.b(obj);
                }
                return edcVar2;
            default:
                a3d a3dVar = (a3d) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    e2f.b(obj);
                    if (((AtomicInteger) ((pdd) a3dVar.e).b).get() <= 0) {
                        llb.g("Check failed.");
                    }
                    yue.a(((fy2) a3dVar.b).c());
                    ki1 ki1Var2 = (ki1) a3dVar.c;
                    a11Var = (a11) a3dVar.d;
                    this.c = ki1Var2;
                    this.b = b3;
                    a11Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = a11.c;
                    Unsafe unsafe = ex.a;
                    long j = a11.x;
                    sj1 sj1Var2 = (sj1) unsafe.getObjectVolatile(a11Var, j);
                    while (!a11Var.s()) {
                    }
                    Throwable l = a11Var.l();
                    int i = fua.a;
                    throw l;
                }
                if (b7 == 1) {
                    ki1 ki1Var3 = (ki1) this.c;
                    e2f.b(obj);
                    ki1Var = ki1Var3;
                    edcVar = edcVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        e2f.b(obj);
                        edcVar = edcVar2;
                        edcVar2 = edcVar;
                        if (((AtomicInteger) ((pdd) a3dVar.e).b).decrementAndGet() == 0) {
                            return edcVar2;
                        }
                        b3 = 1;
                        yue.a(((fy2) a3dVar.b).c());
                        ki1 ki1Var22 = (ki1) a3dVar.c;
                        a11Var = (a11) a3dVar.d;
                        this.c = ki1Var22;
                        this.b = b3;
                        a11Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = a11.c;
                        Unsafe unsafe2 = ex.a;
                        long j2 = a11.x;
                        sj1 sj1Var22 = (sj1) unsafe2.getObjectVolatile(a11Var, j2);
                        while (!a11Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(a11Var);
                            long j3 = c11.b;
                            a11 a11Var3 = a11Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (sj1Var22.d == j4) {
                                a11Var2 = a11Var3;
                            } else {
                                a11Var2 = a11Var3;
                                sj1 h = a11Var2.h(j4, sj1Var22);
                                if (h == null) {
                                    a11Var = a11Var2;
                                } else {
                                    sj1Var22 = h;
                                }
                            }
                            a11Var = a11Var2;
                            long j5 = j2;
                            sj1 sj1Var3 = sj1Var22;
                            Object C = a11Var.C(sj1Var3, i2, andIncrement, null);
                            sy5 sy5Var = c11.m;
                            if (C != sy5Var) {
                                ki1 ki1Var4 = ki1Var22;
                                sy5 sy5Var2 = c11.o;
                                if (C != sy5Var2) {
                                    edcVar = edcVar2;
                                    if (C == c11.n) {
                                        xa1 a2 = szd.a(pue.a(this));
                                        try {
                                            Object C2 = a11Var.C(sj1Var3, i2, andIncrement, a2);
                                            xa1Var = a2;
                                            if (C2 != sy5Var) {
                                                if (C2 != sy5Var2) {
                                                    sj1Var3.b();
                                                    xa1Var.A(C2, null);
                                                } else {
                                                    if (andIncrement < a11Var.o()) {
                                                        sj1Var3.b();
                                                    }
                                                    sj1 sj1Var4 = (sj1) ex.a.getObjectVolatile(a11Var, j5);
                                                    while (true) {
                                                        if (a11Var.s()) {
                                                            xa1Var.resumeWith(new xh9(a11Var.l()));
                                                        } else {
                                                            long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(a11Var);
                                                            long j6 = c11.b;
                                                            long j7 = andIncrement2 / j6;
                                                            int i3 = (int) (andIncrement2 % j6);
                                                            if (sj1Var4.d == j7) {
                                                                sj1Var = sj1Var4;
                                                            } else {
                                                                sj1 h2 = a11Var.h(j7, sj1Var4);
                                                                if (h2 != null) {
                                                                    sj1Var = h2;
                                                                } else {
                                                                    continue;
                                                                }
                                                            }
                                                            xa1 xa1Var2 = xa1Var;
                                                            Object C3 = a11Var.C(sj1Var, i3, andIncrement2, xa1Var2);
                                                            sj1 sj1Var5 = sj1Var;
                                                            xa1Var = xa1Var2;
                                                            if (C3 == c11.m) {
                                                                xa1Var.a(sj1Var5, i3);
                                                            } else if (C3 == c11.o) {
                                                                if (andIncrement2 < a11Var.o()) {
                                                                    sj1Var5.b();
                                                                }
                                                                sj1Var4 = sj1Var5;
                                                            } else {
                                                                if (C3 == c11.n) {
                                                                    throw new IllegalStateException("unexpected");
                                                                }
                                                                sj1Var5.b();
                                                                xa1Var.A(C3, null);
                                                            }
                                                        }
                                                    }
                                                }
                                                obj2 = xa1Var.q();
                                            } else {
                                                try {
                                                    xa1Var.a(sj1Var3, i2);
                                                    obj2 = xa1Var.q();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    xa1Var.z();
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            xa1Var = a2;
                                        }
                                    } else {
                                        sj1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != gy2Var) {
                                        ki1Var = ki1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return gy2Var;
                                }
                                if (andIncrement < a11Var.o()) {
                                    sj1Var3.b();
                                }
                                ki1Var22 = ki1Var4;
                                sj1Var22 = sj1Var3;
                                j2 = j5;
                            } else {
                                llb.g("unexpected");
                            }
                        }
                        Throwable l2 = a11Var.l();
                        int i4 = fua.a;
                        throw l2;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik4(a3d a3dVar, kx2 kx2Var) {
        super(2, kx2Var);
        this.a = (byte) 2;
        this.d = a3dVar;
    }
}
