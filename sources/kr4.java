// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kr4 implements fr4 {
    public final /* synthetic */ j75 a;
    public final /* synthetic */ y93 b;

    public kr4(j75 j75Var, y93 y93Var) {
        this.a = j75Var;
        this.b = y93Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.f(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new hpe(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (cph.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // fr4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(gr4 gr4Var, wy2 wy2Var) {
        jr4 jr4Var;
        int i;
        sz2 sz2Var;
        c2a c2aVar;
        c2a c2aVar2;
        y93 y93Var;
        try {
            if (wy2Var instanceof jr4) {
                jr4Var = (jr4) wy2Var;
                int i2 = jr4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    jr4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = jr4Var.a;
                    i = jr4Var.b;
                    sz2Var = sz2.a;
                    if (i != 0) {
                        wzh.b(obj);
                        j75 j75Var = this.a;
                        jr4Var.d = this;
                        jr4Var.e = gr4Var;
                        jr4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) jr4Var.d;
                                wzh.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                rfe.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            c2aVar2 = (c2a) jr4Var.d;
                            try {
                                wzh.b(obj);
                                c2aVar2.releaseIntercepted();
                                return a8f.a;
                            } catch (Throwable th2) {
                                th = th2;
                                c2aVar2.releaseIntercepted();
                                throw th;
                            }
                        }
                        gr4Var = jr4Var.e;
                        this = (kr4) jr4Var.d;
                        wzh.b(obj);
                    }
                    c2aVar = new c2a(gr4Var, jr4Var.getContext());
                    y93Var = this.b;
                    jr4Var.d = c2aVar;
                    jr4Var.e = null;
                    jr4Var.b = 3;
                    if (y93Var.a(c2aVar, null, jr4Var) != sz2Var) {
                        c2aVar2 = c2aVar;
                        c2aVar2.releaseIntercepted();
                        return a8f.a;
                    }
                    return sz2Var;
                }
            }
            y93Var = this.b;
            jr4Var.d = c2aVar;
            jr4Var.e = null;
            jr4Var.b = 3;
            if (y93Var.a(c2aVar, null, jr4Var) != sz2Var) {
            }
            return sz2Var;
        } catch (Throwable th3) {
            th = th3;
            c2aVar2 = c2aVar;
            c2aVar2.releaseIntercepted();
            throw th;
        }
        jr4Var = new jr4(this, wy2Var);
        Object obj2 = jr4Var.a;
        i = jr4Var.b;
        sz2Var = sz2.a;
        if (i != 0) {
        }
        c2aVar = new c2a(gr4Var, jr4Var.getContext());
    }
}
