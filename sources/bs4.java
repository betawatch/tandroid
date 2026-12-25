// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bs4 extends bzb implements o15 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bs4(Object obj, Object obj2, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new bs4((cs4) this.c, (wsa) obj2, v13Var, (byte) 0);
            case 1:
                return new bs4((s1b) this.c, (kra) obj2, v13Var, (byte) 1);
            default:
                return new bs4((fld) obj2, v13Var);
        }
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        q23 q23Var = (q23) obj;
        v13 v13Var = (v13) obj2;
        switch (b) {
        }
        return ((bs4) create(q23Var, v13Var)).invokeSuspend(etcVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d5, code lost:
    
        if (r0.a(r5, r20) == r6) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x021f, code lost:
    
        if (r4.e(r0, p1b.b, r20) == r6) goto L107;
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
        etc etcVar;
        ll1 ll1Var;
        Object obj2;
        y31 y31Var;
        y31 y31Var2;
        um1 um1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        etc etcVar2 = etc.a;
        r23 r23Var = r23.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                cs4 cs4Var = (cs4) this.c;
                ysa ysaVar = cs4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    blf.b(obj);
                    is4 is4Var = is4.a;
                    this.b = (byte) 1;
                    b = is4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        blf.b(obj);
                        Boolean b5 = ysaVar.a.b();
                        if ((b5 == null && (b5 = ysaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            fr4 fr4Var = cs4Var.a;
                            hr4 hr4Var = new hr4((byte) 9);
                            fr4Var.a();
                            fr4Var.j.add(hr4Var);
                        } else {
                            jhe.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return etcVar2;
                    }
                    blf.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((p33) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                jhe.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return etcVar2;
            case 1:
                kra kraVar = (kra) obj3;
                s1b s1bVar = (s1b) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (s1bVar.d(kraVar)) {
                        ora a = s1bVar.b.a(kraVar.a);
                        s1bVar.h = kra.a(kraVar, a, null, null, 4);
                        ura uraVar = s1bVar.c;
                        the.b(q2f.a(uraVar.e), new sra(uraVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    blf.b(obj);
                    rc3 rc3Var = s1bVar.e;
                    q1b q1bVar = new q1b(s1bVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            blf.b(obj);
                            return etcVar2;
                        }
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    blf.b(obj);
                }
                return etcVar2;
            default:
                fld fldVar = (fld) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    blf.b(obj);
                    if (((AtomicInteger) ((wvd) fldVar.e).b).get() <= 0) {
                        qac.g("Check failed.");
                    }
                    ief.a(((q23) fldVar.b).c());
                    ll1 ll1Var2 = (ll1) fldVar.c;
                    y31Var = (y31) fldVar.d;
                    this.c = ll1Var2;
                    this.b = b3;
                    y31Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = y31.c;
                    Unsafe unsafe = ez.a;
                    long j = y31.x;
                    um1 um1Var2 = (um1) unsafe.getObjectVolatile(y31Var, j);
                    while (!y31Var.s()) {
                    }
                    Throwable l = y31Var.l();
                    int i = x8b.a;
                    throw l;
                }
                if (b7 == 1) {
                    ll1 ll1Var3 = (ll1) this.c;
                    blf.b(obj);
                    ll1Var = ll1Var3;
                    etcVar = etcVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        blf.b(obj);
                        etcVar = etcVar2;
                        etcVar2 = etcVar;
                        if (((AtomicInteger) ((wvd) fldVar.e).b).decrementAndGet() == 0) {
                            return etcVar2;
                        }
                        b3 = 1;
                        ief.a(((q23) fldVar.b).c());
                        ll1 ll1Var22 = (ll1) fldVar.c;
                        y31Var = (y31) fldVar.d;
                        this.c = ll1Var22;
                        this.b = b3;
                        y31Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = y31.c;
                        Unsafe unsafe2 = ez.a;
                        long j2 = y31.x;
                        um1 um1Var22 = (um1) unsafe2.getObjectVolatile(y31Var, j2);
                        while (!y31Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(y31Var);
                            long j3 = a41.b;
                            y31 y31Var3 = y31Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (um1Var22.d == j4) {
                                y31Var2 = y31Var3;
                            } else {
                                y31Var2 = y31Var3;
                                um1 h = y31Var2.h(j4, um1Var22);
                                if (h == null) {
                                    y31Var = y31Var2;
                                } else {
                                    um1Var22 = h;
                                }
                            }
                            long j5 = j2;
                            um1 um1Var3 = um1Var22;
                            y31Var = y31Var2;
                            Object C = y31Var.C(um1Var3, i2, andIncrement, null);
                            a36 a36Var = a41.m;
                            if (C != a36Var) {
                                ll1 ll1Var4 = ll1Var22;
                                a36 a36Var2 = a41.o;
                                if (C != a36Var2) {
                                    etcVar = etcVar2;
                                    if (C == a41.n) {
                                        xd1 a2 = lie.a(fdf.a(this));
                                        try {
                                            Object C2 = y31Var.C(um1Var3, i2, andIncrement, a2);
                                            if (C2 == a36Var) {
                                                a2.a(um1Var3, i2);
                                            } else if (C2 != a36Var2) {
                                                um1Var3.b();
                                                a2.A(C2, null);
                                            } else {
                                                if (andIncrement < y31Var.o()) {
                                                    um1Var3.b();
                                                }
                                                um1 um1Var4 = (um1) ez.a.getObjectVolatile(y31Var, j5);
                                                while (true) {
                                                    if (y31Var.s()) {
                                                        a2.resumeWith(new tu9(y31Var.l()));
                                                    } else {
                                                        long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(y31Var);
                                                        long j6 = a41.b;
                                                        long j7 = andIncrement2 / j6;
                                                        int i3 = (int) (andIncrement2 % j6);
                                                        if (um1Var4.d == j7) {
                                                            um1Var = um1Var4;
                                                        } else {
                                                            um1 h2 = y31Var.h(j7, um1Var4);
                                                            if (h2 != null) {
                                                                um1Var = h2;
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                        Object C3 = y31Var.C(um1Var, i3, andIncrement2, a2);
                                                        um1 um1Var5 = um1Var;
                                                        if (C3 == a41.m) {
                                                            a2.a(um1Var5, i3);
                                                        } else if (C3 == a41.o) {
                                                            if (andIncrement2 < y31Var.o()) {
                                                                um1Var5.b();
                                                            }
                                                            um1Var4 = um1Var5;
                                                        } else {
                                                            if (C3 == a41.n) {
                                                                throw new IllegalStateException("unexpected");
                                                            }
                                                            um1Var5.b();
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
                                        um1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != r23Var) {
                                        ll1Var = ll1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return r23Var;
                                }
                                if (andIncrement < y31Var.o()) {
                                    um1Var3.b();
                                }
                                ll1Var22 = ll1Var4;
                                um1Var22 = um1Var3;
                                j2 = j5;
                            } else {
                                qac.g("unexpected");
                            }
                        }
                        Throwable l2 = y31Var.l();
                        int i4 = x8b.a;
                        throw l2;
                    }
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs4(fld fldVar, v13 v13Var) {
        super(2, v13Var);
        this.a = (byte) 2;
        this.d = fldVar;
    }
}
