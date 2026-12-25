// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class lv4 implements gv4 {
    public final /* synthetic */ ob5 a;
    public final /* synthetic */ ad3 b;

    public lv4(ob5 ob5Var, ad3 ad3Var) {
        this.a = ob5Var;
        this.b = ad3Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.e(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new sac(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (caf.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // gv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(hv4 hv4Var, v13 v13Var) {
        kv4 kv4Var;
        int i;
        r23 r23Var;
        g9a g9aVar;
        g9a g9aVar2;
        ad3 ad3Var;
        try {
            if (v13Var instanceof kv4) {
                kv4Var = (kv4) v13Var;
                int i2 = kv4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    kv4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = kv4Var.a;
                    i = kv4Var.b;
                    r23Var = r23.a;
                    if (i != 0) {
                        blf.b(obj);
                        ob5 ob5Var = this.a;
                        kv4Var.d = this;
                        kv4Var.e = hv4Var;
                        kv4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) kv4Var.d;
                                blf.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                qac.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            g9aVar2 = (g9a) kv4Var.d;
                            try {
                                blf.b(obj);
                                g9aVar2.releaseIntercepted();
                                return etc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                g9aVar2.releaseIntercepted();
                                throw th;
                            }
                        }
                        hv4Var = kv4Var.e;
                        this = (lv4) kv4Var.d;
                        blf.b(obj);
                    }
                    g9aVar = new g9a(hv4Var, kv4Var.getContext());
                    ad3Var = this.b;
                    kv4Var.d = g9aVar;
                    kv4Var.e = null;
                    kv4Var.b = 3;
                    if (ad3Var.a(g9aVar, null, kv4Var) != r23Var) {
                        g9aVar2 = g9aVar;
                        g9aVar2.releaseIntercepted();
                        return etc.a;
                    }
                    return r23Var;
                }
            }
            ad3Var = this.b;
            kv4Var.d = g9aVar;
            kv4Var.e = null;
            kv4Var.b = 3;
            if (ad3Var.a(g9aVar, null, kv4Var) != r23Var) {
            }
            return r23Var;
        } catch (Throwable th3) {
            th = th3;
            g9aVar2 = g9aVar;
            g9aVar2.releaseIntercepted();
            throw th;
        }
        kv4Var = new kv4(this, v13Var);
        Object obj2 = kv4Var.a;
        i = kv4Var.b;
        r23Var = r23.a;
        if (i != 0) {
        }
        g9aVar = new g9a(hv4Var, kv4Var.getContext());
    }
}
