// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ao4 extends lqb implements lx4 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ao4(Object obj, Object obj2, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new ao4((bo4) this.c, (ala) obj2, wy2Var, (byte) 0);
            case 1:
                return new ao4((fta) this.c, (oja) obj2, wy2Var, (byte) 1);
            default:
                return new ao4((zia) obj2, wy2Var);
        }
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
        }
        return ((ao4) create(rz2Var, wy2Var)).invokeSuspend(a8fVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d5, code lost:
    
        if (r0.a(r5, r20) == r6) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x021f, code lost:
    
        if (r4.e(r0, cta.b, r20) == r6) goto L107;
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
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        a8f a8fVar;
        xj1 xj1Var;
        Object obj2;
        t21 t21Var;
        t21 t21Var2;
        gl1 gl1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        a8f a8fVar2 = a8f.a;
        sz2 sz2Var = sz2.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                bo4 bo4Var = (bo4) this.c;
                cla claVar = bo4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    wzh.b(obj);
                    ho4 ho4Var = ho4.a;
                    this.b = (byte) 1;
                    b = ho4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wzh.b(obj);
                        Boolean b5 = claVar.a.b();
                        if ((b5 == null && (b5 = claVar.b.b()) == null) ? true : b5.booleanValue()) {
                            en4 en4Var = bo4Var.a;
                            gn4 gn4Var = new gn4((byte) 8);
                            en4Var.a();
                            en4Var.j.add(gn4Var);
                        } else {
                            jwg.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return a8fVar2;
                    }
                    wzh.b(obj);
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
                jwg.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return a8fVar2;
            case 1:
                oja ojaVar = (oja) obj3;
                fta ftaVar = (fta) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (ftaVar.d(ojaVar)) {
                        sja a = ftaVar.b.a(ojaVar.a);
                        ftaVar.h = oja.a(ojaVar, a, null, null, 4);
                        yja yjaVar = ftaVar.c;
                        uwg.b(pih.a(yjaVar.e), new wja(yjaVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    wzh.b(obj);
                    p93 p93Var = ftaVar.e;
                    dta dtaVar = new dta(ftaVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            wzh.b(obj);
                            return a8fVar2;
                        }
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wzh.b(obj);
                }
                return a8fVar2;
            default:
                zia ziaVar = (zia) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    wzh.b(obj);
                    if (((AtomicInteger) ((sw9) ziaVar.e).b).get() <= 0) {
                        rfe.b("Check failed.");
                    }
                    mth.a(((rz2) ziaVar.b).c());
                    xj1 xj1Var2 = (xj1) ziaVar.c;
                    t21Var = (t21) ziaVar.d;
                    this.c = xj1Var2;
                    this.b = b3;
                    t21Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = t21.c;
                    Unsafe unsafe = ny.a;
                    long j = t21.x;
                    gl1 gl1Var2 = (gl1) unsafe.getObjectVolatile(t21Var, j);
                    while (!t21Var.s()) {
                    }
                    Throwable l = t21Var.l();
                    int i = i0b.a;
                    throw l;
                }
                if (b7 == 1) {
                    xj1 xj1Var3 = (xj1) this.c;
                    wzh.b(obj);
                    xj1Var = xj1Var3;
                    a8fVar = a8fVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        wzh.b(obj);
                        a8fVar = a8fVar2;
                        a8fVar2 = a8fVar;
                        if (((AtomicInteger) ((sw9) ziaVar.e).b).decrementAndGet() == 0) {
                            return a8fVar2;
                        }
                        b3 = 1;
                        mth.a(((rz2) ziaVar.b).c());
                        xj1 xj1Var22 = (xj1) ziaVar.c;
                        t21Var = (t21) ziaVar.d;
                        this.c = xj1Var22;
                        this.b = b3;
                        t21Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = t21.c;
                        Unsafe unsafe2 = ny.a;
                        long j2 = t21.x;
                        gl1 gl1Var22 = (gl1) unsafe2.getObjectVolatile(t21Var, j2);
                        while (!t21Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(t21Var);
                            long j3 = v21.b;
                            t21 t21Var3 = t21Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (gl1Var22.d == j4) {
                                t21Var2 = t21Var3;
                            } else {
                                t21Var2 = t21Var3;
                                gl1 h = t21Var2.h(j4, gl1Var22);
                                if (h == null) {
                                    t21Var = t21Var2;
                                } else {
                                    gl1Var22 = h;
                                }
                            }
                            long j5 = j2;
                            gl1 gl1Var3 = gl1Var22;
                            t21Var = t21Var2;
                            Object C = t21Var.C(gl1Var3, i2, andIncrement, null);
                            mv2 mv2Var = v21.m;
                            if (C != mv2Var) {
                                xj1 xj1Var4 = xj1Var22;
                                mv2 mv2Var2 = v21.o;
                                if (C != mv2Var2) {
                                    a8fVar = a8fVar2;
                                    if (C == v21.n) {
                                        mc1 a2 = pxg.a(ish.a(this));
                                        try {
                                            Object C2 = t21Var.C(gl1Var3, i2, andIncrement, a2);
                                            if (C2 == mv2Var) {
                                                a2.a(gl1Var3, i2);
                                            } else if (C2 != mv2Var2) {
                                                gl1Var3.b();
                                                a2.A(C2, null);
                                            } else {
                                                if (andIncrement < t21Var.o()) {
                                                    gl1Var3.b();
                                                }
                                                gl1 gl1Var4 = (gl1) ny.a.getObjectVolatile(t21Var, j5);
                                                while (true) {
                                                    if (t21Var.s()) {
                                                        a2.resumeWith(new bo9(t21Var.l()));
                                                    } else {
                                                        long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(t21Var);
                                                        long j6 = v21.b;
                                                        long j7 = andIncrement2 / j6;
                                                        int i3 = (int) (andIncrement2 % j6);
                                                        if (gl1Var4.d == j7) {
                                                            gl1Var = gl1Var4;
                                                        } else {
                                                            gl1 h2 = t21Var.h(j7, gl1Var4);
                                                            if (h2 != null) {
                                                                gl1Var = h2;
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                        Object C3 = t21Var.C(gl1Var, i3, andIncrement2, a2);
                                                        gl1 gl1Var5 = gl1Var;
                                                        if (C3 == v21.m) {
                                                            a2.a(gl1Var5, i3);
                                                        } else if (C3 == v21.o) {
                                                            if (andIncrement2 < t21Var.o()) {
                                                                gl1Var5.b();
                                                            }
                                                            gl1Var4 = gl1Var5;
                                                        } else {
                                                            if (C3 == v21.n) {
                                                                throw new IllegalStateException("unexpected");
                                                            }
                                                            gl1Var5.b();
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
                                        gl1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != sz2Var) {
                                        xj1Var = xj1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return sz2Var;
                                }
                                if (andIncrement < t21Var.o()) {
                                    gl1Var3.b();
                                }
                                xj1Var22 = xj1Var4;
                                gl1Var22 = gl1Var3;
                                j2 = j5;
                            } else {
                                rfe.b("unexpected");
                            }
                        }
                        Throwable l2 = t21Var.l();
                        int i4 = i0b.a;
                        throw l2;
                    }
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao4(zia ziaVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.a = (byte) 2;
        this.d = ziaVar;
    }
}
