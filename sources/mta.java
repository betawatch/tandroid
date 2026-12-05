// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mta implements rv5 {
    public final ko7 a = new ko7();
    public final ghd b = new ghd((byte) 7);
    public final ct8 c = new ct8(new lta(2, null), 10);

    public mta(String str) {
    }

    @Override // rv5
    public final Object a(ma3 ma3Var) {
        return new Integer(((AtomicInteger) this.b.a).incrementAndGet());
    }

    @Override // rv5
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
    /* JADX WARN: Type inference failed for: r6v0, types: [mta] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [ko7] */
    @Override // rv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(vu4 vu4Var, wy2 wy2Var) {
        jta jtaVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (wy2Var instanceof jta) {
                jtaVar = (jta) wy2Var;
                int i2 = jtaVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    jtaVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = jtaVar.c;
                    i = jtaVar.e;
                    sz2 sz2Var = sz2.a;
                    if (i != 0) {
                        e6f.b(obj3);
                        jtaVar.a = vu4Var;
                        ko7 ko7Var = this.a;
                        jtaVar.b = ko7Var;
                        jtaVar.e = 1;
                        Object d = ko7Var.d(jtaVar);
                        obj = ko7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                xob.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (io7) jtaVar.a;
                            e6f.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = jtaVar.b;
                        vu4Var = (vu4) jtaVar.a;
                        e6f.b(obj3);
                        obj = obj5;
                    }
                    jtaVar.a = obj;
                    jtaVar.b = null;
                    jtaVar.e = 2;
                    obj3 = vu4Var.invoke(jtaVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            jtaVar.a = obj;
            jtaVar.b = null;
            jtaVar.e = 2;
            obj3 = vu4Var.invoke(jtaVar);
            obj2 = obj;
        } finally {
            ((ko7) this).f(null);
        }
        jtaVar = new jta(this, wy2Var);
        Object obj32 = jtaVar.c;
        i = jtaVar.e;
        sz2 sz2Var2 = sz2.a;
    }

    @Override // rv5
    public final op4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // rv5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(jv4 jv4Var, wy2 wy2Var) {
        kta ktaVar;
        int i;
        ko7 ko7Var;
        boolean z;
        Throwable th;
        if (wy2Var instanceof kta) {
            ktaVar = (kta) wy2Var;
            int i2 = ktaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ktaVar.e = i2 - TLObject.FLAG_31;
                Object obj = ktaVar.c;
                i = ktaVar.e;
                if (i != 0) {
                    e6f.b(obj);
                    ko7 ko7Var2 = this.a;
                    boolean e = ko7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        ktaVar.a = ko7Var2;
                        ktaVar.b = e;
                        ktaVar.e = 1;
                        Object invoke = jv4Var.invoke(valueOf, ktaVar);
                        Object obj2 = sz2.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        ko7Var = ko7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        ko7Var = ko7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            ko7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = ktaVar.b;
                    ko7Var = ktaVar.a;
                    try {
                        e6f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    ko7Var.f(null);
                }
                return obj;
            }
        }
        ktaVar = new kta(this, wy2Var);
        Object obj3 = ktaVar.c;
        i = ktaVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
