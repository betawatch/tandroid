// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pr4 implements gr4 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ gr4 b;
    public final /* synthetic */ Serializable c;

    public pr4(gr4 gr4Var, mi9 mi9Var) {
        this.b = gr4Var;
        this.c = mi9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (r11.c(r10, r0) == r3) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        if (r11 != r3) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a1  */
    /* JADX WARN: Type inference failed for: r9v14 */
    @Override // gr4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, wy2 wy2Var) {
        or4 or4Var;
        int i;
        tr4 tr4Var;
        Object obj2;
        int i2;
        ?? r9;
        pr4 pr4Var;
        byte b = this.a;
        Object obj3 = a8f.a;
        Object obj4 = sz2.a;
        boolean z = true;
        switch (b) {
            case 0:
                try {
                    if (wy2Var instanceof or4) {
                        or4Var = (or4) wy2Var;
                        int i3 = or4Var.d;
                        if ((i3 & TLObject.FLAG_31) != 0) {
                            or4Var.d = i3 - TLObject.FLAG_31;
                            Object obj5 = or4Var.b;
                            i = or4Var.d;
                            if (i != 0) {
                                wzh.b(obj5);
                                gr4 gr4Var = this.b;
                                or4Var.a = this;
                                or4Var.d = 1;
                                Object c = gr4Var.c(obj, or4Var);
                                this = c;
                                if (c == obj4) {
                                    obj3 = obj4;
                                    this = c;
                                }
                            } else {
                                if (i != 1) {
                                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                pr4 pr4Var2 = or4Var.a;
                                wzh.b(obj5);
                                this = pr4Var2;
                            }
                            return obj3;
                        }
                    }
                    if (i != 0) {
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((mi9) this.c).a = th;
                    throw th;
                }
                or4Var = new or4(this, wy2Var);
                Object obj52 = or4Var.b;
                i = or4Var.d;
            default:
                if (wy2Var instanceof tr4) {
                    tr4Var = (tr4) wy2Var;
                    int i4 = tr4Var.c;
                    if ((i4 & TLObject.FLAG_31) != 0) {
                        tr4Var.c = i4 - TLObject.FLAG_31;
                        obj2 = tr4Var.b;
                        i2 = tr4Var.c;
                        if (i2 != 0) {
                            wzh.b(obj2);
                            w93 w93Var = (w93) this.c;
                            tr4Var.a = this;
                            tr4Var.e = obj;
                            tr4Var.c = 1;
                            obj2 = w93Var.invoke(obj, tr4Var);
                            this = this;
                            break;
                        } else {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                pr4 pr4Var3 = tr4Var.a;
                                wzh.b(obj2);
                                pr4Var = pr4Var3;
                                if (z) {
                                    return obj3;
                                }
                                throw new i1(pr4Var);
                            }
                            obj = tr4Var.e;
                            pr4 pr4Var4 = tr4Var.a;
                            wzh.b(obj2);
                            r9 = pr4Var4;
                        }
                        if (!((Boolean) obj2).booleanValue()) {
                            gr4 gr4Var2 = r9.b;
                            tr4Var.a = r9;
                            tr4Var.e = null;
                            tr4Var.c = 2;
                            pr4Var = r9;
                            break;
                        } else {
                            z = false;
                            pr4Var = r9;
                        }
                        if (z) {
                        }
                    }
                }
                tr4Var = new tr4(this, wy2Var);
                obj2 = tr4Var.b;
                i2 = tr4Var.c;
                if (i2 != 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
                if (z) {
                }
        }
    }

    public pr4(w93 w93Var, gr4 gr4Var) {
        this.c = w93Var;
        this.b = gr4Var;
    }
}
