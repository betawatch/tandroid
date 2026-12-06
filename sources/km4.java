// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class km4 extends pnb implements ov4 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ km4(Object obj, Object obj2, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new km4((lm4) this.c, (eia) obj2, bz2Var, (byte) 0);
            case 1:
                return new km4((hra) this.c, (tga) obj2, bz2Var, (byte) 1);
            default:
                return new km4((z6d) obj2, bz2Var);
        }
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        wz2 wz2Var = (wz2) obj;
        bz2 bz2Var = (bz2) obj2;
        switch (b) {
        }
        return ((km4) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x01d9, code lost:
    
        if (r0.a(r6, r20) == r7) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0222, code lost:
    
        if (r5.e(r0, era.b, r20) == r7) goto L112;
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
    @Override // tg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        chc chcVar;
        pj1 pj1Var;
        Object obj2;
        d21 d21Var;
        d21 d21Var2;
        bc1 bc1Var;
        xk1 xk1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        chc chcVar2 = chc.a;
        xz2 xz2Var = xz2.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                lm4 lm4Var = (lm4) this.c;
                gia giaVar = lm4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    i6f.b(obj);
                    sm4 sm4Var = sm4.a;
                    this.b = (byte) 1;
                    b = sm4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i6f.b(obj);
                        Boolean b5 = giaVar.a.b();
                        if ((b5 == null && (b5 = giaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            ol4 ol4Var = lm4Var.a;
                            ql4 ql4Var = new ql4((byte) 4);
                            ol4Var.a();
                            ol4Var.j.add(ql4Var);
                        } else {
                            l2e.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return chcVar2;
                    }
                    i6f.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((v03) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                l2e.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return chcVar2;
            case 1:
                tga tgaVar = (tga) obj3;
                hra hraVar = (hra) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (hraVar.d(tgaVar)) {
                        xga a = hraVar.b.a(tgaVar.a);
                        hraVar.h = tga.a(tgaVar, a, null, null, 4);
                        dha dhaVar = hraVar.c;
                        e3e.b(cne.a(dhaVar.e), new bha(dhaVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    i6f.b(obj);
                    s93 s93Var = hraVar.e;
                    fra fraVar = new fra(hraVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            i6f.b(obj);
                            return chcVar2;
                        }
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i6f.b(obj);
                }
                return chcVar2;
            default:
                z6d z6dVar = (z6d) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    i6f.b(obj);
                    if (((AtomicInteger) ((mhd) z6dVar.e).a).get() <= 0) {
                        fpb.c("Check failed.");
                    }
                    xye.a(((wz2) z6dVar.b).c());
                    pj1 pj1Var2 = (pj1) z6dVar.c;
                    d21Var = (d21) z6dVar.d;
                    this.c = pj1Var2;
                    this.b = b3;
                    d21Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = d21.c;
                    Unsafe unsafe = wx.a;
                    long j = d21.x;
                    xk1 xk1Var2 = (xk1) unsafe.getObjectVolatile(d21Var, j);
                    while (!d21Var.s()) {
                    }
                    Throwable l = d21Var.l();
                    int i = zxa.a;
                    throw l;
                }
                if (b7 == 1) {
                    pj1 pj1Var3 = (pj1) this.c;
                    i6f.b(obj);
                    pj1Var = pj1Var3;
                    chcVar = chcVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        i6f.b(obj);
                        chcVar = chcVar2;
                        chcVar2 = chcVar;
                        if (((AtomicInteger) ((mhd) z6dVar.e).a).decrementAndGet() == 0) {
                            return chcVar2;
                        }
                        b3 = 1;
                        xye.a(((wz2) z6dVar.b).c());
                        pj1 pj1Var22 = (pj1) z6dVar.c;
                        d21Var = (d21) z6dVar.d;
                        this.c = pj1Var22;
                        this.b = b3;
                        d21Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = d21.c;
                        Unsafe unsafe2 = wx.a;
                        long j2 = d21.x;
                        xk1 xk1Var22 = (xk1) unsafe2.getObjectVolatile(d21Var, j2);
                        while (!d21Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(d21Var);
                            long j3 = f21.b;
                            d21 d21Var3 = d21Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (xk1Var22.d == j4) {
                                d21Var2 = d21Var3;
                            } else {
                                d21Var2 = d21Var3;
                                xk1 h = d21Var2.h(j4, xk1Var22);
                                if (h == null) {
                                    d21Var = d21Var2;
                                } else {
                                    xk1Var22 = h;
                                }
                            }
                            d21Var = d21Var2;
                            long j5 = j2;
                            xk1 xk1Var3 = xk1Var22;
                            Object C = d21Var.C(xk1Var3, i2, andIncrement, null);
                            xu5 xu5Var = f21.m;
                            if (C != xu5Var) {
                                pj1 pj1Var4 = pj1Var22;
                                xu5 xu5Var2 = f21.o;
                                if (C != xu5Var2) {
                                    chcVar = chcVar2;
                                    if (C == f21.n) {
                                        bc1 a2 = v3e.a(lye.a(this));
                                        try {
                                            Object C2 = d21Var.C(xk1Var3, i2, andIncrement, a2);
                                            bc1Var = a2;
                                            if (C2 != xu5Var) {
                                                if (C2 != xu5Var2) {
                                                    xk1Var3.b();
                                                    bc1Var.A(C2, null);
                                                } else {
                                                    if (andIncrement < d21Var.o()) {
                                                        xk1Var3.b();
                                                    }
                                                    xk1 xk1Var4 = (xk1) wx.a.getObjectVolatile(d21Var, j5);
                                                    while (true) {
                                                        if (d21Var.s()) {
                                                            bc1Var.resumeWith(new il9(d21Var.l()));
                                                        } else {
                                                            long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(d21Var);
                                                            long j6 = f21.b;
                                                            long j7 = andIncrement2 / j6;
                                                            int i3 = (int) (andIncrement2 % j6);
                                                            if (xk1Var4.d == j7) {
                                                                xk1Var = xk1Var4;
                                                            } else {
                                                                xk1 h2 = d21Var.h(j7, xk1Var4);
                                                                if (h2 != null) {
                                                                    xk1Var = h2;
                                                                } else {
                                                                    continue;
                                                                }
                                                            }
                                                            bc1 bc1Var2 = bc1Var;
                                                            Object C3 = d21Var.C(xk1Var, i3, andIncrement2, bc1Var2);
                                                            xk1 xk1Var5 = xk1Var;
                                                            bc1Var = bc1Var2;
                                                            if (C3 == f21.m) {
                                                                bc1Var.a(xk1Var5, i3);
                                                            } else if (C3 == f21.o) {
                                                                if (andIncrement2 < d21Var.o()) {
                                                                    xk1Var5.b();
                                                                }
                                                                xk1Var4 = xk1Var5;
                                                            } else {
                                                                if (C3 == f21.n) {
                                                                    throw new IllegalStateException("unexpected");
                                                                }
                                                                xk1Var5.b();
                                                                bc1Var.A(C3, null);
                                                            }
                                                        }
                                                    }
                                                }
                                                obj2 = bc1Var.q();
                                            } else {
                                                try {
                                                    bc1Var.a(xk1Var3, i2);
                                                    obj2 = bc1Var.q();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    bc1Var.z();
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            bc1Var = a2;
                                        }
                                    } else {
                                        xk1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != xz2Var) {
                                        pj1Var = pj1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return xz2Var;
                                }
                                if (andIncrement < d21Var.o()) {
                                    xk1Var3.b();
                                }
                                pj1Var22 = pj1Var4;
                                xk1Var22 = xk1Var3;
                                j2 = j5;
                            } else {
                                fpb.c("unexpected");
                            }
                        }
                        Throwable l2 = d21Var.l();
                        int i4 = zxa.a;
                        throw l2;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public km4(z6d z6dVar, bz2 bz2Var) {
        super(2, bz2Var);
        this.a = (byte) 2;
        this.d = z6dVar;
    }
}
