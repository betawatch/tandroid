// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gv4 implements bv4 {
    public final /* synthetic */ vv6 a;
    public final /* synthetic */ tc3 b;

    public gv4(vv6 vv6Var, tc3 tc3Var) {
        this.a = vv6Var;
        this.b = tc3Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.f(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new utd(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (ftg.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // bv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(cv4 cv4Var, o13 o13Var) {
        fv4 fv4Var;
        int i;
        k23 k23Var;
        z8a z8aVar;
        z8a z8aVar2;
        tc3 tc3Var;
        try {
            if (o13Var instanceof fv4) {
                fv4Var = (fv4) o13Var;
                int i2 = fv4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    fv4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = fv4Var.a;
                    i = fv4Var.b;
                    k23Var = k23.a;
                    if (i != 0) {
                        c4h.b(obj);
                        vv6 vv6Var = this.a;
                        fv4Var.d = this;
                        fv4Var.e = cv4Var;
                        fv4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) fv4Var.d;
                                c4h.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                ujd.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z8aVar2 = (z8a) fv4Var.d;
                            try {
                                c4h.b(obj);
                                z8aVar2.releaseIntercepted();
                                return fce.a;
                            } catch (Throwable th2) {
                                th = th2;
                                z8aVar2.releaseIntercepted();
                                throw th;
                            }
                        }
                        cv4Var = fv4Var.e;
                        this = (gv4) fv4Var.d;
                        c4h.b(obj);
                    }
                    z8aVar = new z8a(cv4Var, fv4Var.getContext());
                    tc3Var = this.b;
                    fv4Var.d = z8aVar;
                    fv4Var.e = null;
                    fv4Var.b = 3;
                    if (tc3Var.a(z8aVar, null, fv4Var) != k23Var) {
                        z8aVar2 = z8aVar;
                        z8aVar2.releaseIntercepted();
                        return fce.a;
                    }
                    return k23Var;
                }
            }
            tc3Var = this.b;
            fv4Var.d = z8aVar;
            fv4Var.e = null;
            fv4Var.b = 3;
            if (tc3Var.a(z8aVar, null, fv4Var) != k23Var) {
            }
            return k23Var;
        } catch (Throwable th3) {
            th = th3;
            z8aVar2 = z8aVar;
            z8aVar2.releaseIntercepted();
            throw th;
        }
        fv4Var = new fv4(this, o13Var);
        Object obj2 = fv4Var.a;
        i = fv4Var.b;
        k23Var = k23.a;
        if (i != 0) {
        }
        z8aVar = new z8a(cv4Var, fv4Var.getContext());
    }
}
