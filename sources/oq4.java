// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class oq4 implements jq4 {
    public final /* synthetic */ d65 a;
    public final /* synthetic */ na3 b;

    public oq4(d65 d65Var, na3 na3Var) {
        this.a = d65Var;
        this.b = na3Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.e(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new d4c(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (b1f.a(r10, r9, r9, r0) == r6) goto L40;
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
    public final Object e(kq4 kq4Var, nz2 nz2Var) {
        nq4 nq4Var;
        int i;
        j03 j03Var;
        z2a z2aVar;
        z2a z2aVar2;
        na3 na3Var;
        try {
            if (nz2Var instanceof nq4) {
                nq4Var = (nq4) nz2Var;
                int i2 = nq4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    nq4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = nq4Var.a;
                    i = nq4Var.b;
                    j03Var = j03.a;
                    if (i != 0) {
                        icf.b(obj);
                        d65 d65Var = this.a;
                        nq4Var.d = this;
                        nq4Var.e = kq4Var;
                        nq4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) nq4Var.d;
                                icf.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                cub.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z2aVar2 = (z2a) nq4Var.d;
                            try {
                                icf.b(obj);
                                z2aVar2.releaseIntercepted();
                                return emc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                z2aVar2.releaseIntercepted();
                                throw th;
                            }
                        }
                        kq4Var = nq4Var.e;
                        this = (oq4) nq4Var.d;
                        icf.b(obj);
                    }
                    z2aVar = new z2a(kq4Var, nq4Var.getContext());
                    na3Var = this.b;
                    nq4Var.d = z2aVar;
                    nq4Var.e = null;
                    nq4Var.b = 3;
                    if (na3Var.a(z2aVar, null, nq4Var) != j03Var) {
                        z2aVar2 = z2aVar;
                        z2aVar2.releaseIntercepted();
                        return emc.a;
                    }
                    return j03Var;
                }
            }
            na3Var = this.b;
            nq4Var.d = z2aVar;
            nq4Var.e = null;
            nq4Var.b = 3;
            if (na3Var.a(z2aVar, null, nq4Var) != j03Var) {
            }
            return j03Var;
        } catch (Throwable th3) {
            th = th3;
            z2aVar2 = z2aVar;
            z2aVar2.releaseIntercepted();
            throw th;
        }
        nq4Var = new nq4(this, nz2Var);
        Object obj2 = nq4Var.a;
        i = nq4Var.b;
        j03Var = j03.a;
        if (i != 0) {
        }
        z2aVar = new z2a(kq4Var, nq4Var.getContext());
    }
}
