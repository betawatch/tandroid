// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class uka implements ft5 {
    public final zk7 a = new zk7();
    public final mm9 b = new mm9((byte) 7);
    public final vm7 c = new vm7(new tka(2, null), 19);

    public uka(String str) {
    }

    @Override // ft5
    public final Object a(v73 v73Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override // ft5
    public final Object b(iw2 iw2Var) {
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
    /* JADX WARN: Type inference failed for: r6v0, types: [uka] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [zk7] */
    @Override // ft5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ns4 ns4Var, iw2 iw2Var) {
        rka rkaVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (iw2Var instanceof rka) {
                rkaVar = (rka) iw2Var;
                int i2 = rkaVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    rkaVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = rkaVar.c;
                    i = rkaVar.e;
                    dx2 dx2Var = dx2.a;
                    if (i != 0) {
                        d8i.b(obj3);
                        rkaVar.a = ns4Var;
                        zk7 zk7Var = this.a;
                        rkaVar.b = zk7Var;
                        rkaVar.e = 1;
                        Object d = zk7Var.d(rkaVar);
                        obj = zk7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                fce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (xk7) rkaVar.a;
                            d8i.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = rkaVar.b;
                        ns4Var = (ns4) rkaVar.a;
                        d8i.b(obj3);
                        obj = obj5;
                    }
                    rkaVar.a = obj;
                    rkaVar.b = null;
                    rkaVar.e = 2;
                    obj3 = ns4Var.invoke(rkaVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            rkaVar.a = obj;
            rkaVar.b = null;
            rkaVar.e = 2;
            obj3 = ns4Var.invoke(rkaVar);
            obj2 = obj;
        } finally {
            ((zk7) this).f(null);
        }
        rkaVar = new rka(this, iw2Var);
        Object obj32 = rkaVar.c;
        i = rkaVar.e;
        dx2 dx2Var2 = dx2.a;
    }

    @Override // ft5
    public final zm4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // ft5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(bt4 bt4Var, iw2 iw2Var) {
        ska skaVar;
        int i;
        zk7 zk7Var;
        boolean z;
        Throwable th;
        if (iw2Var instanceof ska) {
            skaVar = (ska) iw2Var;
            int i2 = skaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                skaVar.e = i2 - TLObject.FLAG_31;
                Object obj = skaVar.c;
                i = skaVar.e;
                if (i != 0) {
                    d8i.b(obj);
                    zk7 zk7Var2 = this.a;
                    boolean e = zk7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        skaVar.a = zk7Var2;
                        skaVar.b = e;
                        skaVar.e = 1;
                        Object invoke = bt4Var.invoke(valueOf, skaVar);
                        Object obj2 = dx2.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        zk7Var = zk7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        zk7Var = zk7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            zk7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = skaVar.b;
                    zk7Var = skaVar.a;
                    try {
                        d8i.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    zk7Var.f(null);
                }
                return obj;
            }
        }
        skaVar = new ska(this, iw2Var);
        Object obj3 = skaVar.c;
        i = skaVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
