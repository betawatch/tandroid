// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class on4 implements jn4 {
    public final /* synthetic */ t05 a;
    public final /* synthetic */ g83 b;

    public on4(t05 t05Var, g83 g83Var) {
        this.a = t05Var;
        this.b = g83Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.k(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new ytb(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (uoe.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // jn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(kn4 kn4Var, ix2 ix2Var) {
        nn4 nn4Var;
        int i;
        ey2 ey2Var;
        pu9 pu9Var;
        pu9 pu9Var2;
        g83 g83Var;
        try {
            if (ix2Var instanceof nn4) {
                nn4Var = (nn4) ix2Var;
                int i2 = nn4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    nn4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = nn4Var.a;
                    i = nn4Var.b;
                    ey2Var = ey2.a;
                    if (i != 0) {
                        k0f.b(obj);
                        t05 t05Var = this.a;
                        nn4Var.d = this;
                        nn4Var.e = kn4Var;
                        nn4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) nn4Var.d;
                                k0f.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                wtb.i("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            pu9Var2 = (pu9) nn4Var.d;
                            try {
                                k0f.b(obj);
                                pu9Var2.releaseIntercepted();
                                return xbc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                pu9Var2.releaseIntercepted();
                                throw th;
                            }
                        }
                        kn4Var = nn4Var.e;
                        this = (on4) nn4Var.d;
                        k0f.b(obj);
                    }
                    pu9Var = new pu9(kn4Var, nn4Var.getContext());
                    g83Var = this.b;
                    nn4Var.d = pu9Var;
                    nn4Var.e = null;
                    nn4Var.b = 3;
                    if (g83Var.a(pu9Var, null, nn4Var) != ey2Var) {
                        pu9Var2 = pu9Var;
                        pu9Var2.releaseIntercepted();
                        return xbc.a;
                    }
                    return ey2Var;
                }
            }
            g83Var = this.b;
            nn4Var.d = pu9Var;
            nn4Var.e = null;
            nn4Var.b = 3;
            if (g83Var.a(pu9Var, null, nn4Var) != ey2Var) {
            }
            return ey2Var;
        } catch (Throwable th3) {
            th = th3;
            pu9Var2 = pu9Var;
            pu9Var2.releaseIntercepted();
            throw th;
        }
        nn4Var = new nn4(this, ix2Var);
        Object obj2 = nn4Var.a;
        i = nn4Var.b;
        ey2Var = ey2.a;
        if (i != 0) {
        }
        pu9Var = new pu9(kn4Var, nn4Var.getContext());
    }
}
