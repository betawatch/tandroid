// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class asa implements iv5 {
    public final zn7 a = new zn7();
    public final sfd b = new sfd((byte) 7);
    public final v59 c = new v59(new zra(2, null), 6);

    public asa(String str) {
    }

    @Override // iv5
    public final Object a(ma3 ma3Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override // iv5
    public final Object b(wy2 wy2Var) {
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
    @Override // iv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(mu4 mu4Var, wy2 wy2Var) {
        xra xraVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (wy2Var instanceof xra) {
                xraVar = (xra) wy2Var;
                int i2 = xraVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    xraVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = xraVar.c;
                    i = xraVar.e;
                    sz2 sz2Var = sz2.a;
                    if (i != 0) {
                        k4f.b(obj3);
                        xraVar.a = mu4Var;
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
                            k4f.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = xraVar.b;
                        mu4Var = (mu4) xraVar.a;
                        k4f.b(obj3);
                        obj = obj5;
                    }
                    xraVar.a = obj;
                    xraVar.b = null;
                    xraVar.e = 2;
                    obj3 = mu4Var.invoke(xraVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            xraVar.a = obj;
            xraVar.b = null;
            xraVar.e = 2;
            obj3 = mu4Var.invoke(xraVar);
            obj2 = obj;
        } finally {
            ((zn7) this).f(null);
        }
        xraVar = new xra(this, wy2Var);
        Object obj32 = xraVar.c;
        i = xraVar.e;
        sz2 sz2Var2 = sz2.a;
    }

    @Override // iv5
    public final fp4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // iv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(av4 av4Var, wy2 wy2Var) {
        yra yraVar;
        int i;
        zn7 zn7Var;
        boolean z;
        Throwable th;
        if (wy2Var instanceof yra) {
            yraVar = (yra) wy2Var;
            int i2 = yraVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                yraVar.e = i2 - TLObject.FLAG_31;
                Object obj = yraVar.c;
                i = yraVar.e;
                if (i != 0) {
                    k4f.b(obj);
                    zn7 zn7Var2 = this.a;
                    boolean e = zn7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        yraVar.a = zn7Var2;
                        yraVar.b = e;
                        yraVar.e = 1;
                        Object invoke = av4Var.invoke(valueOf, yraVar);
                        Object obj2 = sz2.a;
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
                        k4f.b(obj);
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
        yraVar = new yra(this, wy2Var);
        Object obj3 = yraVar.c;
        i = yraVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
