// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class tn4 implements on4 {
    public final /* synthetic */ o15 a;
    public final /* synthetic */ j83 b;

    public tn4(o15 o15Var, j83 j83Var) {
        this.a = o15Var;
        this.b = j83Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.j(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new fvb(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (fre.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // on4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(pn4 pn4Var, kx2 kx2Var) {
        sn4 sn4Var;
        int i;
        gy2 gy2Var;
        xv9 xv9Var;
        xv9 xv9Var2;
        j83 j83Var;
        try {
            if (kx2Var instanceof sn4) {
                sn4Var = (sn4) kx2Var;
                int i2 = sn4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    sn4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = sn4Var.a;
                    i = sn4Var.b;
                    gy2Var = gy2.a;
                    if (i != 0) {
                        e2f.b(obj);
                        o15 o15Var = this.a;
                        sn4Var.d = this;
                        sn4Var.e = pn4Var;
                        sn4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) sn4Var.d;
                                e2f.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                llb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            xv9Var2 = (xv9) sn4Var.d;
                            try {
                                e2f.b(obj);
                                xv9Var2.releaseIntercepted();
                                return edc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                xv9Var2.releaseIntercepted();
                                throw th;
                            }
                        }
                        pn4Var = sn4Var.e;
                        this = (tn4) sn4Var.d;
                        e2f.b(obj);
                    }
                    xv9Var = new xv9(pn4Var, sn4Var.getContext());
                    j83Var = this.b;
                    sn4Var.d = xv9Var;
                    sn4Var.e = null;
                    sn4Var.b = 3;
                    if (j83Var.a(xv9Var, null, sn4Var) != gy2Var) {
                        xv9Var2 = xv9Var;
                        xv9Var2.releaseIntercepted();
                        return edc.a;
                    }
                    return gy2Var;
                }
            }
            j83Var = this.b;
            sn4Var.d = xv9Var;
            sn4Var.e = null;
            sn4Var.b = 3;
            if (j83Var.a(xv9Var, null, sn4Var) != gy2Var) {
            }
            return gy2Var;
        } catch (Throwable th3) {
            th = th3;
            xv9Var2 = xv9Var;
            xv9Var2.releaseIntercepted();
            throw th;
        }
        sn4Var = new sn4(this, kx2Var);
        Object obj2 = sn4Var.a;
        i = sn4Var.b;
        gy2Var = gy2.a;
        if (i != 0) {
        }
        xv9Var = new xv9(pn4Var, sn4Var.getContext());
    }
}
