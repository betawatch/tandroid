// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class en4 implements zm4 {
    public final /* synthetic */ o53 a;
    public final /* synthetic */ f73 b;

    public en4(o53 o53Var, f73 f73Var) {
        this.a = o53Var;
        this.b = f73Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.q(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new hye(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (pxh.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // zm4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(an4 an4Var, iw2 iw2Var) {
        dn4 dn4Var;
        int i;
        dx2 dx2Var;
        wr9 wr9Var;
        wr9 wr9Var2;
        f73 f73Var;
        try {
            if (iw2Var instanceof dn4) {
                dn4Var = (dn4) iw2Var;
                int i2 = dn4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    dn4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = dn4Var.a;
                    i = dn4Var.b;
                    dx2Var = dx2.a;
                    if (i != 0) {
                        d8i.b(obj);
                        o53 o53Var = this.a;
                        dn4Var.d = this;
                        dn4Var.e = an4Var;
                        dn4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) dn4Var.d;
                                d8i.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                fce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            wr9Var2 = (wr9) dn4Var.d;
                            try {
                                d8i.b(obj);
                                wr9Var2.releaseIntercepted();
                                return egf.a;
                            } catch (Throwable th2) {
                                th = th2;
                                wr9Var2.releaseIntercepted();
                                throw th;
                            }
                        }
                        an4Var = dn4Var.e;
                        this = (en4) dn4Var.d;
                        d8i.b(obj);
                    }
                    wr9Var = new wr9(an4Var, dn4Var.getContext());
                    f73Var = this.b;
                    dn4Var.d = wr9Var;
                    dn4Var.e = null;
                    dn4Var.b = 3;
                    if (f73Var.a(wr9Var, null, dn4Var) != dx2Var) {
                        wr9Var2 = wr9Var;
                        wr9Var2.releaseIntercepted();
                        return egf.a;
                    }
                    return dx2Var;
                }
            }
            f73Var = this.b;
            dn4Var.d = wr9Var;
            dn4Var.e = null;
            dn4Var.b = 3;
            if (f73Var.a(wr9Var, null, dn4Var) != dx2Var) {
            }
            return dx2Var;
        } catch (Throwable th3) {
            th = th3;
            wr9Var2 = wr9Var;
            wr9Var2.releaseIntercepted();
            throw th;
        }
        dn4Var = new dn4(this, iw2Var);
        Object obj2 = dn4Var.a;
        i = dn4Var.b;
        dx2Var = dx2.a;
        if (i != 0) {
        }
        wr9Var = new wr9(an4Var, dn4Var.getContext());
    }
}
