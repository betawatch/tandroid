// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class un4 implements pn4 {
    public final /* synthetic */ p15 a;
    public final /* synthetic */ f93 b;

    public un4(p15 p15Var, f93 f93Var) {
        this.a = p15Var;
        this.b = f93Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.j(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new kub(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (kpe.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // pn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(qn4 qn4Var, fy2 fy2Var) {
        tn4 tn4Var;
        int i;
        bz2 bz2Var;
        zu9 zu9Var;
        zu9 zu9Var2;
        f93 f93Var;
        try {
            if (fy2Var instanceof tn4) {
                tn4Var = (tn4) fy2Var;
                int i2 = tn4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    tn4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = tn4Var.a;
                    i = tn4Var.b;
                    bz2Var = bz2.a;
                    if (i != 0) {
                        w0f.b(obj);
                        p15 p15Var = this.a;
                        tn4Var.d = this;
                        tn4Var.e = qn4Var;
                        tn4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) tn4Var.d;
                                w0f.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                okb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            zu9Var2 = (zu9) tn4Var.d;
                            try {
                                w0f.b(obj);
                                zu9Var2.releaseIntercepted();
                                return icc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                zu9Var2.releaseIntercepted();
                                throw th;
                            }
                        }
                        qn4Var = tn4Var.e;
                        this = (un4) tn4Var.d;
                        w0f.b(obj);
                    }
                    zu9Var = new zu9(qn4Var, tn4Var.getContext());
                    f93Var = this.b;
                    tn4Var.d = zu9Var;
                    tn4Var.e = null;
                    tn4Var.b = 3;
                    if (f93Var.a(zu9Var, null, tn4Var) != bz2Var) {
                        zu9Var2 = zu9Var;
                        zu9Var2.releaseIntercepted();
                        return icc.a;
                    }
                    return bz2Var;
                }
            }
            f93Var = this.b;
            tn4Var.d = zu9Var;
            tn4Var.e = null;
            tn4Var.b = 3;
            if (f93Var.a(zu9Var, null, tn4Var) != bz2Var) {
            }
            return bz2Var;
        } catch (Throwable th3) {
            th = th3;
            zu9Var2 = zu9Var;
            zu9Var2.releaseIntercepted();
            throw th;
        }
        tn4Var = new tn4(this, fy2Var);
        Object obj2 = tn4Var.a;
        i = tn4Var.b;
        bz2Var = bz2.a;
        if (i != 0) {
        }
        zu9Var = new zu9(qn4Var, tn4Var.getContext());
    }
}
