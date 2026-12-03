// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jp4 implements ep4 {
    public final /* synthetic */ rfd a;
    public final /* synthetic */ w93 b;

    public jp4(rfd rfdVar, w93 w93Var) {
        this.a = rfdVar;
        this.b = w93Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.k(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new exb(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (jte.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // ep4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fp4 fp4Var, wy2 wy2Var) {
        ip4 ip4Var;
        int i;
        sz2 sz2Var;
        px9 px9Var;
        px9 px9Var2;
        w93 w93Var;
        try {
            if (wy2Var instanceof ip4) {
                ip4Var = (ip4) wy2Var;
                int i2 = ip4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    ip4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = ip4Var.a;
                    i = ip4Var.b;
                    sz2Var = sz2.a;
                    if (i != 0) {
                        j4f.b(obj);
                        rfd rfdVar = this.a;
                        ip4Var.d = this;
                        ip4Var.e = fp4Var;
                        ip4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) ip4Var.d;
                                j4f.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                jnb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            px9Var2 = (px9) ip4Var.d;
                            try {
                                j4f.b(obj);
                                px9Var2.releaseIntercepted();
                                return ffc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                px9Var2.releaseIntercepted();
                                throw th;
                            }
                        }
                        fp4Var = ip4Var.e;
                        this = (jp4) ip4Var.d;
                        j4f.b(obj);
                    }
                    px9Var = new px9(fp4Var, ip4Var.getContext());
                    w93Var = this.b;
                    ip4Var.d = px9Var;
                    ip4Var.e = null;
                    ip4Var.b = 3;
                    if (w93Var.a(px9Var, null, ip4Var) != sz2Var) {
                        px9Var2 = px9Var;
                        px9Var2.releaseIntercepted();
                        return ffc.a;
                    }
                    return sz2Var;
                }
            }
            w93Var = this.b;
            ip4Var.d = px9Var;
            ip4Var.e = null;
            ip4Var.b = 3;
            if (w93Var.a(px9Var, null, ip4Var) != sz2Var) {
            }
            return sz2Var;
        } catch (Throwable th3) {
            th = th3;
            px9Var2 = px9Var;
            px9Var2.releaseIntercepted();
            throw th;
        }
        ip4Var = new ip4(this, wy2Var);
        Object obj2 = ip4Var.a;
        i = ip4Var.b;
        sz2Var = sz2.a;
        if (i != 0) {
        }
        px9Var = new px9(fp4Var, ip4Var.getContext());
    }
}
