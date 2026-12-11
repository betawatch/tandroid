// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qua implements yw5 {
    public final kp7 a = new kp7();
    public final xhd b = new xhd((byte) 7);
    public final fu8 c = new fu8(new pua(2, null), 10);

    public qua(String str) {
    }

    @Override // yw5
    public final Object a(ua3 ua3Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override // yw5
    public final Object b(dz2 dz2Var) {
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
    /* JADX WARN: Type inference failed for: r6v0, types: [qua] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [kp7] */
    @Override // yw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dv4 dv4Var, dz2 dz2Var) {
        nua nuaVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (dz2Var instanceof nua) {
                nuaVar = (nua) dz2Var;
                int i2 = nuaVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    nuaVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = nuaVar.c;
                    i = nuaVar.e;
                    zz2 zz2Var = zz2.a;
                    if (i != 0) {
                        w6f.b(obj3);
                        nuaVar.a = dv4Var;
                        kp7 kp7Var = this.a;
                        nuaVar.b = kp7Var;
                        nuaVar.e = 1;
                        Object d = kp7Var.d(nuaVar);
                        obj = kp7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                xpb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (ip7) nuaVar.a;
                            w6f.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = nuaVar.b;
                        dv4Var = (dv4) nuaVar.a;
                        w6f.b(obj3);
                        obj = obj5;
                    }
                    nuaVar.a = obj;
                    nuaVar.b = null;
                    nuaVar.e = 2;
                    obj3 = dv4Var.invoke(nuaVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            nuaVar.a = obj;
            nuaVar.b = null;
            nuaVar.e = 2;
            obj3 = dv4Var.invoke(nuaVar);
            obj2 = obj;
        } finally {
            ((kp7) this).f(null);
        }
        nuaVar = new nua(this, dz2Var);
        Object obj32 = nuaVar.c;
        i = nuaVar.e;
        zz2 zz2Var2 = zz2.a;
    }

    @Override // yw5
    public final up4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // yw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(rv4 rv4Var, dz2 dz2Var) {
        oua ouaVar;
        int i;
        kp7 kp7Var;
        boolean z;
        Throwable th;
        if (dz2Var instanceof oua) {
            ouaVar = (oua) dz2Var;
            int i2 = ouaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ouaVar.e = i2 - TLObject.FLAG_31;
                Object obj = ouaVar.c;
                i = ouaVar.e;
                if (i != 0) {
                    w6f.b(obj);
                    kp7 kp7Var2 = this.a;
                    boolean e = kp7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        ouaVar.a = kp7Var2;
                        ouaVar.b = e;
                        ouaVar.e = 1;
                        Object invoke = rv4Var.invoke(valueOf, ouaVar);
                        Object obj2 = zz2.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        kp7Var = kp7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        kp7Var = kp7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            kp7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = ouaVar.b;
                    kp7Var = ouaVar.a;
                    try {
                        w6f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    kp7Var.f(null);
                }
                return obj;
            }
        }
        ouaVar = new oua(this, dz2Var);
        Object obj3 = ouaVar.c;
        i = ouaVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
