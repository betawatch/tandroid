// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class qo4 implements lo4 {
    public final /* synthetic */ sed a;
    public final /* synthetic */ d93 b;

    public qo4(sed sedVar, d93 d93Var) {
        this.a = sedVar;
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
    
        r10 = new mwb(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (lse.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // lo4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(mo4 mo4Var, dy2 dy2Var) {
        po4 po4Var;
        int i;
        zy2 zy2Var;
        ax9 ax9Var;
        ax9 ax9Var2;
        d93 d93Var;
        try {
            if (dy2Var instanceof po4) {
                po4Var = (po4) dy2Var;
                int i2 = po4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    po4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = po4Var.a;
                    i = po4Var.b;
                    zy2Var = zy2.a;
                    if (i != 0) {
                        m3f.b(obj);
                        sed sedVar = this.a;
                        po4Var.d = this;
                        po4Var.e = mo4Var;
                        po4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) po4Var.d;
                                m3f.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                rmb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ax9Var2 = (ax9) po4Var.d;
                            try {
                                m3f.b(obj);
                                ax9Var2.releaseIntercepted();
                                return lec.a;
                            } catch (Throwable th2) {
                                th = th2;
                                ax9Var2.releaseIntercepted();
                                throw th;
                            }
                        }
                        mo4Var = po4Var.e;
                        this = (qo4) po4Var.d;
                        m3f.b(obj);
                    }
                    ax9Var = new ax9(mo4Var, po4Var.getContext());
                    d93Var = this.b;
                    po4Var.d = ax9Var;
                    po4Var.e = null;
                    po4Var.b = 3;
                    if (d93Var.a(ax9Var, null, po4Var) != zy2Var) {
                        ax9Var2 = ax9Var;
                        ax9Var2.releaseIntercepted();
                        return lec.a;
                    }
                    return zy2Var;
                }
            }
            d93Var = this.b;
            po4Var.d = ax9Var;
            po4Var.e = null;
            po4Var.b = 3;
            if (d93Var.a(ax9Var, null, po4Var) != zy2Var) {
            }
            return zy2Var;
        } catch (Throwable th3) {
            th = th3;
            ax9Var2 = ax9Var;
            ax9Var2.releaseIntercepted();
            throw th;
        }
        po4Var = new po4(this, dy2Var);
        Object obj2 = po4Var.a;
        i = po4Var.b;
        zy2Var = zy2.a;
        if (i != 0) {
        }
        ax9Var = new ax9(mo4Var, po4Var.getContext());
    }
}
