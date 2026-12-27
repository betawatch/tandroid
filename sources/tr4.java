// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tr4 extends uyb implements j15 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tr4(Object obj, Object obj2, o13 o13Var, byte b) {
        super(2, o13Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new tr4((ur4) this.c, (psa) obj2, o13Var, (byte) 0);
            case 1:
                return new tr4((l1b) this.c, (dra) obj2, o13Var, (byte) 1);
            default:
                return new tr4((jqa) obj2, o13Var);
        }
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fce fceVar = fce.a;
        j23 j23Var = (j23) obj;
        o13 o13Var = (o13) obj2;
        switch (b) {
        }
        return ((tr4) create(j23Var, o13Var)).invokeSuspend(fceVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01d5, code lost:
    
        if (r0.a(r5, r20) == r6) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x021f, code lost:
    
        if (r4.e(r0, i1b.b, r20) == r6) goto L107;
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
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        fce fceVar;
        gl1 gl1Var;
        Object obj2;
        t31 t31Var;
        t31 t31Var2;
        pm1 pm1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        fce fceVar2 = fce.a;
        k23 k23Var = k23.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                ur4 ur4Var = (ur4) this.c;
                rsa rsaVar = ur4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    c4h.b(obj);
                    bs4 bs4Var = bs4.a;
                    this.b = (byte) 1;
                    b = bs4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            ujd.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        c4h.b(obj);
                        Boolean b5 = rsaVar.a.b();
                        if ((b5 == null && (b5 = rsaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            xq4 xq4Var = ur4Var.a;
                            zq4 zq4Var = new zq4((byte) 9);
                            xq4Var.a();
                            xq4Var.j.add(zq4Var);
                        } else {
                            o0g.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return fceVar2;
                    }
                    c4h.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((i33) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                o0g.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return fceVar2;
            case 1:
                dra draVar = (dra) obj3;
                l1b l1bVar = (l1b) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (l1bVar.d(draVar)) {
                        hra a = l1bVar.b.a(draVar.a);
                        l1bVar.h = dra.a(draVar, a, null, null, 4);
                        nra nraVar = l1bVar.c;
                        z0g.b(amg.a(nraVar.e), new lra(nraVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    c4h.b(obj);
                    kc3 kc3Var = l1bVar.e;
                    j1b j1bVar = new j1b(l1bVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            c4h.b(obj);
                            return fceVar2;
                        }
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c4h.b(obj);
                }
                return fceVar2;
            default:
                jqa jqaVar = (jqa) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    c4h.b(obj);
                    if (((AtomicInteger) ((xef) jqaVar.e).b).get() <= 0) {
                        ujd.b("Check failed.");
                    }
                    pxg.a(((j23) jqaVar.b).c());
                    gl1 gl1Var2 = (gl1) jqaVar.c;
                    t31Var = (t31) jqaVar.d;
                    this.c = gl1Var2;
                    this.b = b3;
                    t31Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = t31.c;
                    Unsafe unsafe = cz.a;
                    long j = t31.x;
                    pm1 pm1Var2 = (pm1) unsafe.getObjectVolatile(t31Var, j);
                    while (!t31Var.s()) {
                    }
                    Throwable l = t31Var.l();
                    int i = q8b.a;
                    throw l;
                }
                if (b7 == 1) {
                    gl1 gl1Var3 = (gl1) this.c;
                    c4h.b(obj);
                    gl1Var = gl1Var3;
                    fceVar = fceVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        c4h.b(obj);
                        fceVar = fceVar2;
                        fceVar2 = fceVar;
                        if (((AtomicInteger) ((xef) jqaVar.e).b).decrementAndGet() == 0) {
                            return fceVar2;
                        }
                        b3 = 1;
                        pxg.a(((j23) jqaVar.b).c());
                        gl1 gl1Var22 = (gl1) jqaVar.c;
                        t31Var = (t31) jqaVar.d;
                        this.c = gl1Var22;
                        this.b = b3;
                        t31Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = t31.c;
                        Unsafe unsafe2 = cz.a;
                        long j2 = t31.x;
                        pm1 pm1Var22 = (pm1) unsafe2.getObjectVolatile(t31Var, j2);
                        while (!t31Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(t31Var);
                            long j3 = v31.b;
                            t31 t31Var3 = t31Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (pm1Var22.d == j4) {
                                t31Var2 = t31Var3;
                            } else {
                                t31Var2 = t31Var3;
                                pm1 h = t31Var2.h(j4, pm1Var22);
                                if (h == null) {
                                    t31Var = t31Var2;
                                } else {
                                    pm1Var22 = h;
                                }
                            }
                            long j5 = j2;
                            pm1 pm1Var3 = pm1Var22;
                            t31Var = t31Var2;
                            Object C = t31Var.C(pm1Var3, i2, andIncrement, null);
                            cy2 cy2Var = v31.m;
                            if (C != cy2Var) {
                                gl1 gl1Var4 = gl1Var22;
                                cy2 cy2Var2 = v31.o;
                                if (C != cy2Var2) {
                                    fceVar = fceVar2;
                                    if (C == v31.n) {
                                        sd1 a2 = q1g.a(hwg.a(this));
                                        try {
                                            Object C2 = t31Var.C(pm1Var3, i2, andIncrement, a2);
                                            if (C2 == cy2Var) {
                                                a2.a(pm1Var3, i2);
                                            } else if (C2 != cy2Var2) {
                                                pm1Var3.b();
                                                a2.A(C2, null);
                                            } else {
                                                if (andIncrement < t31Var.o()) {
                                                    pm1Var3.b();
                                                }
                                                pm1 pm1Var4 = (pm1) cz.a.getObjectVolatile(t31Var, j5);
                                                while (true) {
                                                    if (t31Var.s()) {
                                                        a2.resumeWith(new pu9(t31Var.l()));
                                                    } else {
                                                        long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(t31Var);
                                                        long j6 = v31.b;
                                                        long j7 = andIncrement2 / j6;
                                                        int i3 = (int) (andIncrement2 % j6);
                                                        if (pm1Var4.d == j7) {
                                                            pm1Var = pm1Var4;
                                                        } else {
                                                            pm1 h2 = t31Var.h(j7, pm1Var4);
                                                            if (h2 != null) {
                                                                pm1Var = h2;
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                        Object C3 = t31Var.C(pm1Var, i3, andIncrement2, a2);
                                                        pm1 pm1Var5 = pm1Var;
                                                        if (C3 == v31.m) {
                                                            a2.a(pm1Var5, i3);
                                                        } else if (C3 == v31.o) {
                                                            if (andIncrement2 < t31Var.o()) {
                                                                pm1Var5.b();
                                                            }
                                                            pm1Var4 = pm1Var5;
                                                        } else {
                                                            if (C3 == v31.n) {
                                                                throw new IllegalStateException("unexpected");
                                                            }
                                                            pm1Var5.b();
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
                                        pm1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != k23Var) {
                                        gl1Var = gl1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return k23Var;
                                }
                                if (andIncrement < t31Var.o()) {
                                    pm1Var3.b();
                                }
                                gl1Var22 = gl1Var4;
                                pm1Var22 = pm1Var3;
                                j2 = j5;
                            } else {
                                ujd.b("unexpected");
                            }
                        }
                        Throwable l2 = t31Var.l();
                        int i4 = q8b.a;
                        throw l2;
                    }
                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr4(jqa jqaVar, o13 o13Var) {
        super(2, o13Var);
        this.a = (byte) 2;
        this.d = jqaVar;
    }
}
