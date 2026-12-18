// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class iu4 implements du4 {
    public final /* synthetic */ ha5 a;
    public final /* synthetic */ yb3 b;

    public iu4(ha5 ha5Var, yb3 yb3Var) {
        this.a = ha5Var;
        this.b = yb3Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.d(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new y9c(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (x8f.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // du4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(eu4 eu4Var, v03 v03Var) {
        hu4 hu4Var;
        int i;
        r13 r13Var;
        s8a s8aVar;
        s8a s8aVar2;
        yb3 yb3Var;
        try {
            if (v03Var instanceof hu4) {
                hu4Var = (hu4) v03Var;
                int i2 = hu4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    hu4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = hu4Var.a;
                    i = hu4Var.b;
                    r13Var = r13.a;
                    if (i != 0) {
                        wjf.b(obj);
                        ha5 ha5Var = this.a;
                        hu4Var.d = this;
                        hu4Var.e = eu4Var;
                        hu4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) hu4Var.d;
                                wjf.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                wzb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            s8aVar2 = (s8a) hu4Var.d;
                            try {
                                wjf.b(obj);
                                s8aVar2.releaseIntercepted();
                                return fsc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                s8aVar2.releaseIntercepted();
                                throw th;
                            }
                        }
                        eu4Var = hu4Var.e;
                        this = (iu4) hu4Var.d;
                        wjf.b(obj);
                    }
                    s8aVar = new s8a(eu4Var, hu4Var.getContext());
                    yb3Var = this.b;
                    hu4Var.d = s8aVar;
                    hu4Var.e = null;
                    hu4Var.b = 3;
                    if (yb3Var.a(s8aVar, null, hu4Var) != r13Var) {
                        s8aVar2 = s8aVar;
                        s8aVar2.releaseIntercepted();
                        return fsc.a;
                    }
                    return r13Var;
                }
            }
            yb3Var = this.b;
            hu4Var.d = s8aVar;
            hu4Var.e = null;
            hu4Var.b = 3;
            if (yb3Var.a(s8aVar, null, hu4Var) != r13Var) {
            }
            return r13Var;
        } catch (Throwable th3) {
            th = th3;
            s8aVar2 = s8aVar;
            s8aVar2.releaseIntercepted();
            throw th;
        }
        hu4Var = new hu4(this, v03Var);
        Object obj2 = hu4Var.a;
        i = hu4Var.b;
        r13Var = r13.a;
        if (i != 0) {
        }
        s8aVar = new s8a(eu4Var, hu4Var.getContext());
    }
}
