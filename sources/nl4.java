// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nl4 extends ajb implements vu4 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nl4(Object obj, Object obj2, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new nl4((ol4) this.c, (pea) obj2, hx2Var, (byte) 0);
            case 1:
                return new nl4((lma) this.c, (gda) obj2, hx2Var, (byte) 1);
            default:
                return new nl4((r7g) obj2, hx2Var);
        }
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        cy2 cy2Var = (cy2) obj;
        hx2 hx2Var = (hx2) obj2;
        switch (b) {
        }
        return ((nl4) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d5, code lost:
    
        if (r0.a(r5, r20) == r6) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x021f, code lost:
    
        if (r4.e(r0, ima.b, r20) == r6) goto L107;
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
    @Override // ih0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        fgf fgfVar;
        gj1 gj1Var;
        Object obj2;
        h21 h21Var;
        h21 h21Var2;
        nk1 nk1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        fgf fgfVar2 = fgf.a;
        dy2 dy2Var = dy2.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ol4 ol4Var = (ol4) this.c;
                rea reaVar = ol4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    x7i.b(obj);
                    ul4 ul4Var = ul4.a;
                    this.b = (byte) 1;
                    b = ul4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            une.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x7i.b(obj);
                        Boolean b5 = reaVar.a.b();
                        if ((b5 == null && (b5 = reaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            rk4 rk4Var = ol4Var.a;
                            tk4 tk4Var = new tk4((byte) 8);
                            rk4Var.a();
                            rk4Var.j.add(tk4Var);
                        } else {
                            i4h.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return fgfVar2;
                    }
                    x7i.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((bz2) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                i4h.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return fgfVar2;
            case 1:
                gda gdaVar = (gda) obj3;
                lma lmaVar = (lma) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (lmaVar.d(gdaVar)) {
                        kda a = lmaVar.b.a(gdaVar.a);
                        lmaVar.h = gda.a(gdaVar, a, null, null, 4);
                        qda qdaVar = lmaVar.c;
                        w4h.b(arh.a(qdaVar.e), new oda(qdaVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    x7i.b(obj);
                    a83 a83Var = lmaVar.e;
                    jma jmaVar = new jma(lmaVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            x7i.b(obj);
                            return fgfVar2;
                        }
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x7i.b(obj);
                }
                return fgfVar2;
            default:
                r7g r7gVar = (r7g) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    x7i.b(obj);
                    if (((AtomicInteger) ((tq9) r7gVar.d).b).get() <= 0) {
                        une.b("Check failed.");
                    }
                    s1i.a(((cy2) r7gVar.a).c());
                    gj1 gj1Var2 = (gj1) r7gVar.b;
                    h21Var = (h21) r7gVar.c;
                    this.c = gj1Var2;
                    this.b = b3;
                    h21Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = h21.c;
                    Unsafe unsafe = jy.a;
                    long j = h21.x;
                    nk1 nk1Var2 = (nk1) unsafe.getObjectVolatile(h21Var, j);
                    while (!h21Var.s()) {
                    }
                    Throwable l = h21Var.l();
                    int i = qta.a;
                    throw l;
                }
                if (b7 == 1) {
                    gj1 gj1Var3 = (gj1) this.c;
                    x7i.b(obj);
                    gj1Var = gj1Var3;
                    fgfVar = fgfVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        x7i.b(obj);
                        fgfVar = fgfVar2;
                        fgfVar2 = fgfVar;
                        if (((AtomicInteger) ((tq9) r7gVar.d).b).decrementAndGet() == 0) {
                            return fgfVar2;
                        }
                        b3 = 1;
                        s1i.a(((cy2) r7gVar.a).c());
                        gj1 gj1Var22 = (gj1) r7gVar.b;
                        h21Var = (h21) r7gVar.c;
                        this.c = gj1Var22;
                        this.b = b3;
                        h21Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = h21.c;
                        Unsafe unsafe2 = jy.a;
                        long j2 = h21.x;
                        nk1 nk1Var22 = (nk1) unsafe2.getObjectVolatile(h21Var, j2);
                        while (!h21Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(h21Var);
                            long j3 = j21.b;
                            h21 h21Var3 = h21Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (nk1Var22.d == j4) {
                                h21Var2 = h21Var3;
                            } else {
                                h21Var2 = h21Var3;
                                nk1 h = h21Var2.h(j4, nk1Var22);
                                if (h == null) {
                                    h21Var = h21Var2;
                                } else {
                                    nk1Var22 = h;
                                }
                            }
                            long j5 = j2;
                            nk1 nk1Var3 = nk1Var22;
                            h21Var = h21Var2;
                            Object C = h21Var.C(nk1Var3, i2, andIncrement, null);
                            xt2 xt2Var = j21.m;
                            if (C != xt2Var) {
                                gj1 gj1Var4 = gj1Var22;
                                xt2 xt2Var2 = j21.o;
                                if (C != xt2Var2) {
                                    fgfVar = fgfVar2;
                                    if (C == j21.n) {
                                        xb1 a2 = m6h.a(c1i.a(this));
                                        try {
                                            Object C2 = h21Var.C(nk1Var3, i2, andIncrement, a2);
                                            if (C2 == xt2Var) {
                                                a2.a(nk1Var3, i2);
                                            } else if (C2 != xt2Var2) {
                                                nk1Var3.b();
                                                a2.A(C2, null);
                                            } else {
                                                if (andIncrement < h21Var.o()) {
                                                    nk1Var3.b();
                                                }
                                                nk1 nk1Var4 = (nk1) jy.a.getObjectVolatile(h21Var, j5);
                                                while (true) {
                                                    if (h21Var.s()) {
                                                        a2.resumeWith(new oi9(h21Var.l()));
                                                    } else {
                                                        long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(h21Var);
                                                        long j6 = j21.b;
                                                        long j7 = andIncrement2 / j6;
                                                        int i3 = (int) (andIncrement2 % j6);
                                                        if (nk1Var4.d == j7) {
                                                            nk1Var = nk1Var4;
                                                        } else {
                                                            nk1 h2 = h21Var.h(j7, nk1Var4);
                                                            if (h2 != null) {
                                                                nk1Var = h2;
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                        Object C3 = h21Var.C(nk1Var, i3, andIncrement2, a2);
                                                        nk1 nk1Var5 = nk1Var;
                                                        if (C3 == j21.m) {
                                                            a2.a(nk1Var5, i3);
                                                        } else if (C3 == j21.o) {
                                                            if (andIncrement2 < h21Var.o()) {
                                                                nk1Var5.b();
                                                            }
                                                            nk1Var4 = nk1Var5;
                                                        } else {
                                                            if (C3 == j21.n) {
                                                                throw new IllegalStateException("unexpected");
                                                            }
                                                            nk1Var5.b();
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
                                        nk1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != dy2Var) {
                                        gj1Var = gj1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return dy2Var;
                                }
                                if (andIncrement < h21Var.o()) {
                                    nk1Var3.b();
                                }
                                gj1Var22 = gj1Var4;
                                nk1Var22 = nk1Var3;
                                j2 = j5;
                            } else {
                                une.b("unexpected");
                            }
                        }
                        Throwable l2 = h21Var.l();
                        int i4 = qta.a;
                        throw l2;
                    }
                    une.b("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl4(r7g r7gVar, hx2 hx2Var) {
        super(2, hx2Var);
        this.a = (byte) 2;
        this.d = r7gVar;
    }
}
