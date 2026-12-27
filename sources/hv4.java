// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hv4 implements cv4 {
    public final /* synthetic */ xv6 a;
    public final /* synthetic */ uc3 b;

    public hv4(xv6 xv6Var, uc3 uc3Var) {
        this.a = xv6Var;
        this.b = uc3Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.f(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new evd(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (rug.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // cv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(dv4 dv4Var, p13 p13Var) {
        gv4 gv4Var;
        int i;
        l23 l23Var;
        y9a y9aVar;
        y9a y9aVar2;
        uc3 uc3Var;
        try {
            if (p13Var instanceof gv4) {
                gv4Var = (gv4) p13Var;
                int i2 = gv4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    gv4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = gv4Var.a;
                    i = gv4Var.b;
                    l23Var = l23.a;
                    if (i != 0) {
                        q5h.b(obj);
                        xv6 xv6Var = this.a;
                        gv4Var.d = this;
                        gv4Var.e = dv4Var;
                        gv4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) gv4Var.d;
                                q5h.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                dld.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            y9aVar2 = (y9a) gv4Var.d;
                            try {
                                q5h.b(obj);
                                y9aVar2.releaseIntercepted();
                                return rde.a;
                            } catch (Throwable th2) {
                                th = th2;
                                y9aVar2.releaseIntercepted();
                                throw th;
                            }
                        }
                        dv4Var = gv4Var.e;
                        this = (hv4) gv4Var.d;
                        q5h.b(obj);
                    }
                    y9aVar = new y9a(dv4Var, gv4Var.getContext());
                    uc3Var = this.b;
                    gv4Var.d = y9aVar;
                    gv4Var.e = null;
                    gv4Var.b = 3;
                    if (uc3Var.a(y9aVar, null, gv4Var) != l23Var) {
                        y9aVar2 = y9aVar;
                        y9aVar2.releaseIntercepted();
                        return rde.a;
                    }
                    return l23Var;
                }
            }
            uc3Var = this.b;
            gv4Var.d = y9aVar;
            gv4Var.e = null;
            gv4Var.b = 3;
            if (uc3Var.a(y9aVar, null, gv4Var) != l23Var) {
            }
            return l23Var;
        } catch (Throwable th3) {
            th = th3;
            y9aVar2 = y9aVar;
            y9aVar2.releaseIntercepted();
            throw th;
        }
        gv4Var = new gv4(this, p13Var);
        Object obj2 = gv4Var.a;
        i = gv4Var.b;
        l23Var = l23.a;
        if (i != 0) {
        }
        y9aVar = new y9a(dv4Var, gv4Var.getContext());
    }
}
