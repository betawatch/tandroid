// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nv4 implements iv4 {
    public final /* synthetic */ qb5 a;
    public final /* synthetic */ cd3 b;

    public nv4(qb5 qb5Var, cd3 cd3Var) {
        this.a = qb5Var;
        this.b = cd3Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.e(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new acc(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (kbf.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // iv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(jv4 jv4Var, x13 x13Var) {
        mv4 mv4Var;
        int i;
        t23 t23Var;
        gaa gaaVar;
        gaa gaaVar2;
        cd3 cd3Var;
        try {
            if (x13Var instanceof mv4) {
                mv4Var = (mv4) x13Var;
                int i2 = mv4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    mv4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = mv4Var.a;
                    i = mv4Var.b;
                    t23Var = t23.a;
                    if (i != 0) {
                        jmf.b(obj);
                        qb5 qb5Var = this.a;
                        mv4Var.d = this;
                        mv4Var.e = jv4Var;
                        mv4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) mv4Var.d;
                                jmf.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                w5c.h("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            gaaVar2 = (gaa) mv4Var.d;
                            try {
                                jmf.b(obj);
                                gaaVar2.releaseIntercepted();
                                return nuc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                gaaVar2.releaseIntercepted();
                                throw th;
                            }
                        }
                        jv4Var = mv4Var.e;
                        this = (nv4) mv4Var.d;
                        jmf.b(obj);
                    }
                    gaaVar = new gaa(jv4Var, mv4Var.getContext());
                    cd3Var = this.b;
                    mv4Var.d = gaaVar;
                    mv4Var.e = null;
                    mv4Var.b = 3;
                    if (cd3Var.a(gaaVar, null, mv4Var) != t23Var) {
                        gaaVar2 = gaaVar;
                        gaaVar2.releaseIntercepted();
                        return nuc.a;
                    }
                    return t23Var;
                }
            }
            cd3Var = this.b;
            mv4Var.d = gaaVar;
            mv4Var.e = null;
            mv4Var.b = 3;
            if (cd3Var.a(gaaVar, null, mv4Var) != t23Var) {
            }
            return t23Var;
        } catch (Throwable th3) {
            th = th3;
            gaaVar2 = gaaVar;
            gaaVar2.releaseIntercepted();
            throw th;
        }
        mv4Var = new mv4(this, x13Var);
        Object obj2 = mv4Var.a;
        i = mv4Var.b;
        t23Var = t23.a;
        if (i != 0) {
        }
        gaaVar = new gaa(jv4Var, mv4Var.getContext());
    }
}
