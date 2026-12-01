// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ro4 implements mo4 {
    public final /* synthetic */ red a;
    public final /* synthetic */ d93 b;

    public ro4(red redVar, d93 d93Var) {
        this.a = redVar;
        this.b = d93Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.k(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new kwb(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (kse.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // mo4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(no4 no4Var, dy2 dy2Var) {
        qo4 qo4Var;
        int i;
        zy2 zy2Var;
        zw9 zw9Var;
        zw9 zw9Var2;
        d93 d93Var;
        try {
            if (dy2Var instanceof qo4) {
                qo4Var = (qo4) dy2Var;
                int i2 = qo4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    qo4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = qo4Var.a;
                    i = qo4Var.b;
                    zy2Var = zy2.a;
                    if (i != 0) {
                        l3f.b(obj);
                        red redVar = this.a;
                        qo4Var.d = this;
                        qo4Var.e = no4Var;
                        qo4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) qo4Var.d;
                                l3f.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                qmb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            zw9Var2 = (zw9) qo4Var.d;
                            try {
                                l3f.b(obj);
                                zw9Var2.releaseIntercepted();
                                return jec.a;
                            } catch (Throwable th2) {
                                th = th2;
                                zw9Var2.releaseIntercepted();
                                throw th;
                            }
                        }
                        no4Var = qo4Var.e;
                        this = (ro4) qo4Var.d;
                        l3f.b(obj);
                    }
                    zw9Var = new zw9(no4Var, qo4Var.getContext());
                    d93Var = this.b;
                    qo4Var.d = zw9Var;
                    qo4Var.e = null;
                    qo4Var.b = 3;
                    if (d93Var.a(zw9Var, null, qo4Var) != zy2Var) {
                        zw9Var2 = zw9Var;
                        zw9Var2.releaseIntercepted();
                        return jec.a;
                    }
                    return zy2Var;
                }
            }
            d93Var = this.b;
            qo4Var.d = zw9Var;
            qo4Var.e = null;
            qo4Var.b = 3;
            if (d93Var.a(zw9Var, null, qo4Var) != zy2Var) {
            }
            return zy2Var;
        } catch (Throwable th3) {
            th = th3;
            zw9Var2 = zw9Var;
            zw9Var2.releaseIntercepted();
            throw th;
        }
        qo4Var = new qo4(this, dy2Var);
        Object obj2 = qo4Var.a;
        i = qo4Var.b;
        zy2Var = zy2.a;
        if (i != 0) {
        }
        zw9Var = new zw9(no4Var, qo4Var.getContext());
    }
}
