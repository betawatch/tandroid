// default package

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class om4 extends lob implements tv4 {
    public final /* synthetic */ byte a;
    public byte b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ om4(Object obj, Object obj2, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                return new om4((pm4) this.c, (zia) obj2, gz2Var, (byte) 0);
            case 1:
                return new om4((dsa) this.c, (oha) obj2, gz2Var, (byte) 1);
            default:
                return new om4((uga) obj2, gz2Var);
        }
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        b03 b03Var = (b03) obj;
        gz2 gz2Var = (gz2) obj2;
        switch (b) {
        }
        return ((om4) create(b03Var, gz2Var)).invokeSuspend(whcVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x01d9, code lost:
    
        if (r0.a(r6, r20) == r7) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0222, code lost:
    
        if (r5.e(r0, asa.b, r20) == r7) goto L112;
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
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object b;
        whc whcVar;
        tj1 tj1Var;
        Object obj2;
        i21 i21Var;
        i21 i21Var2;
        gc1 gc1Var;
        cl1 cl1Var;
        byte b2 = this.a;
        Object obj3 = this.d;
        whc whcVar2 = whc.a;
        c03 c03Var = c03.a;
        byte b3 = 1;
        switch (b2) {
            case 0:
                pm4 pm4Var = (pm4) this.c;
                bja bjaVar = pm4Var.b;
                byte b4 = this.b;
                if (b4 == 0) {
                    f7f.b(obj);
                    wm4 wm4Var = wm4.a;
                    this.b = (byte) 1;
                    b = wm4Var.b(this);
                    break;
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        f7f.b(obj);
                        Boolean b5 = bjaVar.a.b();
                        if ((b5 == null && (b5 = bjaVar.b.b()) == null) ? true : b5.booleanValue()) {
                            sl4 sl4Var = pm4Var.a;
                            ul4 ul4Var = new ul4((byte) 4);
                            sl4Var.a();
                            sl4Var.j.add(ul4Var);
                        } else {
                            e3e.a(Log.d("FirebaseSessions", "Sessions SDK disabled. Not listening to lifecycle events."));
                        }
                        return whcVar2;
                    }
                    f7f.b(obj);
                    b = obj;
                }
                Collection values = ((Map) b).values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        if (((a13) it.next()).a.a()) {
                            this.b = (byte) 2;
                            break;
                        }
                    }
                }
                e3e.a(Log.d("FirebaseSessions", "No Sessions subscribers. Not listening to lifecycle events."));
                return whcVar2;
            case 1:
                oha ohaVar = (oha) obj3;
                dsa dsaVar = (dsa) this.c;
                byte b6 = this.b;
                try {
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App foregrounded, failed to update data. Message: " + e.getMessage());
                    if (dsaVar.d(ohaVar)) {
                        sha a = dsaVar.b.a(ohaVar.a);
                        dsaVar.h = oha.a(ohaVar, a, null, null, 4);
                        yha yhaVar = dsaVar.c;
                        x3e.b(vne.a(yhaVar.e), new wha(yhaVar, a, null));
                        String str = a.a;
                        this.b = (byte) 2;
                        break;
                    }
                }
                if (b6 == 0) {
                    f7f.b(obj);
                    x93 x93Var = dsaVar.e;
                    bsa bsaVar = new bsa(dsaVar, null, (byte) 1);
                    this.b = (byte) 1;
                    break;
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            f7f.b(obj);
                            return whcVar2;
                        }
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    f7f.b(obj);
                }
                return whcVar2;
            default:
                uga ugaVar = (uga) obj3;
                byte b7 = this.b;
                if (b7 == 0) {
                    f7f.b(obj);
                    if (((AtomicInteger) ((fid) ugaVar.e).b).get() <= 0) {
                        bqb.d("Check failed.");
                    }
                    wze.a(((b03) ugaVar.b).c());
                    tj1 tj1Var2 = (tj1) ugaVar.c;
                    i21Var = (i21) ugaVar.d;
                    this.c = tj1Var2;
                    this.b = b3;
                    i21Var.getClass();
                    AtomicLongFieldUpdater atomicLongFieldUpdater = i21.c;
                    Unsafe unsafe = cy.a;
                    long j = i21.x;
                    cl1 cl1Var2 = (cl1) unsafe.getObjectVolatile(i21Var, j);
                    while (!i21Var.s()) {
                    }
                    Throwable l = i21Var.l();
                    int i = vya.a;
                    throw l;
                }
                if (b7 == 1) {
                    tj1 tj1Var3 = (tj1) this.c;
                    f7f.b(obj);
                    tj1Var = tj1Var3;
                    whcVar = whcVar2;
                    obj2 = obj;
                    this.c = null;
                    this.b = (byte) 2;
                } else {
                    if (b7 == 2) {
                        f7f.b(obj);
                        whcVar = whcVar2;
                        whcVar2 = whcVar;
                        if (((AtomicInteger) ((fid) ugaVar.e).b).decrementAndGet() == 0) {
                            return whcVar2;
                        }
                        b3 = 1;
                        wze.a(((b03) ugaVar.b).c());
                        tj1 tj1Var22 = (tj1) ugaVar.c;
                        i21Var = (i21) ugaVar.d;
                        this.c = tj1Var22;
                        this.b = b3;
                        i21Var.getClass();
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = i21.c;
                        Unsafe unsafe2 = cy.a;
                        long j2 = i21.x;
                        cl1 cl1Var22 = (cl1) unsafe2.getObjectVolatile(i21Var, j2);
                        while (!i21Var.s()) {
                            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(i21Var);
                            long j3 = k21.b;
                            i21 i21Var3 = i21Var;
                            long j4 = andIncrement / j3;
                            int i2 = (int) (andIncrement % j3);
                            if (cl1Var22.d == j4) {
                                i21Var2 = i21Var3;
                            } else {
                                i21Var2 = i21Var3;
                                cl1 h = i21Var2.h(j4, cl1Var22);
                                if (h == null) {
                                    i21Var = i21Var2;
                                } else {
                                    cl1Var22 = h;
                                }
                            }
                            i21Var = i21Var2;
                            long j5 = j2;
                            cl1 cl1Var3 = cl1Var22;
                            Object C = i21Var.C(cl1Var3, i2, andIncrement, null);
                            sv2 sv2Var = k21.m;
                            if (C != sv2Var) {
                                tj1 tj1Var4 = tj1Var22;
                                sv2 sv2Var2 = k21.o;
                                if (C != sv2Var2) {
                                    whcVar = whcVar2;
                                    if (C == k21.n) {
                                        gc1 a2 = o4e.a(ize.a(this));
                                        try {
                                            Object C2 = i21Var.C(cl1Var3, i2, andIncrement, a2);
                                            gc1Var = a2;
                                            if (C2 != sv2Var) {
                                                if (C2 != sv2Var2) {
                                                    cl1Var3.b();
                                                    gc1Var.A(C2, null);
                                                } else {
                                                    if (andIncrement < i21Var.o()) {
                                                        cl1Var3.b();
                                                    }
                                                    cl1 cl1Var4 = (cl1) cy.a.getObjectVolatile(i21Var, j5);
                                                    while (true) {
                                                        if (i21Var.s()) {
                                                            gc1Var.resumeWith(new cm9(i21Var.l()));
                                                        } else {
                                                            long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(i21Var);
                                                            long j6 = k21.b;
                                                            long j7 = andIncrement2 / j6;
                                                            int i3 = (int) (andIncrement2 % j6);
                                                            if (cl1Var4.d == j7) {
                                                                cl1Var = cl1Var4;
                                                            } else {
                                                                cl1 h2 = i21Var.h(j7, cl1Var4);
                                                                if (h2 != null) {
                                                                    cl1Var = h2;
                                                                } else {
                                                                    continue;
                                                                }
                                                            }
                                                            gc1 gc1Var2 = gc1Var;
                                                            Object C3 = i21Var.C(cl1Var, i3, andIncrement2, gc1Var2);
                                                            cl1 cl1Var5 = cl1Var;
                                                            gc1Var = gc1Var2;
                                                            if (C3 == k21.m) {
                                                                gc1Var.a(cl1Var5, i3);
                                                            } else if (C3 == k21.o) {
                                                                if (andIncrement2 < i21Var.o()) {
                                                                    cl1Var5.b();
                                                                }
                                                                cl1Var4 = cl1Var5;
                                                            } else {
                                                                if (C3 == k21.n) {
                                                                    throw new IllegalStateException("unexpected");
                                                                }
                                                                cl1Var5.b();
                                                                gc1Var.A(C3, null);
                                                            }
                                                        }
                                                    }
                                                }
                                                obj2 = gc1Var.q();
                                            } else {
                                                try {
                                                    gc1Var.a(cl1Var3, i2);
                                                    obj2 = gc1Var.q();
                                                } catch (Throwable th) {
                                                    th = th;
                                                    gc1Var.z();
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            gc1Var = a2;
                                        }
                                    } else {
                                        cl1Var3.b();
                                        obj2 = C;
                                    }
                                    if (obj2 != c03Var) {
                                        tj1Var = tj1Var4;
                                        this.c = null;
                                        this.b = (byte) 2;
                                        break;
                                    }
                                    return c03Var;
                                }
                                if (andIncrement < i21Var.o()) {
                                    cl1Var3.b();
                                }
                                tj1Var22 = tj1Var4;
                                cl1Var22 = cl1Var3;
                                j2 = j5;
                            } else {
                                bqb.d("unexpected");
                            }
                        }
                        Throwable l2 = i21Var.l();
                        int i4 = vya.a;
                        throw l2;
                    }
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om4(uga ugaVar, gz2 gz2Var) {
        super(2, gz2Var);
        this.a = (byte) 2;
        this.d = ugaVar;
    }
}
