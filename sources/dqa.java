// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dqa implements qt5 {
    public final jm7 a = new jm7();
    public final pdd b = new pdd((byte) 7);
    public final d39 c = new d39(new cqa(2, null), 7);

    public dqa(String str) {
    }

    @Override // qt5
    public final Object a(z83 z83Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override // qt5
    public final Object b(kx2 kx2Var) {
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
    /* JADX WARN: Type inference failed for: r6v0, types: [dqa] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [jm7] */
    @Override // qt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ws4 ws4Var, kx2 kx2Var) {
        aqa aqaVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (kx2Var instanceof aqa) {
                aqaVar = (aqa) kx2Var;
                int i2 = aqaVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    aqaVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = aqaVar.c;
                    i = aqaVar.e;
                    gy2 gy2Var = gy2.a;
                    if (i != 0) {
                        e2f.b(obj3);
                        aqaVar.a = ws4Var;
                        jm7 jm7Var = this.a;
                        aqaVar.b = jm7Var;
                        aqaVar.e = 1;
                        Object d = jm7Var.d(aqaVar);
                        obj = jm7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                llb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (hm7) aqaVar.a;
                            e2f.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = aqaVar.b;
                        ws4Var = (ws4) aqaVar.a;
                        e2f.b(obj3);
                        obj = obj5;
                    }
                    aqaVar.a = obj;
                    aqaVar.b = null;
                    aqaVar.e = 2;
                    obj3 = ws4Var.invoke(aqaVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            aqaVar.a = obj;
            aqaVar.b = null;
            aqaVar.e = 2;
            obj3 = ws4Var.invoke(aqaVar);
            obj2 = obj;
        } finally {
            ((jm7) this).f(null);
        }
        aqaVar = new aqa(this, kx2Var);
        Object obj32 = aqaVar.c;
        i = aqaVar.e;
        gy2 gy2Var2 = gy2.a;
    }

    @Override // qt5
    public final on4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // qt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(kt4 kt4Var, kx2 kx2Var) {
        bqa bqaVar;
        int i;
        jm7 jm7Var;
        boolean z;
        Throwable th;
        if (kx2Var instanceof bqa) {
            bqaVar = (bqa) kx2Var;
            int i2 = bqaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                bqaVar.e = i2 - TLObject.FLAG_31;
                Object obj = bqaVar.c;
                i = bqaVar.e;
                if (i != 0) {
                    e2f.b(obj);
                    jm7 jm7Var2 = this.a;
                    boolean e = jm7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        bqaVar.a = jm7Var2;
                        bqaVar.b = e;
                        bqaVar.e = 1;
                        Object invoke = kt4Var.invoke(valueOf, bqaVar);
                        Object obj2 = gy2.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        jm7Var = jm7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        jm7Var = jm7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            jm7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = bqaVar.b;
                    jm7Var = bqaVar.a;
                    try {
                        e2f.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    jm7Var.f(null);
                }
                return obj;
            }
        }
        bqaVar = new bqa(this, kx2Var);
        Object obj3 = bqaVar.c;
        i = bqaVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
