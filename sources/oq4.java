// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class oq4 implements jq4 {
    public final /* synthetic */ yv9 a;
    public final /* synthetic */ sa3 b;

    public oq4(yv9 yv9Var, sa3 sa3Var) {
        this.a = yv9Var;
        this.b = sa3Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.g(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new p1c(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (yxe.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // jq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(kq4 kq4Var, qz2 qz2Var) {
        nq4 nq4Var;
        int i;
        m03 m03Var;
        d1a d1aVar;
        d1a d1aVar2;
        sa3 sa3Var;
        try {
            if (qz2Var instanceof nq4) {
                nq4Var = (nq4) qz2Var;
                int i2 = nq4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    nq4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = nq4Var.a;
                    i = nq4Var.b;
                    m03Var = m03.a;
                    if (i != 0) {
                        a9f.b(obj);
                        yv9 yv9Var = this.a;
                        nq4Var.d = this;
                        nq4Var.e = kq4Var;
                        nq4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) nq4Var.d;
                                a9f.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                prb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            d1aVar2 = (d1a) nq4Var.d;
                            try {
                                a9f.b(obj);
                                d1aVar2.releaseIntercepted();
                                return mjc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                d1aVar2.releaseIntercepted();
                                throw th;
                            }
                        }
                        kq4Var = nq4Var.e;
                        this = (oq4) nq4Var.d;
                        a9f.b(obj);
                    }
                    d1aVar = new d1a(kq4Var, nq4Var.getContext());
                    sa3Var = this.b;
                    nq4Var.d = d1aVar;
                    nq4Var.e = null;
                    nq4Var.b = 3;
                    if (sa3Var.a(d1aVar, null, nq4Var) != m03Var) {
                        d1aVar2 = d1aVar;
                        d1aVar2.releaseIntercepted();
                        return mjc.a;
                    }
                    return m03Var;
                }
            }
            sa3Var = this.b;
            nq4Var.d = d1aVar;
            nq4Var.e = null;
            nq4Var.b = 3;
            if (sa3Var.a(d1aVar, null, nq4Var) != m03Var) {
            }
            return m03Var;
        } catch (Throwable th3) {
            th = th3;
            d1aVar2 = d1aVar;
            d1aVar2.releaseIntercepted();
            throw th;
        }
        nq4Var = new nq4(this, qz2Var);
        Object obj2 = nq4Var.a;
        i = nq4Var.b;
        m03Var = m03.a;
        if (i != 0) {
        }
        d1aVar = new d1a(kq4Var, nq4Var.getContext());
    }
}
