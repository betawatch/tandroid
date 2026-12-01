// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class el4 extends alb implements hu4 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ el4(Object obj, Object obj2, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new el4((fl4) this.c, (wfa) obj2, dy2Var, (byte) 0);
            case 1:
                return new el4((xoa) this.c, (lea) obj2, dy2Var, (byte) 1);
            default:
                return new el4((d4d) obj2, dy2Var);
        }
    }

    @Override // hu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
        }
        return ((el4) create(yy2Var, dy2Var)).invokeSuspend(jecVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x01d9, code lost:
    
        if (r0.a(r6, r20) == r7) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0222, code lost:
    
        if (r5.e(r0, uoa.b, r20) == r7) goto L112;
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
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        jec jecVar;
        wi1 wi1Var;
        Object obj2;
        l11 l11Var;
        l11 l11Var2;
        jb1 jb1Var;
        ek1 ek1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        jec jecVar2 = jec.a;
        zy2 zy2Var = zy2.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                fl4 fl4Var = (fl4) this.c;
                yfa yfaVar = fl4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    l3f.b(obj);
                    ml4 ml4Var = ml4.a;
                    this.b = (byte) 1;
                    b = ml4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        l3f.b(obj);
                        Boolean b5 = yfaVar.a.b();
                        if ((b5 == null && (b5 = yfaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            ik4 ik4Var = fl4Var.a;
                            kk4 kk4Var = new kk4((byte) 4);
                            ik4Var.a();
                            ik4Var.j.add(kk4Var);
                        } else {
                            qzd.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return jecVar2;
                    }
                    l3f.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((xz2) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                qzd.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return jecVar2;
            case 1:
                lea leaVar = (lea) obj3;
                xoa xoaVar = (xoa) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (xoaVar.d(leaVar)) {
                        pea a = xoaVar.b.a(leaVar.a);
                        xoaVar.h = lea.a(leaVar, a, null, null, 4);
                        vea veaVar = xoaVar.c;
                        j0e.b(ike.a(veaVar.e), new tea(veaVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    l3f.b(obj);
                    u83 u83Var = xoaVar.e;
                    voa voaVar = new voa(xoaVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            l3f.b(obj);
                            return jecVar2;
                        }
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l3f.b(obj);
                }
                return jecVar2;
            default:
                d4d d4dVar = (d4d) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    l3f.b(obj);
                    if (((AtomicInteger) ((red) d4dVar.e).a).get() <= 0) {
                        qmb.g("Check failed.");
                    }
                    ewe.a(((yy2) d4dVar.b).c());
                    wi1 wi1Var2 = (wi1) d4dVar.c;
                    l11Var = (l11) d4dVar.d;
                    this.c = wi1Var2;
                    this.b = b3;
                    l11Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = l11.c;
                    Unsafe unsafe = dx.a;
                    long j = l11.x;
                    ek1 ek1Var2 = (ek1) unsafe.getObjectVolatile(l11Var, j);
                    while (!l11Var.s()) {
                    }
                    Throwable l = l11Var.l();
                    int i = jva.a;
                    throw l;
                }
                if (b7 == 1) {
                    wi1 wi1Var3 = (wi1) this.c;
                    l3f.b(obj);
                    wi1Var = wi1Var3;
                    jecVar = jecVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        l3f.b(obj);
                        jecVar = jecVar2;
                        jecVar2 = jecVar;
                        if (((AtomicInteger) ((red) d4dVar.e).a).decrementAndGet() == 0) {
                            return jecVar2;
                        }
                        b3 = 1;
                        ewe.a(((yy2) d4dVar.b).c());
                        wi1 wi1Var22 = (wi1) d4dVar.c;
                        l11Var = (l11) d4dVar.d;
                        this.c = wi1Var22;
                        this.b = b3;
                        l11Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = l11.c;
                        Unsafe unsafe2 = dx.a;
                        long j2 = l11.x;
                        ek1 ek1Var22 = (ek1) unsafe2.getObjectVolatile(l11Var, j2);
                        while (!l11Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(l11Var);
                            long j3 = n11.b;
                            l11 l11Var3 = l11Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (ek1Var22.d == j4) {
                                l11Var2 = l11Var3;
                            } else {
                                l11Var2 = l11Var3;
                                ek1 h = l11Var2.h(j4, ek1Var22);
                                if (h == null) {
                                    l11Var = l11Var2;
                                } else {
                                    ek1Var22 = h;
                                }
                            }
                            l11Var = l11Var2;
                            long j5 = j2;
                            ek1 ek1Var3 = ek1Var22;
                            Object C = l11Var.C(ek1Var3, i2, andIncrement, null);
                            yd3 yd3Var = n11.m;
                            if (C != yd3Var) {
                                wi1 wi1Var4 = wi1Var22;
                                yd3 yd3Var2 = n11.o;
                                if (C != yd3Var2) {
                                    jecVar = jecVar2;
                                    if (C == n11.n) {
                                        jb1 a2 = a1e.a(sve.a(this));
                                        try {
                                            Object C2 = l11Var.C(ek1Var3, i2, andIncrement, a2);
                                            jb1Var = a2;
                                            if (C2 != yd3Var) {
                                                if (C2 != yd3Var2) {
                                                    ek1Var3.b();
                                                    jb1Var.A(C2, null);
                                                } else {
                                                    if (andIncrement < l11Var.o()) {
                                                        ek1Var3.b();
                                                    }
                                                    ek1 ek1Var4 = (ek1) dx.a.getObjectVolatile(l11Var, j5);
                                                    while (true) {
                                                        if (l11Var.s()) {
                                                            jb1Var.resumeWith(new bj9(l11Var.l()));
                                                        } else {
                                                            long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(l11Var);
                                                            long j6 = n11.b;
                                                            long j7 = andIncrement2 / j6;
                                                            int i3 = (int) (andIncrement2 % j6);
                                                            if (ek1Var4.d == j7) {
                                                                ek1Var = ek1Var4;
                                                            } else {
                                                                ek1 h2 = l11Var.h(j7, ek1Var4);
                                                                if (h2 != null) {
                                                                    ek1Var = h2;
                                                                } else {
                                                                    continue;
                                                                }
                                                            }
                                                            jb1 jb1Var2 = jb1Var;
                                                            Object C3 = l11Var.C(ek1Var, i3, andIncrement2, jb1Var2);
                                                            ek1 ek1Var5 = ek1Var;
                                                            jb1Var = jb1Var2;
                                                            if (C3 == n11.m) {
                                                                jb1Var.a(ek1Var5, i3);
                                                            } else if (C3 == n11.o) {
                                                                if (andIncrement2 < l11Var.o()) {
                                                                    ek1Var5.b();
                                                                }
                                                                ek1Var4 = ek1Var5;
                                                            } else {
                                                                if (C3 == n11.n) {
                                                                    throw new IllegalStateException("unexpected");
                                                                }
                                                                ek1Var5.b();
                                                                jb1Var.A(C3, null);
                                                            }
                                                        }
                                                    }
                                                }
                                                obj2 = jb1Var.q();
                                            } else {
                                                try {
                                                    jb1Var.a(ek1Var3, i2);
                                                    obj2 = jb1Var.q();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    jb1Var.z();
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            jb1Var = a2;
                                        }
                                    } else {
                                        ek1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != zy2Var) {
                                        wi1Var = wi1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return zy2Var;
                                }
                                if (andIncrement < l11Var.o()) {
                                    ek1Var3.b();
                                }
                                wi1Var22 = wi1Var4;
                                ek1Var22 = ek1Var3;
                                j2 = j5;
                            } else {
                                qmb.g("unexpected");
                            }
                        }
                        Throwable l2 = l11Var.l();
                        int i4 = jva.a;
                        throw l2;
                    }
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el4(d4d d4dVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.a = (byte) 2;
        this.d = d4dVar;
    }
}
