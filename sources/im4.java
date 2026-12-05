// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class im4 extends hnb implements jv4 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ im4(Object obj, Object obj2, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new im4((jm4) this.c, (tha) obj2, wy2Var, (byte) 0);
            case 1:
                return new im4((uqa) this.c, (iga) obj2, wy2Var, (byte) 1);
            default:
                return new im4((s6d) obj2, wy2Var);
        }
    }

    @Override // jv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((im4) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x01d9, code lost:
    
        if (r0.a(r6, r20) == r7) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0222, code lost:
    
        if (r5.e(r0, rqa.b, r20) == r7) goto L112;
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
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        vgc vgcVar;
        jj1 jj1Var;
        Object obj2;
        y11 y11Var;
        y11 y11Var2;
        wb1 wb1Var;
        rk1 rk1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        vgc vgcVar2 = vgc.a;
        sz2 sz2Var = sz2.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                jm4 jm4Var = (jm4) this.c;
                vha vhaVar = jm4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    e6f.b(obj);
                    qm4 qm4Var = qm4.a;
                    this.b = (byte) 1;
                    b = qm4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        e6f.b(obj);
                        Boolean b5 = vhaVar.a.b();
                        if ((b5 == null && (b5 = vhaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            ml4 ml4Var = jm4Var.a;
                            ol4 ol4Var = new ol4((byte) 4);
                            ml4Var.a();
                            ml4Var.j.add(ol4Var);
                        } else {
                            g2e.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return vgcVar2;
                    }
                    e6f.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((q03) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                g2e.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return vgcVar2;
            case 1:
                iga igaVar = (iga) obj3;
                uqa uqaVar = (uqa) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (uqaVar.d(igaVar)) {
                        mga a = uqaVar.b.a(igaVar.a);
                        uqaVar.h = iga.a(igaVar, a, null, null, 4);
                        sga sgaVar = uqaVar.c;
                        z2e.b(wme.a(sgaVar.e), new qga(sgaVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    e6f.b(obj);
                    n93 n93Var = uqaVar.e;
                    sqa sqaVar = new sqa(uqaVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            e6f.b(obj);
                            return vgcVar2;
                        }
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e6f.b(obj);
                }
                return vgcVar2;
            default:
                s6d s6dVar = (s6d) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    e6f.b(obj);
                    if (((AtomicInteger) ((ghd) s6dVar.e).a).get() <= 0) {
                        xob.c("Check failed.");
                    }
                    tye.a(((rz2) s6dVar.b).c());
                    jj1 jj1Var2 = (jj1) s6dVar.c;
                    y11Var = (y11) s6dVar.d;
                    this.c = jj1Var2;
                    this.b = b3;
                    y11Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = y11.c;
                    Unsafe unsafe = rx.a;
                    long j = y11.x;
                    rk1 rk1Var2 = (rk1) unsafe.getObjectVolatile(y11Var, j);
                    while (!y11Var.s()) {
                    }
                    Throwable l = y11Var.l();
                    int i = qxa.a;
                    throw l;
                }
                if (b7 == 1) {
                    jj1 jj1Var3 = (jj1) this.c;
                    e6f.b(obj);
                    jj1Var = jj1Var3;
                    vgcVar = vgcVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        e6f.b(obj);
                        vgcVar = vgcVar2;
                        vgcVar2 = vgcVar;
                        if (((AtomicInteger) ((ghd) s6dVar.e).a).decrementAndGet() == 0) {
                            return vgcVar2;
                        }
                        b3 = 1;
                        tye.a(((rz2) s6dVar.b).c());
                        jj1 jj1Var22 = (jj1) s6dVar.c;
                        y11Var = (y11) s6dVar.d;
                        this.c = jj1Var22;
                        this.b = b3;
                        y11Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = y11.c;
                        Unsafe unsafe2 = rx.a;
                        long j2 = y11.x;
                        rk1 rk1Var22 = (rk1) unsafe2.getObjectVolatile(y11Var, j2);
                        while (!y11Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(y11Var);
                            long j3 = a21.b;
                            y11 y11Var3 = y11Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (rk1Var22.d == j4) {
                                y11Var2 = y11Var3;
                            } else {
                                y11Var2 = y11Var3;
                                rk1 h = y11Var2.h(j4, rk1Var22);
                                if (h == null) {
                                    y11Var = y11Var2;
                                } else {
                                    rk1Var22 = h;
                                }
                            }
                            y11Var = y11Var2;
                            long j5 = j2;
                            rk1 rk1Var3 = rk1Var22;
                            Object C = y11Var.C(rk1Var3, i2, andIncrement, null);
                            ct8 ct8Var = a21.m;
                            if (C != ct8Var) {
                                jj1 jj1Var4 = jj1Var22;
                                ct8 ct8Var2 = a21.o;
                                if (C != ct8Var2) {
                                    vgcVar = vgcVar2;
                                    if (C == a21.n) {
                                        wb1 a2 = q3e.a(hye.a(this));
                                        try {
                                            Object C2 = y11Var.C(rk1Var3, i2, andIncrement, a2);
                                            wb1Var = a2;
                                            if (C2 != ct8Var) {
                                                if (C2 != ct8Var2) {
                                                    rk1Var3.b();
                                                    wb1Var.A(C2, null);
                                                } else {
                                                    if (andIncrement < y11Var.o()) {
                                                        rk1Var3.b();
                                                    }
                                                    rk1 rk1Var4 = (rk1) rx.a.getObjectVolatile(y11Var, j5);
                                                    while (true) {
                                                        if (y11Var.s()) {
                                                            wb1Var.resumeWith(new xk9(y11Var.l()));
                                                        } else {
                                                            long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(y11Var);
                                                            long j6 = a21.b;
                                                            long j7 = andIncrement2 / j6;
                                                            int i3 = (int) (andIncrement2 % j6);
                                                            if (rk1Var4.d == j7) {
                                                                rk1Var = rk1Var4;
                                                            } else {
                                                                rk1 h2 = y11Var.h(j7, rk1Var4);
                                                                if (h2 != null) {
                                                                    rk1Var = h2;
                                                                } else {
                                                                    continue;
                                                                }
                                                            }
                                                            wb1 wb1Var2 = wb1Var;
                                                            Object C3 = y11Var.C(rk1Var, i3, andIncrement2, wb1Var2);
                                                            rk1 rk1Var5 = rk1Var;
                                                            wb1Var = wb1Var2;
                                                            if (C3 == a21.m) {
                                                                wb1Var.a(rk1Var5, i3);
                                                            } else if (C3 == a21.o) {
                                                                if (andIncrement2 < y11Var.o()) {
                                                                    rk1Var5.b();
                                                                }
                                                                rk1Var4 = rk1Var5;
                                                            } else {
                                                                if (C3 == a21.n) {
                                                                    throw new IllegalStateException("unexpected");
                                                                }
                                                                rk1Var5.b();
                                                                wb1Var.A(C3, null);
                                                            }
                                                        }
                                                    }
                                                }
                                                obj2 = wb1Var.q();
                                            } else {
                                                try {
                                                    wb1Var.a(rk1Var3, i2);
                                                    obj2 = wb1Var.q();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    wb1Var.z();
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            wb1Var = a2;
                                        }
                                    } else {
                                        rk1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != sz2Var) {
                                        jj1Var = jj1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return sz2Var;
                                }
                                if (andIncrement < y11Var.o()) {
                                    rk1Var3.b();
                                }
                                jj1Var22 = jj1Var4;
                                rk1Var22 = rk1Var3;
                                j2 = j5;
                            } else {
                                xob.c("unexpected");
                            }
                        }
                        Throwable l2 = y11Var.l();
                        int i4 = qxa.a;
                        throw l2;
                    }
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im4(s6d s6dVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.a = (byte) 2;
        this.d = s6dVar;
    }
}
