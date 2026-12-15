// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pq4 implements kq4 {
    public final /* synthetic */ zv9 a;
    public final /* synthetic */ sa3 b;

    public pq4(zv9 zv9Var, sa3 sa3Var) {
        this.a = zv9Var;
        this.b = sa3Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.g(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new r1c(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (aye.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // kq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(lq4 lq4Var, qz2 qz2Var) {
        oq4 oq4Var;
        int i;
        m03 m03Var;
        e1a e1aVar;
        e1a e1aVar2;
        sa3 sa3Var;
        try {
            if (qz2Var instanceof oq4) {
                oq4Var = (oq4) qz2Var;
                int i2 = oq4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    oq4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = oq4Var.a;
                    i = oq4Var.b;
                    m03Var = m03.a;
                    if (i != 0) {
                        c9f.b(obj);
                        zv9 zv9Var = this.a;
                        oq4Var.d = this;
                        oq4Var.e = lq4Var;
                        oq4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) oq4Var.d;
                                c9f.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                trb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            e1aVar2 = (e1a) oq4Var.d;
                            try {
                                c9f.b(obj);
                                e1aVar2.releaseIntercepted();
                                return ojc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                e1aVar2.releaseIntercepted();
                                throw th;
                            }
                        }
                        lq4Var = oq4Var.e;
                        this = (pq4) oq4Var.d;
                        c9f.b(obj);
                    }
                    e1aVar = new e1a(lq4Var, oq4Var.getContext());
                    sa3Var = this.b;
                    oq4Var.d = e1aVar;
                    oq4Var.e = null;
                    oq4Var.b = 3;
                    if (sa3Var.a(e1aVar, null, oq4Var) != m03Var) {
                        e1aVar2 = e1aVar;
                        e1aVar2.releaseIntercepted();
                        return ojc.a;
                    }
                    return m03Var;
                }
            }
            sa3Var = this.b;
            oq4Var.d = e1aVar;
            oq4Var.e = null;
            oq4Var.b = 3;
            if (sa3Var.a(e1aVar, null, oq4Var) != m03Var) {
            }
            return m03Var;
        } catch (Throwable th3) {
            th = th3;
            e1aVar2 = e1aVar;
            e1aVar2.releaseIntercepted();
            throw th;
        }
        oq4Var = new oq4(this, qz2Var);
        Object obj2 = oq4Var.a;
        i = oq4Var.b;
        m03Var = m03.a;
        if (i != 0) {
        }
        e1aVar = new e1a(lq4Var, oq4Var.getContext());
    }
}
