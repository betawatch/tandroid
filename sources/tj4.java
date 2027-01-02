// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tj4 extends sdb implements bt4 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tj4(Object obj, Object obj2, iw2 iw2Var, byte b) {
        super(2, iw2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new tj4((uj4) this.c, (daa) obj2, iw2Var, (byte) 0);
            case 1:
                return new tj4((qha) this.c, (t8a) obj2, iw2Var, (byte) 1);
            default:
                return new tj4((f8a) obj2, iw2Var);
        }
    }

    @Override // bt4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        egf egfVar = egf.a;
        cx2 cx2Var = (cx2) obj;
        iw2 iw2Var = (iw2) obj2;
        switch (b) {
        }
        return ((tj4) create(cx2Var, iw2Var)).invokeSuspend(egfVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d5, code lost:
    
        if (r0.a(r5, r20) == r6) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x021f, code lost:
    
        if (r4.e(r0, nha.b, r20) == r6) goto L107;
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
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        egf egfVar;
        zi1 zi1Var;
        Object obj2;
        c21 c21Var;
        c21 c21Var2;
        gk1 gk1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        egf egfVar2 = egf.a;
        dx2 dx2Var = dx2.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                uj4 uj4Var = (uj4) this.c;
                faa faaVar = uj4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    d8i.b(obj);
                    bk4 bk4Var = bk4.a;
                    this.b = (byte) 1;
                    b = bk4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d8i.b(obj);
                        Boolean b5 = faaVar.a.b();
                        if ((b5 == null && (b5 = faaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            xi4 xi4Var = uj4Var.a;
                            zi4 zi4Var = new zi4((byte) 8);
                            xi4Var.a();
                            xi4Var.j.add(zi4Var);
                        } else {
                            c4h.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return egfVar2;
                    }
                    d8i.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((by2) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                c4h.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return egfVar2;
            case 1:
                t8a t8aVar = (t8a) obj3;
                qha qhaVar = (qha) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (qhaVar.d(t8aVar)) {
                        x8a a = qhaVar.b.a(t8aVar.a);
                        qhaVar.h = t8a.a(t8aVar, a, null, null, 4);
                        d9a d9aVar = qhaVar.c;
                        v4h.b(uqh.a(d9aVar.e), new b9a(d9aVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    d8i.b(obj);
                    w63 w63Var = qhaVar.e;
                    oha ohaVar = new oha(qhaVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            d8i.b(obj);
                            return egfVar2;
                        }
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d8i.b(obj);
                }
                return egfVar2;
            default:
                f8a f8aVar = (f8a) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    d8i.b(obj);
                    if (((AtomicInteger) ((mm9) f8aVar.d).b).get() <= 0) {
                        fce.b("Check failed.");
                    }
                    r1i.a(((cx2) f8aVar.a).c());
                    zi1 zi1Var2 = (zi1) f8aVar.b;
                    c21Var = (c21) f8aVar.c;
                    this.c = zi1Var2;
                    this.b = b3;
                    c21Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = c21.c;
                    Unsafe unsafe = iy.a;
                    long j = c21.x;
                    gk1 gk1Var2 = (gk1) unsafe.getObjectVolatile(c21Var, j);
                    while (!c21Var.s()) {
                    }
                    Throwable l = c21Var.l();
                    int i = uoa.a;
                    throw l;
                }
                if (b7 == 1) {
                    zi1 zi1Var3 = (zi1) this.c;
                    d8i.b(obj);
                    zi1Var = zi1Var3;
                    egfVar = egfVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        d8i.b(obj);
                        egfVar = egfVar2;
                        egfVar2 = egfVar;
                        if (((AtomicInteger) ((mm9) f8aVar.d).b).decrementAndGet() == 0) {
                            return egfVar2;
                        }
                        b3 = 1;
                        r1i.a(((cx2) f8aVar.a).c());
                        zi1 zi1Var22 = (zi1) f8aVar.b;
                        c21Var = (c21) f8aVar.c;
                        this.c = zi1Var22;
                        this.b = b3;
                        c21Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = c21.c;
                        Unsafe unsafe2 = iy.a;
                        long j2 = c21.x;
                        gk1 gk1Var22 = (gk1) unsafe2.getObjectVolatile(c21Var, j2);
                        while (!c21Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(c21Var);
                            long j3 = e21.b;
                            c21 c21Var3 = c21Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (gk1Var22.d == j4) {
                                c21Var2 = c21Var3;
                            } else {
                                c21Var2 = c21Var3;
                                gk1 h = c21Var2.h(j4, gk1Var22);
                                if (h == null) {
                                    c21Var = c21Var2;
                                } else {
                                    gk1Var22 = h;
                                }
                            }
                            long j5 = j2;
                            gk1 gk1Var3 = gk1Var22;
                            c21Var = c21Var2;
                            Object C = c21Var.C(gk1Var3, i2, andIncrement, null);
                            za4 za4Var = e21.m;
                            if (C != za4Var) {
                                zi1 zi1Var4 = zi1Var22;
                                za4 za4Var2 = e21.o;
                                if (C != za4Var2) {
                                    egfVar = egfVar2;
                                    if (C == e21.n) {
                                        rb1 a2 = w6h.a(f1i.a(this));
                                        try {
                                            Object C2 = c21Var.C(gk1Var3, i2, andIncrement, a2);
                                            if (C2 == za4Var) {
                                                a2.a(gk1Var3, i2);
                                            } else if (C2 != za4Var2) {
                                                gk1Var3.b();
                                                a2.A(C2, null);
                                            } else {
                                                if (andIncrement < c21Var.o()) {
                                                    gk1Var3.b();
                                                }
                                                gk1 gk1Var4 = (gk1) iy.a.getObjectVolatile(c21Var, j5);
                                                while (true) {
                                                    if (c21Var.s()) {
                                                        a2.resumeWith(new te9(c21Var.l()));
                                                    } else {
                                                        long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(c21Var);
                                                        long j6 = e21.b;
                                                        long j7 = andIncrement2 / j6;
                                                        int i3 = (int) (andIncrement2 % j6);
                                                        if (gk1Var4.d == j7) {
                                                            gk1Var = gk1Var4;
                                                        } else {
                                                            gk1 h2 = c21Var.h(j7, gk1Var4);
                                                            if (h2 != null) {
                                                                gk1Var = h2;
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                        Object C3 = c21Var.C(gk1Var, i3, andIncrement2, a2);
                                                        gk1 gk1Var5 = gk1Var;
                                                        if (C3 == e21.m) {
                                                            a2.a(gk1Var5, i3);
                                                        } else if (C3 == e21.o) {
                                                            if (andIncrement2 < c21Var.o()) {
                                                                gk1Var5.b();
                                                            }
                                                            gk1Var4 = gk1Var5;
                                                        } else {
                                                            if (C3 == e21.n) {
                                                                throw new IllegalStateException("unexpected");
                                                            }
                                                            gk1Var5.b();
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
                                        gk1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != dx2Var) {
                                        zi1Var = zi1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return dx2Var;
                                }
                                if (andIncrement < c21Var.o()) {
                                    gk1Var3.b();
                                }
                                zi1Var22 = zi1Var4;
                                gk1Var22 = gk1Var3;
                                j2 = j5;
                            } else {
                                fce.b("unexpected");
                            }
                        }
                        Throwable l2 = c21Var.l();
                        int i4 = uoa.a;
                        throw l2;
                    }
                    fce.b("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj4(f8a f8aVar, iw2 iw2Var) {
        super(2, iw2Var);
        this.a = (byte) 2;
        this.d = f8aVar;
    }
}
