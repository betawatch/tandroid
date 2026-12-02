// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class kp4 implements fp4 {
    public final /* synthetic */ sfd a;
    public final /* synthetic */ w93 b;

    public kp4(sfd sfdVar, w93 w93Var) {
        this.a = sfdVar;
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
    
        r10 = new fxb(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (kte.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // fp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(gp4 gp4Var, wy2 wy2Var) {
        jp4 jp4Var;
        int i;
        sz2 sz2Var;
        qx9 qx9Var;
        qx9 qx9Var2;
        w93 w93Var;
        try {
            if (wy2Var instanceof jp4) {
                jp4Var = (jp4) wy2Var;
                int i2 = jp4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    jp4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = jp4Var.a;
                    i = jp4Var.b;
                    sz2Var = sz2.a;
                    if (i != 0) {
                        k4f.b(obj);
                        sfd sfdVar = this.a;
                        jp4Var.d = this;
                        jp4Var.e = gp4Var;
                        jp4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) jp4Var.d;
                                k4f.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                knb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            qx9Var2 = (qx9) jp4Var.d;
                            try {
                                k4f.b(obj);
                                qx9Var2.releaseIntercepted();
                                return gfc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                qx9Var2.releaseIntercepted();
                                throw th;
                            }
                        }
                        gp4Var = jp4Var.e;
                        this = (kp4) jp4Var.d;
                        k4f.b(obj);
                    }
                    qx9Var = new qx9(gp4Var, jp4Var.getContext());
                    w93Var = this.b;
                    jp4Var.d = qx9Var;
                    jp4Var.e = null;
                    jp4Var.b = 3;
                    if (w93Var.a(qx9Var, null, jp4Var) != sz2Var) {
                        qx9Var2 = qx9Var;
                        qx9Var2.releaseIntercepted();
                        return gfc.a;
                    }
                    return sz2Var;
                }
            }
            w93Var = this.b;
            jp4Var.d = qx9Var;
            jp4Var.e = null;
            jp4Var.b = 3;
            if (w93Var.a(qx9Var, null, jp4Var) != sz2Var) {
            }
            return sz2Var;
        } catch (Throwable th3) {
            th = th3;
            qx9Var2 = qx9Var;
            qx9Var2.releaseIntercepted();
            throw th;
        }
        jp4Var = new jp4(this, wy2Var);
        Object obj2 = jp4Var.a;
        i = jp4Var.b;
        sz2Var = sz2.a;
        if (i != 0) {
        }
        qx9Var = new qx9(gp4Var, jp4Var.getContext());
    }
}
