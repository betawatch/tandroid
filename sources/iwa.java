// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class iwa implements oy5 {
    public final tr7 a = new tr7();
    public final sw9 b = new sw9((byte) 7);
    public final xa8 c = new xa8((Object) new hwa(2, null), (byte) 19);

    public iwa(String str) {
    }

    @Override // oy5
    public final Object a(oa3 oa3Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override // oy5
    public final Object b(wy2 wy2Var) {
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
    /* JADX WARN: Type inference failed for: r6v0, types: [iwa] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [tr7] */
    @Override // oy5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(xw4 xw4Var, wy2 wy2Var) {
        fwa fwaVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (wy2Var instanceof fwa) {
                fwaVar = (fwa) wy2Var;
                int i2 = fwaVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    fwaVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = fwaVar.c;
                    i = fwaVar.e;
                    sz2 sz2Var = sz2.a;
                    if (i != 0) {
                        wzh.b(obj3);
                        fwaVar.a = xw4Var;
                        tr7 tr7Var = this.a;
                        fwaVar.b = tr7Var;
                        fwaVar.e = 1;
                        Object d = tr7Var.d(fwaVar);
                        obj = tr7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                rfe.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (rr7) fwaVar.a;
                            wzh.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = fwaVar.b;
                        xw4Var = (xw4) fwaVar.a;
                        wzh.b(obj3);
                        obj = obj5;
                    }
                    fwaVar.a = obj;
                    fwaVar.b = null;
                    fwaVar.e = 2;
                    obj3 = xw4Var.invoke(fwaVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            fwaVar.a = obj;
            fwaVar.b = null;
            fwaVar.e = 2;
            obj3 = xw4Var.invoke(fwaVar);
            obj2 = obj;
        } finally {
            ((tr7) this).f(null);
        }
        fwaVar = new fwa(this, wy2Var);
        Object obj32 = fwaVar.c;
        i = fwaVar.e;
        sz2 sz2Var2 = sz2.a;
    }

    @Override // oy5
    public final fr4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // oy5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(lx4 lx4Var, wy2 wy2Var) {
        gwa gwaVar;
        int i;
        tr7 tr7Var;
        boolean z;
        Throwable th;
        if (wy2Var instanceof gwa) {
            gwaVar = (gwa) wy2Var;
            int i2 = gwaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                gwaVar.e = i2 - TLObject.FLAG_31;
                Object obj = gwaVar.c;
                i = gwaVar.e;
                if (i != 0) {
                    wzh.b(obj);
                    tr7 tr7Var2 = this.a;
                    boolean e = tr7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        gwaVar.a = tr7Var2;
                        gwaVar.b = e;
                        gwaVar.e = 1;
                        Object invoke = lx4Var.invoke(valueOf, gwaVar);
                        Object obj2 = sz2.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        tr7Var = tr7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        tr7Var = tr7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            tr7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = gwaVar.b;
                    tr7Var = gwaVar.a;
                    try {
                        wzh.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    tr7Var.f(null);
                }
                return obj;
            }
        }
        gwaVar = new gwa(this, wy2Var);
        Object obj3 = gwaVar.c;
        i = gwaVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
