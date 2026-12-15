// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class mq4 implements hq4 {
    public final /* synthetic */ vv9 a;
    public final /* synthetic */ sa3 b;

    public mq4(vv9 vv9Var, sa3 sa3Var) {
        this.a = vv9Var;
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
    
        r10 = new i1c(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (oxe.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // hq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(iq4 iq4Var, qz2 qz2Var) {
        lq4 lq4Var;
        int i;
        m03 m03Var;
        a1a a1aVar;
        a1a a1aVar2;
        sa3 sa3Var;
        try {
            if (qz2Var instanceof lq4) {
                lq4Var = (lq4) qz2Var;
                int i2 = lq4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    lq4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = lq4Var.a;
                    i = lq4Var.b;
                    m03Var = m03.a;
                    if (i != 0) {
                        q8f.b(obj);
                        vv9 vv9Var = this.a;
                        lq4Var.d = this;
                        lq4Var.e = iq4Var;
                        lq4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) lq4Var.d;
                                q8f.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                irb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            a1aVar2 = (a1a) lq4Var.d;
                            try {
                                q8f.b(obj);
                                a1aVar2.releaseIntercepted();
                                return fjc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                a1aVar2.releaseIntercepted();
                                throw th;
                            }
                        }
                        iq4Var = lq4Var.e;
                        this = (mq4) lq4Var.d;
                        q8f.b(obj);
                    }
                    a1aVar = new a1a(iq4Var, lq4Var.getContext());
                    sa3Var = this.b;
                    lq4Var.d = a1aVar;
                    lq4Var.e = null;
                    lq4Var.b = 3;
                    if (sa3Var.a(a1aVar, null, lq4Var) != m03Var) {
                        a1aVar2 = a1aVar;
                        a1aVar2.releaseIntercepted();
                        return fjc.a;
                    }
                    return m03Var;
                }
            }
            sa3Var = this.b;
            lq4Var.d = a1aVar;
            lq4Var.e = null;
            lq4Var.b = 3;
            if (sa3Var.a(a1aVar, null, lq4Var) != m03Var) {
            }
            return m03Var;
        } catch (Throwable th3) {
            th = th3;
            a1aVar2 = a1aVar;
            a1aVar2.releaseIntercepted();
            throw th;
        }
        lq4Var = new lq4(this, qz2Var);
        Object obj2 = lq4Var.a;
        i = lq4Var.b;
        m03Var = m03.a;
        if (i != 0) {
        }
        a1aVar = new a1a(iq4Var, lq4Var.getContext());
    }
}
