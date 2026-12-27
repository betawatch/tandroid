// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ov4 implements dv4 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final b0c d;

    public ov4(dv4 dv4Var, c23 c23Var) {
        this.b = c23Var;
        this.c = opf.b(c23Var);
        this.d = new hl1(dv4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // dv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, p13 p13Var) {
        nv4 nv4Var;
        Object obj2;
        int i;
        byte b = this.a;
        rde rdeVar = rde.a;
        l23 l23Var = l23.a;
        b0c b0cVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (p13Var instanceof nv4) {
                    nv4Var = (nv4) p13Var;
                    int i2 = nv4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        nv4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = nv4Var.c;
                        i = nv4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = nv4Var.b;
                                    this = nv4Var.a;
                                    q5h.b(obj2);
                                } else if (i != 3) {
                                    dld.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            q5h.b(obj2);
                            return rdeVar;
                        }
                        q5h.b(obj2);
                        if (!((wp9) obj4).a) {
                            nv4Var.a = this;
                            nv4Var.b = obj;
                            nv4Var.e = 2;
                            obj2 = ((tc3) b0cVar).invoke(obj, nv4Var);
                            break;
                        } else {
                            nv4Var.e = 1;
                            if (((dv4) obj3).c(obj, nv4Var) != l23Var) {
                                return rdeVar;
                            }
                        }
                        return l23Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return rdeVar;
                        }
                        ((wp9) this.b).a = true;
                        dv4 dv4Var = (dv4) this.c;
                        nv4Var.a = null;
                        nv4Var.b = null;
                        nv4Var.e = 3;
                        if (dv4Var.c(obj, nv4Var) != l23Var) {
                            return rdeVar;
                        }
                        return l23Var;
                    }
                }
                nv4Var = new nv4(this, p13Var);
                obj2 = nv4Var.c;
                i = nv4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = n3g.a((c23) obj4, obj, obj3, (hl1) b0cVar, p13Var);
                return a == l23Var ? a : rdeVar;
        }
    }

    public ov4(wp9 wp9Var, dv4 dv4Var, tc3 tc3Var) {
        this.b = wp9Var;
        this.c = dv4Var;
        this.d = tc3Var;
    }
}
