// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class om4 extends hob implements rv4 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ om4(Object obj, Object obj2, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new om4((pm4) this.c, (sia) obj2, dz2Var, (byte) 0);
            case 1:
                return new om4((wra) this.c, (gha) obj2, dz2Var, (byte) 1);
            default:
                return new om4((mga) obj2, dz2Var);
        }
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        yz2 yz2Var = (yz2) obj;
        dz2 dz2Var = (dz2) obj2;
        switch (b) {
        }
        return ((om4) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x01d9, code lost:
    
        if (r0.a(r6, r20) == r7) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0222, code lost:
    
        if (r5.e(r0, tra.b, r20) == r7) goto L112;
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
        mhc mhcVar;
        rj1 rj1Var;
        Object obj2;
        i21 i21Var;
        i21 i21Var2;
        gc1 gc1Var;
        zk1 zk1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        mhc mhcVar2 = mhc.a;
        zz2 zz2Var = zz2.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                pm4 pm4Var = (pm4) this.c;
                uia uiaVar = pm4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    w6f.b(obj);
                    vm4 vm4Var = vm4.a;
                    this.b = (byte) 1;
                    b = vm4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        w6f.b(obj);
                        Boolean b5 = uiaVar.a.b();
                        if ((b5 == null && (b5 = uiaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            sl4 sl4Var = pm4Var.a;
                            ul4 ul4Var = new ul4((byte) 4);
                            sl4Var.a();
                            sl4Var.j.add(ul4Var);
                        } else {
                            x2e.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return mhcVar2;
                    }
                    w6f.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((x03) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                x2e.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return mhcVar2;
            case 1:
                gha ghaVar = (gha) obj3;
                wra wraVar = (wra) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (wraVar.d(ghaVar)) {
                        kha a = wraVar.b.a(ghaVar.a);
                        wraVar.h = gha.a(ghaVar, a, null, null, 4);
                        qha qhaVar = wraVar.c;
                        q3e.b(nne.a(qhaVar.e), new oha(qhaVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    w6f.b(obj);
                    v93 v93Var = wraVar.e;
                    ura uraVar = new ura(wraVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            w6f.b(obj);
                            return mhcVar2;
                        }
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w6f.b(obj);
                }
                return mhcVar2;
            default:
                mga mgaVar = (mga) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    w6f.b(obj);
                    if (((AtomicInteger) ((xhd) mgaVar.e).a).get() <= 0) {
                        xpb.d("Check failed.");
                    }
                    nze.a(((yz2) mgaVar.b).c());
                    rj1 rj1Var2 = (rj1) mgaVar.c;
                    i21Var = (i21) mgaVar.d;
                    this.c = rj1Var2;
                    this.b = b3;
                    i21Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = i21.c;
                    Unsafe unsafe = ay.a;
                    long j = i21.x;
                    zk1 zk1Var2 = (zk1) unsafe.getObjectVolatile(i21Var, j);
                    while (!i21Var.s()) {
                    }
                    Throwable l = i21Var.l();
                    int i = pya.a;
                    throw l;
                }
                if (b7 == 1) {
                    rj1 rj1Var3 = (rj1) this.c;
                    w6f.b(obj);
                    rj1Var = rj1Var3;
                    mhcVar = mhcVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        w6f.b(obj);
                        mhcVar = mhcVar2;
                        mhcVar2 = mhcVar;
                        if (((AtomicInteger) ((xhd) mgaVar.e).a).decrementAndGet() == 0) {
                            return mhcVar2;
                        }
                        b3 = 1;
                        nze.a(((yz2) mgaVar.b).c());
                        rj1 rj1Var22 = (rj1) mgaVar.c;
                        i21Var = (i21) mgaVar.d;
                        this.c = rj1Var22;
                        this.b = b3;
                        i21Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = i21.c;
                        Unsafe unsafe2 = ay.a;
                        long j2 = i21.x;
                        zk1 zk1Var22 = (zk1) unsafe2.getObjectVolatile(i21Var, j2);
                        while (!i21Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(i21Var);
                            long j3 = k21.b;
                            i21 i21Var3 = i21Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (zk1Var22.d == j4) {
                                i21Var2 = i21Var3;
                            } else {
                                i21Var2 = i21Var3;
                                zk1 h = i21Var2.h(j4, zk1Var22);
                                if (h == null) {
                                    i21Var = i21Var2;
                                } else {
                                    zk1Var22 = h;
                                }
                            }
                            i21Var = i21Var2;
                            long j5 = j2;
                            zk1 zk1Var3 = zk1Var22;
                            Object C = i21Var.C(zk1Var3, i2, andIncrement, null);
                            qv2 qv2Var = k21.m;
                            if (C != qv2Var) {
                                rj1 rj1Var4 = rj1Var22;
                                qv2 qv2Var2 = k21.o;
                                if (C != qv2Var2) {
                                    mhcVar = mhcVar2;
                                    if (C == k21.n) {
                                        gc1 a2 = h4e.a(zye.a(this));
                                        try {
                                            Object C2 = i21Var.C(zk1Var3, i2, andIncrement, a2);
                                            gc1Var = a2;
                                            if (C2 != qv2Var) {
                                                if (C2 != qv2Var2) {
                                                    zk1Var3.b();
                                                    gc1Var.A(C2, null);
                                                } else {
                                                    if (andIncrement < i21Var.o()) {
                                                        zk1Var3.b();
                                                    }
                                                    zk1 zk1Var4 = (zk1) ay.a.getObjectVolatile(i21Var, j5);
                                                    while (true) {
                                                        if (i21Var.s()) {
                                                            gc1Var.resumeWith(new ul9(i21Var.l()));
                                                        } else {
                                                            long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(i21Var);
                                                            long j6 = k21.b;
                                                            long j7 = andIncrement2 / j6;
                                                            int i3 = (int) (andIncrement2 % j6);
                                                            if (zk1Var4.d == j7) {
                                                                zk1Var = zk1Var4;
                                                            } else {
                                                                zk1 h2 = i21Var.h(j7, zk1Var4);
                                                                if (h2 != null) {
                                                                    zk1Var = h2;
                                                                } else {
                                                                    continue;
                                                                }
                                                            }
                                                            gc1 gc1Var2 = gc1Var;
                                                            Object C3 = i21Var.C(zk1Var, i3, andIncrement2, gc1Var2);
                                                            zk1 zk1Var5 = zk1Var;
                                                            gc1Var = gc1Var2;
                                                            if (C3 == k21.m) {
                                                                gc1Var.a(zk1Var5, i3);
                                                            } else if (C3 == k21.o) {
                                                                if (andIncrement2 < i21Var.o()) {
                                                                    zk1Var5.b();
                                                                }
                                                                zk1Var4 = zk1Var5;
                                                            } else {
                                                                if (C3 == k21.n) {
                                                                    throw new IllegalStateException("unexpected");
                                                                }
                                                                zk1Var5.b();
                                                                gc1Var.A(C3, null);
                                                            }
                                                        }
                                                    }
                                                }
                                                obj2 = gc1Var.q();
                                            } else {
                                                try {
                                                    gc1Var.a(zk1Var3, i2);
                                                    obj2 = gc1Var.q();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    gc1Var.z();
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            gc1Var = a2;
                                        }
                                    } else {
                                        zk1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != zz2Var) {
                                        rj1Var = rj1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return zz2Var;
                                }
                                if (andIncrement < i21Var.o()) {
                                    zk1Var3.b();
                                }
                                rj1Var22 = rj1Var4;
                                zk1Var22 = zk1Var3;
                                j2 = j5;
                            } else {
                                xpb.d("unexpected");
                            }
                        }
                        Throwable l2 = i21Var.l();
                        int i4 = pya.a;
                        throw l2;
                    }
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om4(mga mgaVar, dz2 dz2Var) {
        super(2, dz2Var);
        this.a = (byte) 2;
        this.d = mgaVar;
    }
}
