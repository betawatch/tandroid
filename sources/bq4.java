// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bq4 implements wp4 {
    public final /* synthetic */ oo6 a;
    public final /* synthetic */ ga3 b;

    public bq4(oo6 oo6Var, ga3 ga3Var) {
        this.a = oo6Var;
        this.b = ga3Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.i(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new wzb(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (xve.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // wp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(xp4 xp4Var, gz2 gz2Var) {
        aq4 aq4Var;
        int i;
        c03 c03Var;
        d0a d0aVar;
        d0a d0aVar2;
        ga3 ga3Var;
        try {
            if (gz2Var instanceof aq4) {
                aq4Var = (aq4) gz2Var;
                int i2 = aq4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    aq4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = aq4Var.a;
                    i = aq4Var.b;
                    c03Var = c03.a;
                    if (i != 0) {
                        f7f.b(obj);
                        oo6 oo6Var = this.a;
                        aq4Var.d = this;
                        aq4Var.e = xp4Var;
                        aq4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) aq4Var.d;
                                f7f.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                bqb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            d0aVar2 = (d0a) aq4Var.d;
                            try {
                                f7f.b(obj);
                                d0aVar2.releaseIntercepted();
                                return whc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                d0aVar2.releaseIntercepted();
                                throw th;
                            }
                        }
                        xp4Var = aq4Var.e;
                        this = (bq4) aq4Var.d;
                        f7f.b(obj);
                    }
                    d0aVar = new d0a(xp4Var, aq4Var.getContext());
                    ga3Var = this.b;
                    aq4Var.d = d0aVar;
                    aq4Var.e = null;
                    aq4Var.b = 3;
                    if (ga3Var.a(d0aVar, null, aq4Var) != c03Var) {
                        d0aVar2 = d0aVar;
                        d0aVar2.releaseIntercepted();
                        return whc.a;
                    }
                    return c03Var;
                }
            }
            ga3Var = this.b;
            aq4Var.d = d0aVar;
            aq4Var.e = null;
            aq4Var.b = 3;
            if (ga3Var.a(d0aVar, null, aq4Var) != c03Var) {
            }
            return c03Var;
        } catch (Throwable th3) {
            th = th3;
            d0aVar2 = d0aVar;
            d0aVar2.releaseIntercepted();
            throw th;
        }
        aq4Var = new aq4(this, gz2Var);
        Object obj2 = aq4Var.a;
        i = aq4Var.b;
        c03Var = c03.a;
        if (i != 0) {
        }
        d0aVar = new d0a(xp4Var, aq4Var.getContext());
    }
}
