// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class asa implements jv5 {
    public final zn7 a = new zn7();
    public final rfd b = new rfd((byte) 7);
    public final v59 c = new v59(new zra(2, null), 6);

    public asa(String str) {
    }

    @Override // jv5
    public final Object a(na3 na3Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override // jv5
    public final Object b(xy2 xy2Var) {
        return new Integer(((AtomicInteger) this.b.a).get());
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r8 != r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        if (r8 != r5) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r6v0, types: [asa] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [zn7] */
    @Override // jv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(nu4 nu4Var, xy2 xy2Var) {
        xra xraVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (xy2Var instanceof xra) {
                xraVar = (xra) xy2Var;
                int i2 = xraVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    xraVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = xraVar.c;
                    i = xraVar.e;
                    tz2 tz2Var = tz2.a;
                    if (i != 0) {
                        j4f.b(obj3);
                        xraVar.a = nu4Var;
                        zn7 zn7Var = this.a;
                        xraVar.b = zn7Var;
                        xraVar.e = 1;
                        Object d = zn7Var.d(xraVar);
                        obj = zn7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                knb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (xn7) xraVar.a;
                            j4f.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = xraVar.b;
                        nu4Var = (nu4) xraVar.a;
                        j4f.b(obj3);
                        obj = obj5;
                    }
                    xraVar.a = obj;
                    xraVar.b = null;
                    xraVar.e = 2;
                    obj3 = nu4Var.invoke(xraVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            xraVar.a = obj;
            xraVar.b = null;
            xraVar.e = 2;
            obj3 = nu4Var.invoke(xraVar);
            obj2 = obj;
        } finally {
            ((zn7) this).f(null);
        }
        xraVar = new xra(this, xy2Var);
        Object obj32 = xraVar.c;
        i = xraVar.e;
        tz2 tz2Var2 = tz2.a;
    }

    @Override // jv5
    public final gp4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // jv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(bv4 bv4Var, xy2 xy2Var) {
        yra yraVar;
        int i;
        zn7 zn7Var;
        boolean z;
        Throwable th;
        if (xy2Var instanceof yra) {
            yraVar = (yra) xy2Var;
            int i2 = yraVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                yraVar.e = i2 - TLObject.FLAG_31;
                Object obj = yraVar.c;
                i = yraVar.e;
                if (i != 0) {
                    j4f.b(obj);
                    zn7 zn7Var2 = this.a;
                    boolean e = zn7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        yraVar.a = zn7Var2;
                        yraVar.b = e;
                        yraVar.e = 1;
                        Object invoke = bv4Var.invoke(valueOf, yraVar);
                        Object obj2 = tz2.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        zn7Var = zn7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        zn7Var = zn7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            zn7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = yraVar.b;
                    zn7Var = yraVar.a;
                    try {
                        j4f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    zn7Var.f(null);
                }
                return obj;
            }
        }
        yraVar = new yra(this, xy2Var);
        Object obj3 = yraVar.c;
        i = yraVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
