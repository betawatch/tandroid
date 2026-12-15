// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pq4 implements kq4 {
    public final /* synthetic */ bw9 a;
    public final /* synthetic */ sa3 b;

    public pq4(bw9 bw9Var, sa3 sa3Var) {
        this.a = bw9Var;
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
    
        r10 = new t1c(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (cye.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // kq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(lq4 lq4Var, qz2 qz2Var) {
        oq4 oq4Var;
        int i;
        m03 m03Var;
        g1a g1aVar;
        g1a g1aVar2;
        sa3 sa3Var;
        try {
            if (qz2Var instanceof oq4) {
                oq4Var = (oq4) qz2Var;
                int i2 = oq4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    oq4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = oq4Var.a;
                    i = oq4Var.b;
                    m03Var = m03.a;
                    if (i != 0) {
                        e9f.b(obj);
                        bw9 bw9Var = this.a;
                        oq4Var.d = this;
                        oq4Var.e = lq4Var;
                        oq4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) oq4Var.d;
                                e9f.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                vrb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            g1aVar2 = (g1a) oq4Var.d;
                            try {
                                e9f.b(obj);
                                g1aVar2.releaseIntercepted();
                                return qjc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                g1aVar2.releaseIntercepted();
                                throw th;
                            }
                        }
                        lq4Var = oq4Var.e;
                        this = (pq4) oq4Var.d;
                        e9f.b(obj);
                    }
                    g1aVar = new g1a(lq4Var, oq4Var.getContext());
                    sa3Var = this.b;
                    oq4Var.d = g1aVar;
                    oq4Var.e = null;
                    oq4Var.b = 3;
                    if (sa3Var.a(g1aVar, null, oq4Var) != m03Var) {
                        g1aVar2 = g1aVar;
                        g1aVar2.releaseIntercepted();
                        return qjc.a;
                    }
                    return m03Var;
                }
            }
            sa3Var = this.b;
            oq4Var.d = g1aVar;
            oq4Var.e = null;
            oq4Var.b = 3;
            if (sa3Var.a(g1aVar, null, oq4Var) != m03Var) {
            }
            return m03Var;
        } catch (Throwable th3) {
            th = th3;
            g1aVar2 = g1aVar;
            g1aVar2.releaseIntercepted();
            throw th;
        }
        oq4Var = new oq4(this, qz2Var);
        Object obj2 = oq4Var.a;
        i = oq4Var.b;
        m03Var = m03.a;
        if (i != 0) {
        }
        g1aVar = new g1a(lq4Var, oq4Var.getContext());
    }
}
