// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ck4 extends oib implements ft4 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ck4(Object obj, Object obj2, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new ck4((dk4) this.c, (mda) obj2, ix2Var, (byte) 0);
            case 1:
                return new ck4((kma) this.c, (bca) obj2, ix2Var, (byte) 1);
            default:
                return new ck4((i1d) obj2, ix2Var);
        }
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        dy2 dy2Var = (dy2) obj;
        ix2 ix2Var = (ix2) obj2;
        switch (b) {
        }
        return ((ck4) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d5, code lost:
    
        if (r0.a(r5, r20) == r6) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x021f, code lost:
    
        if (r4.e(r0, hma.b, r20) == r6) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x028a, code lost:
    
        if (r3.b(r20) == r6) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0254, code lost:
    
        if (r4 != r6) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0177, code lost:
    
        if (r2.invoke(r0, r20) != r6) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0077  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0177 -> B:8:0x017b). Please report as a decompilation issue!!! */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        xbc xbcVar;
        ki1 ki1Var;
        Object obj2;
        a11 a11Var;
        a11 a11Var2;
        sj1 sj1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        xbc xbcVar2 = xbc.a;
        ey2 ey2Var = ey2.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                dk4 dk4Var = (dk4) this.c;
                oda odaVar = dk4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    k0f.b(obj);
                    kk4 kk4Var = kk4.a;
                    this.b = (byte) 1;
                    b = kk4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        k0f.b(obj);
                        Boolean b5 = odaVar.a.b();
                        if ((b5 == null && (b5 = odaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            gj4 gj4Var = dk4Var.a;
                            uj4 uj4Var = new uj4((byte) 2);
                            gj4Var.a();
                            gj4Var.j.add(uj4Var);
                        } else {
                            jwd.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return xbcVar2;
                    }
                    k0f.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((cz2) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                jwd.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return xbcVar2;
            case 1:
                bca bcaVar = (bca) obj3;
                kma kmaVar = (kma) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (kmaVar.d(bcaVar)) {
                        fca a = kmaVar.b.a(bcaVar.a);
                        kmaVar.h = bca.a(bcaVar, a, null, null, 4);
                        lca lcaVar = kmaVar.c;
                        cxd.b(uge.a(lcaVar.e), new jca(lcaVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    k0f.b(obj);
                    x73 x73Var = kmaVar.e;
                    ima imaVar = new ima(kmaVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            k0f.b(obj);
                            return xbcVar2;
                        }
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    k0f.b(obj);
                }
                return xbcVar2;
            default:
                i1d i1dVar = (i1d) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    k0f.b(obj);
                    if (((AtomicInteger) ((wbd) i1dVar.e).b).get() <= 0) {
                        wtb.i("Check failed.");
                    }
                    dte.a(((dy2) i1dVar.b).c());
                    ki1 ki1Var2 = (ki1) i1dVar.c;
                    a11Var = (a11) i1dVar.d;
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
                    int i = xsa.a;
                    throw l;
                }
                if (b7 == 1) {
                    ki1 ki1Var3 = (ki1) this.c;
                    k0f.b(obj);
                    ki1Var = ki1Var3;
                    xbcVar = xbcVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        k0f.b(obj);
                        xbcVar = xbcVar2;
                        xbcVar2 = xbcVar;
                        if (((AtomicInteger) ((wbd) i1dVar.e).b).decrementAndGet() == 0) {
                            return xbcVar2;
                        }
                        b3 = 1;
                        dte.a(((dy2) i1dVar.b).c());
                        ki1 ki1Var22 = (ki1) i1dVar.c;
                        a11Var = (a11) i1dVar.d;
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
                            long j5 = j2;
                            sj1 sj1Var3 = sj1Var22;
                            a11Var = a11Var2;
                            Object C = a11Var.C(sj1Var3, i2, andIncrement, null);
                            px5 px5Var = c11.m;
                            if (C != px5Var) {
                                ki1 ki1Var4 = ki1Var22;
                                px5 px5Var2 = c11.o;
                                if (C != px5Var2) {
                                    xbcVar = xbcVar2;
                                    if (C == c11.n) {
                                        xa1 a2 = vxd.a(use.a(this));
                                        try {
                                            Object C2 = a11Var.C(sj1Var3, i2, andIncrement, a2);
                                            if (C2 == px5Var) {
                                                a2.a(sj1Var3, i2);
                                            } else if (C2 != px5Var2) {
                                                sj1Var3.b();
                                                a2.A(C2, null);
                                            } else {
                                                if (andIncrement < a11Var.o()) {
                                                    sj1Var3.b();
                                                }
                                                sj1 sj1Var4 = (sj1) ex.a.getObjectVolatile(a11Var, j5);
                                                while (true) {
                                                    if (a11Var.s()) {
                                                        a2.resumeWith(new qg9(a11Var.l()));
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
                                                        Object C3 = a11Var.C(sj1Var, i3, andIncrement2, a2);
                                                        sj1 sj1Var5 = sj1Var;
                                                        if (C3 == c11.m) {
                                                            a2.a(sj1Var5, i3);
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
                                        sj1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != ey2Var) {
                                        ki1Var = ki1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return ey2Var;
                                }
                                if (andIncrement < a11Var.o()) {
                                    sj1Var3.b();
                                }
                                ki1Var22 = ki1Var4;
                                sj1Var22 = sj1Var3;
                                j2 = j5;
                            } else {
                                wtb.i("unexpected");
                            }
                        }
                        Throwable l2 = a11Var.l();
                        int i4 = xsa.a;
                        throw l2;
                    }
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck4(i1d i1dVar, ix2 ix2Var) {
        super(2, ix2Var);
        this.a = (byte) 2;
        this.d = i1dVar;
    }
}
