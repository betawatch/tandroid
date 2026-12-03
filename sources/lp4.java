// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class lp4 implements gp4 {
    public final /* synthetic */ rfd a;
    public final /* synthetic */ x93 b;

    public lp4(rfd rfdVar, x93 x93Var) {
        this.a = rfdVar;
        this.b = x93Var;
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
    @Override // gp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(hp4 hp4Var, xy2 xy2Var) {
        kp4 kp4Var;
        int i;
        tz2 tz2Var;
        qx9 qx9Var;
        qx9 qx9Var2;
        x93 x93Var;
        try {
            if (xy2Var instanceof kp4) {
                kp4Var = (kp4) xy2Var;
                int i2 = kp4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    kp4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = kp4Var.a;
                    i = kp4Var.b;
                    tz2Var = tz2.a;
                    if (i != 0) {
                        j4f.b(obj);
                        rfd rfdVar = this.a;
                        kp4Var.d = this;
                        kp4Var.e = hp4Var;
                        kp4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) kp4Var.d;
                                j4f.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                knb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            qx9Var2 = (qx9) kp4Var.d;
                            try {
                                j4f.b(obj);
                                qx9Var2.releaseIntercepted();
                                return gfc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                qx9Var2.releaseIntercepted();
                                throw th;
                            }
                        }
                        hp4Var = kp4Var.e;
                        this = (lp4) kp4Var.d;
                        j4f.b(obj);
                    }
                    qx9Var = new qx9(hp4Var, kp4Var.getContext());
                    x93Var = this.b;
                    kp4Var.d = qx9Var;
                    kp4Var.e = null;
                    kp4Var.b = 3;
                    if (x93Var.a(qx9Var, null, kp4Var) != tz2Var) {
                        qx9Var2 = qx9Var;
                        qx9Var2.releaseIntercepted();
                        return gfc.a;
                    }
                    return tz2Var;
                }
            }
            x93Var = this.b;
            kp4Var.d = qx9Var;
            kp4Var.e = null;
            kp4Var.b = 3;
            if (x93Var.a(qx9Var, null, kp4Var) != tz2Var) {
            }
            return tz2Var;
        } catch (Throwable th3) {
            th = th3;
            qx9Var2 = qx9Var;
            qx9Var2.releaseIntercepted();
            throw th;
        }
        kp4Var = new kp4(this, xy2Var);
        Object obj2 = kp4Var.a;
        i = kp4Var.b;
        tz2Var = tz2.a;
        if (i != 0) {
        }
        qx9Var = new qx9(hp4Var, kp4Var.getContext());
    }
}
