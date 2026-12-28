// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class jr4 implements er4 {
    public final /* synthetic */ i75 a;
    public final /* synthetic */ x93 b;

    public jr4(i75 i75Var, x93 x93Var) {
        this.a = i75Var;
        this.b = x93Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.f(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new jme(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (llh.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // er4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fr4 fr4Var, uy2 uy2Var) {
        ir4 ir4Var;
        int i;
        qz2 qz2Var;
        j0a j0aVar;
        j0a j0aVar2;
        x93 x93Var;
        try {
            if (uy2Var instanceof ir4) {
                ir4Var = (ir4) uy2Var;
                int i2 = ir4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    ir4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = ir4Var.a;
                    i = ir4Var.b;
                    qz2Var = qz2.a;
                    if (i != 0) {
                        gwh.b(obj);
                        i75 i75Var = this.a;
                        ir4Var.d = this;
                        ir4Var.e = fr4Var;
                        ir4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) ir4Var.d;
                                gwh.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                vce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            j0aVar2 = (j0a) ir4Var.d;
                            try {
                                gwh.b(obj);
                                j0aVar2.releaseIntercepted();
                                return j4f.a;
                            } catch (Throwable th2) {
                                th = th2;
                                j0aVar2.releaseIntercepted();
                                throw th;
                            }
                        }
                        fr4Var = ir4Var.e;
                        this = (jr4) ir4Var.d;
                        gwh.b(obj);
                    }
                    j0aVar = new j0a(fr4Var, ir4Var.getContext());
                    x93Var = this.b;
                    ir4Var.d = j0aVar;
                    ir4Var.e = null;
                    ir4Var.b = 3;
                    if (x93Var.a(j0aVar, null, ir4Var) != qz2Var) {
                        j0aVar2 = j0aVar;
                        j0aVar2.releaseIntercepted();
                        return j4f.a;
                    }
                    return qz2Var;
                }
            }
            x93Var = this.b;
            ir4Var.d = j0aVar;
            ir4Var.e = null;
            ir4Var.b = 3;
            if (x93Var.a(j0aVar, null, ir4Var) != qz2Var) {
            }
            return qz2Var;
        } catch (Throwable th3) {
            th = th3;
            j0aVar2 = j0aVar;
            j0aVar2.releaseIntercepted();
            throw th;
        }
        ir4Var = new ir4(this, uy2Var);
        Object obj2 = ir4Var.a;
        i = ir4Var.b;
        qz2Var = qz2.a;
        if (i != 0) {
        }
        j0aVar = new j0a(fr4Var, ir4Var.getContext());
    }
}
