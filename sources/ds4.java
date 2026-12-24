// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ds4 extends i0c implements q15 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ds4(Object obj, Object obj2, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new ds4((es4) this.c, (wta) obj2, x13Var, (byte) 0);
            case 1:
                return new ds4((s2b) this.c, (ksa) obj2, x13Var, (byte) 1);
            default:
                return new ds4((omd) obj2, x13Var);
        }
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        s23 s23Var = (s23) obj;
        x13 x13Var = (x13) obj2;
        switch (b) {
        }
        return ((ds4) create(s23Var, x13Var)).invokeSuspend(nucVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d5, code lost:
    
        if (r0.a(r5, r20) == r6) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x021f, code lost:
    
        if (r4.e(r0, p2b.b, r20) == r6) goto L107;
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
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        nuc nucVar;
        nl1 nl1Var;
        Object obj2;
        a41 a41Var;
        a41 a41Var2;
        wm1 wm1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        nuc nucVar2 = nuc.a;
        t23 t23Var = t23.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                es4 es4Var = (es4) this.c;
                yta ytaVar = es4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    jmf.b(obj);
                    ks4 ks4Var = ks4.a;
                    this.b = (byte) 1;
                    b = ks4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        jmf.b(obj);
                        Boolean b5 = ytaVar.a.b();
                        if ((b5 == null && (b5 = ytaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            hr4 hr4Var = es4Var.a;
                            jr4 jr4Var = new jr4((byte) 8);
                            hr4Var.a();
                            hr4Var.j.add(jr4Var);
                        } else {
                            rie.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return nucVar2;
                    }
                    jmf.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((r33) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                rie.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return nucVar2;
            case 1:
                ksa ksaVar = (ksa) obj3;
                s2b s2bVar = (s2b) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (s2bVar.d(ksaVar)) {
                        osa a = s2bVar.b.a(ksaVar.a);
                        s2bVar.h = ksa.a(ksaVar, a, null, null, 4);
                        usa usaVar = s2bVar.c;
                        bje.b(v3f.a(usaVar.e), new ssa(usaVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    jmf.b(obj);
                    tc3 tc3Var = s2bVar.e;
                    q2b q2bVar = new q2b(s2bVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            jmf.b(obj);
                            return nucVar2;
                        }
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jmf.b(obj);
                }
                return nucVar2;
            default:
                omd omdVar = (omd) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    jmf.b(obj);
                    if (((AtomicInteger) ((fxd) omdVar.e).b).get() <= 0) {
                        w5c.h("Check failed.");
                    }
                    qff.a(((s23) omdVar.b).c());
                    nl1 nl1Var2 = (nl1) omdVar.c;
                    a41Var = (a41) omdVar.d;
                    this.c = nl1Var2;
                    this.b = b3;
                    a41Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = a41.c;
                    Unsafe unsafe = ez.a;
                    long j = a41.x;
                    wm1 wm1Var2 = (wm1) unsafe.getObjectVolatile(a41Var, j);
                    while (!a41Var.s()) {
                    }
                    Throwable l = a41Var.l();
                    int i = w9b.a;
                    throw l;
                }
                if (b7 == 1) {
                    nl1 nl1Var3 = (nl1) this.c;
                    jmf.b(obj);
                    nl1Var = nl1Var3;
                    nucVar = nucVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        jmf.b(obj);
                        nucVar = nucVar2;
                        nucVar2 = nucVar;
                        if (((AtomicInteger) ((fxd) omdVar.e).b).decrementAndGet() == 0) {
                            return nucVar2;
                        }
                        b3 = 1;
                        qff.a(((s23) omdVar.b).c());
                        nl1 nl1Var22 = (nl1) omdVar.c;
                        a41Var = (a41) omdVar.d;
                        this.c = nl1Var22;
                        this.b = b3;
                        a41Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = a41.c;
                        Unsafe unsafe2 = ez.a;
                        long j2 = a41.x;
                        wm1 wm1Var22 = (wm1) unsafe2.getObjectVolatile(a41Var, j2);
                        while (!a41Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(a41Var);
                            long j3 = c41.b;
                            a41 a41Var3 = a41Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (wm1Var22.d == j4) {
                                a41Var2 = a41Var3;
                            } else {
                                a41Var2 = a41Var3;
                                wm1 h = a41Var2.h(j4, wm1Var22);
                                if (h == null) {
                                    a41Var = a41Var2;
                                } else {
                                    wm1Var22 = h;
                                }
                            }
                            long j5 = j2;
                            wm1 wm1Var3 = wm1Var22;
                            a41Var = a41Var2;
                            Object C = a41Var.C(wm1Var3, i2, andIncrement, null);
                            e36 e36Var = c41.m;
                            if (C != e36Var) {
                                nl1 nl1Var4 = nl1Var22;
                                e36 e36Var2 = c41.o;
                                if (C != e36Var2) {
                                    nucVar = nucVar2;
                                    if (C == c41.n) {
                                        zd1 a2 = tje.a(jef.a(this));
                                        try {
                                            Object C2 = a41Var.C(wm1Var3, i2, andIncrement, a2);
                                            if (C2 == e36Var) {
                                                a2.a(wm1Var3, i2);
                                            } else if (C2 != e36Var2) {
                                                wm1Var3.b();
                                                a2.A(C2, null);
                                            } else {
                                                if (andIncrement < a41Var.o()) {
                                                    wm1Var3.b();
                                                }
                                                wm1 wm1Var4 = (wm1) ez.a.getObjectVolatile(a41Var, j5);
                                                while (true) {
                                                    if (a41Var.s()) {
                                                        a2.resumeWith(new tv9(a41Var.l()));
                                                    } else {
                                                        long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(a41Var);
                                                        long j6 = c41.b;
                                                        long j7 = andIncrement2 / j6;
                                                        int i3 = (int) (andIncrement2 % j6);
                                                        if (wm1Var4.d == j7) {
                                                            wm1Var = wm1Var4;
                                                        } else {
                                                            wm1 h2 = a41Var.h(j7, wm1Var4);
                                                            if (h2 != null) {
                                                                wm1Var = h2;
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                        Object C3 = a41Var.C(wm1Var, i3, andIncrement2, a2);
                                                        wm1 wm1Var5 = wm1Var;
                                                        if (C3 == c41.m) {
                                                            a2.a(wm1Var5, i3);
                                                        } else if (C3 == c41.o) {
                                                            if (andIncrement2 < a41Var.o()) {
                                                                wm1Var5.b();
                                                            }
                                                            wm1Var4 = wm1Var5;
                                                        } else {
                                                            if (C3 == c41.n) {
                                                                throw new IllegalStateException("unexpected");
                                                            }
                                                            wm1Var5.b();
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
                                        wm1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != t23Var) {
                                        nl1Var = nl1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return t23Var;
                                }
                                if (andIncrement < a41Var.o()) {
                                    wm1Var3.b();
                                }
                                nl1Var22 = nl1Var4;
                                wm1Var22 = wm1Var3;
                                j2 = j5;
                            } else {
                                w5c.h("unexpected");
                            }
                        }
                        Throwable l2 = a41Var.l();
                        int i4 = w9b.a;
                        throw l2;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds4(omd omdVar, x13 x13Var) {
        super(2, x13Var);
        this.a = (byte) 2;
        this.d = omdVar;
    }
}
