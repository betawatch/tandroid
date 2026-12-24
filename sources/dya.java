// default package

import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class dya implements ky5 {
    public final or7 a = new or7();
    public final mnd b = new mnd((byte) 7);
    public final oq9 c = new oq9((Object) new cya(2, null), (byte) 3);

    public dya(String str) {
    }

    @Override // ky5
    public final Object a(db3 db3Var) {
        return new Integer(((AtomicInteger) this.b.b).incrementAndGet());
    }

    @Override // ky5
    public final Object b(nz2 nz2Var) {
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
    /* JADX WARN: Type inference failed for: r6v0, types: [dya] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [or7] */
    @Override // ky5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(aw4 aw4Var, nz2 nz2Var) {
        aya ayaVar;
        int i;
        Object obj;
        Object obj2;
        try {
            if (nz2Var instanceof aya) {
                ayaVar = (aya) nz2Var;
                int i2 = ayaVar.e;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    ayaVar.e = i2 - TLObject.FLAG_31;
                    Object obj3 = ayaVar.c;
                    i = ayaVar.e;
                    j03 j03Var = j03.a;
                    if (i != 0) {
                        jcf.b(obj3);
                        ayaVar.a = aw4Var;
                        or7 or7Var = this.a;
                        ayaVar.b = or7Var;
                        ayaVar.e = 1;
                        Object d = or7Var.d(ayaVar);
                        obj = or7Var;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                cub.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (mr7) ayaVar.a;
                            jcf.b(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = ayaVar.b;
                        aw4Var = (aw4) ayaVar.a;
                        jcf.b(obj3);
                        obj = obj5;
                    }
                    ayaVar.a = obj;
                    ayaVar.b = null;
                    ayaVar.e = 2;
                    obj3 = aw4Var.invoke(ayaVar);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            ayaVar.a = obj;
            ayaVar.b = null;
            ayaVar.e = 2;
            obj3 = aw4Var.invoke(ayaVar);
            obj2 = obj;
        } finally {
            ((or7) this).f(null);
        }
        ayaVar = new aya(this, nz2Var);
        Object obj32 = ayaVar.c;
        i = ayaVar.e;
        j03 j03Var2 = j03.a;
    }

    @Override // ky5
    public final jq4 d() {
        return this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // ky5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ow4 ow4Var, nz2 nz2Var) {
        bya byaVar;
        int i;
        or7 or7Var;
        boolean z;
        Throwable th;
        if (nz2Var instanceof bya) {
            byaVar = (bya) nz2Var;
            int i2 = byaVar.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                byaVar.e = i2 - TLObject.FLAG_31;
                Object obj = byaVar.c;
                i = byaVar.e;
                if (i != 0) {
                    jcf.b(obj);
                    or7 or7Var2 = this.a;
                    boolean e = or7Var2.e();
                    try {
                        Object valueOf = Boolean.valueOf(e);
                        byaVar.a = or7Var2;
                        byaVar.b = e;
                        byaVar.e = 1;
                        Object invoke = ow4Var.invoke(valueOf, byaVar);
                        Object obj2 = j03.a;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        or7Var = or7Var2;
                        z = e;
                        obj = invoke;
                    } catch (Throwable th2) {
                        or7Var = or7Var2;
                        z = e;
                        th = th2;
                        if (z) {
                            or7Var.f(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z = byaVar.b;
                    or7Var = byaVar.a;
                    try {
                        jcf.b(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (z) {
                        }
                        throw th;
                    }
                }
                if (z) {
                    or7Var.f(null);
                }
                return obj;
            }
        }
        byaVar = new bya(this, nz2Var);
        Object obj3 = byaVar.c;
        i = byaVar.e;
        if (i != 0) {
        }
        if (z) {
        }
        return obj3;
    }
}
