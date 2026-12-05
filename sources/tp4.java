// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tp4 implements op4 {
    public final /* synthetic */ ghd a;
    public final /* synthetic */ w93 b;

    public tp4(ghd ghdVar, w93 w93Var) {
        this.a = ghdVar;
        this.b = w93Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(5:(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|30|31|(3:33|15|16)|34))|30|31|(0)|34)|45|6|7|(0)(0)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r10.k(r9, r0) != r6) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0082, code lost:
    
        r10 = new vyb(r9);
        r9 = r8.b;
        r0.d = r9;
        r0.e = null;
        r0.b = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
    
        if (zue.a(r10, r9, r9, r0) == r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // op4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(pp4 pp4Var, wy2 wy2Var) {
        sp4 sp4Var;
        int i;
        sz2 sz2Var;
        xy9 xy9Var;
        xy9 xy9Var2;
        w93 w93Var;
        try {
            if (wy2Var instanceof sp4) {
                sp4Var = (sp4) wy2Var;
                int i2 = sp4Var.b;
                if ((i2 & TLObject.FLAG_31) != 0) {
                    sp4Var.b = i2 - TLObject.FLAG_31;
                    Object obj = sp4Var.a;
                    i = sp4Var.b;
                    sz2Var = sz2.a;
                    if (i != 0) {
                        e6f.b(obj);
                        ghd ghdVar = this.a;
                        sp4Var.d = this;
                        sp4Var.e = pp4Var;
                        sp4Var.b = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) sp4Var.d;
                                e6f.b(obj);
                                throw th;
                            }
                            if (i != 3) {
                                xob.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            xy9Var2 = (xy9) sp4Var.d;
                            try {
                                e6f.b(obj);
                                xy9Var2.releaseIntercepted();
                                return vgc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                xy9Var2.releaseIntercepted();
                                throw th;
                            }
                        }
                        pp4Var = sp4Var.e;
                        this = (tp4) sp4Var.d;
                        e6f.b(obj);
                    }
                    xy9Var = new xy9(pp4Var, sp4Var.getContext());
                    w93Var = this.b;
                    sp4Var.d = xy9Var;
                    sp4Var.e = null;
                    sp4Var.b = 3;
                    if (w93Var.a(xy9Var, null, sp4Var) != sz2Var) {
                        xy9Var2 = xy9Var;
                        xy9Var2.releaseIntercepted();
                        return vgc.a;
                    }
                    return sz2Var;
                }
            }
            w93Var = this.b;
            sp4Var.d = xy9Var;
            sp4Var.e = null;
            sp4Var.b = 3;
            if (w93Var.a(xy9Var, null, sp4Var) != sz2Var) {
            }
            return sz2Var;
        } catch (Throwable th3) {
            th = th3;
            xy9Var2 = xy9Var;
            xy9Var2.releaseIntercepted();
            throw th;
        }
        sp4Var = new sp4(this, wy2Var);
        Object obj2 = sp4Var.a;
        i = sp4Var.b;
        sz2Var = sz2.a;
        if (i != 0) {
        }
        xy9Var = new xy9(pp4Var, sp4Var.getContext());
    }
}
