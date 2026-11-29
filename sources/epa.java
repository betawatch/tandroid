// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class epa implements it5 {
    public final cm7 a = new cm7();
    public final jcd b = new jcd((byte) 7);
    public final e29 c = new e29(new dpa(2, null), 7);

    public epa(String str) {
    }

    @Override // it5
    public final Object a(v93 v93Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override // it5
    public final Object b(fy2 fy2Var) {
        return new Integer(((AtomicInteger) this.b.b).get());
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
    /* JADX WARN: Type inference failed for: r6v0, types: [epa] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [cm7] */
    @Override // it5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ws4 ws4Var, fy2 fy2Var) {
        bpa bpaVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (fy2Var instanceof bpa) {
                bpaVar = (bpa) fy2Var;
                int i2 = bpaVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    bpaVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = bpaVar.c;
                    i = bpaVar.e;
                    bz2 bz2Var = bz2.a;
                    if (i != 0) {
                        w0f.b(obj3);
                        bpaVar.a = ws4Var;
                        cm7 cm7Var = this.a;
                        bpaVar.b = cm7Var;
                        bpaVar.e = 1;
                        Object d = cm7Var.d(bpaVar);
                        obj = cm7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                okb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (am7) bpaVar.a;
                            w0f.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = bpaVar.b;
                        ws4Var = (ws4) bpaVar.a;
                        w0f.b(obj3);
                        obj = obj5;
                    }
                    bpaVar.a = obj;
                    bpaVar.b = null;
                    bpaVar.e = 2;
                    obj3 = ws4Var.invoke(bpaVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            bpaVar.a = obj;
            bpaVar.b = null;
            bpaVar.e = 2;
            obj3 = ws4Var.invoke(bpaVar);
            obj2 = obj;
        } finally {
            ((cm7) this).f(null);
        }
        bpaVar = new bpa(this, fy2Var);
        Object obj32 = bpaVar.c;
        i = bpaVar.e;
        bz2 bz2Var2 = bz2.a;
    }

    @Override // it5
    public final pn4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // it5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(kt4 kt4Var, fy2 fy2Var) {
        cpa cpaVar;
        int i;
        cm7 cm7Var;
        boolean z;
        Throwable th;
        if (fy2Var instanceof cpa) {
            cpaVar = (cpa) fy2Var;
            int i2 = cpaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                cpaVar.e = i2 - TLObject.FLAG_31;
                Object obj = cpaVar.c;
                i = cpaVar.e;
                if (i != 0) {
                    w0f.b(obj);
                    cm7 cm7Var2 = this.a;
                    boolean e = cm7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        cpaVar.a = cm7Var2;
                        cpaVar.b = e;
                        cpaVar.e = 1;
                        Object invoke = kt4Var.invoke(valueOf, cpaVar);
                        Object obj2 = bz2.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        cm7Var = cm7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        cm7Var = cm7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            cm7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = cpaVar.b;
                    cm7Var = cpaVar.a;
                    try {
                        w0f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    cm7Var.f(null);
                }
                return obj;
            }
        }
        cpaVar = new cpa(this, fy2Var);
        Object obj3 = cpaVar.c;
        i = cpaVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
