// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rpa implements ev5 {
    public final on7 a = new on7();
    public final tq9 b = new tq9((byte) 7);
    public final fx6 c = new fx6((Object) new qpa(2, null), (byte) 25);

    public rpa(String str) {
    }

    @Override // ev5
    public final Object a(z83 z83Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override // ev5
    public final Object b(hx2 hx2Var) {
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
    /* JADX WARN: Type inference failed for: r6v0, types: [rpa] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [on7] */
    @Override // ev5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(hu4 hu4Var, hx2 hx2Var) {
        opa opaVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (hx2Var instanceof opa) {
                opaVar = (opa) hx2Var;
                int i2 = opaVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    opaVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = opaVar.c;
                    i = opaVar.e;
                    dy2 dy2Var = dy2.a;
                    if (i != 0) {
                        x7i.b(obj3);
                        opaVar.a = hu4Var;
                        on7 on7Var = this.a;
                        opaVar.b = on7Var;
                        opaVar.e = 1;
                        Object d = on7Var.d(opaVar);
                        obj = on7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                une.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (mn7) opaVar.a;
                            x7i.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = opaVar.b;
                        hu4Var = (hu4) opaVar.a;
                        x7i.b(obj3);
                        obj = obj5;
                    }
                    opaVar.a = obj;
                    opaVar.b = null;
                    opaVar.e = 2;
                    obj3 = hu4Var.invoke(opaVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            opaVar.a = obj;
            opaVar.b = null;
            opaVar.e = 2;
            obj3 = hu4Var.invoke(opaVar);
            obj2 = obj;
        } finally {
            ((on7) this).f(null);
        }
        opaVar = new opa(this, hx2Var);
        Object obj32 = opaVar.c;
        i = opaVar.e;
        dy2 dy2Var2 = dy2.a;
    }

    @Override // ev5
    public final to4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // ev5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(vu4 vu4Var, hx2 hx2Var) {
        ppa ppaVar;
        int i;
        on7 on7Var;
        boolean z;
        Throwable th;
        if (hx2Var instanceof ppa) {
            ppaVar = (ppa) hx2Var;
            int i2 = ppaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ppaVar.e = i2 - TLObject.FLAG_31;
                Object obj = ppaVar.c;
                i = ppaVar.e;
                if (i != 0) {
                    x7i.b(obj);
                    on7 on7Var2 = this.a;
                    boolean e = on7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        ppaVar.a = on7Var2;
                        ppaVar.b = e;
                        ppaVar.e = 1;
                        Object invoke = vu4Var.invoke(valueOf, ppaVar);
                        Object obj2 = dy2.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        on7Var = on7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        on7Var = on7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            on7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        une.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = ppaVar.b;
                    on7Var = ppaVar.a;
                    try {
                        x7i.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    on7Var.f(null);
                }
                return obj;
            }
        }
        ppaVar = new ppa(this, hx2Var);
        Object obj3 = ppaVar.c;
        i = ppaVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
