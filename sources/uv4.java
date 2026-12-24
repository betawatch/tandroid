// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class uv4 implements jv4 {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final i0c d;

    public uv4(jv4 jv4Var, k23 k23Var) {
        this.b = k23Var;
        this.c = g6e.b(k23Var);
        this.d = new nl1(jv4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // jv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, x13 x13Var) {
        tv4 tv4Var;
        Object obj2;
        int i;
        byte b = this.a;
        nuc nucVar = nuc.a;
        t23 t23Var = t23.a;
        i0c i0cVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (x13Var instanceof tv4) {
                    tv4Var = (tv4) x13Var;
                    int i2 = tv4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        tv4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = tv4Var.c;
                        i = tv4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = tv4Var.b;
                                    this = tv4Var.a;
                                    jmf.b(obj2);
                                } else if (i != 3) {
                                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            jmf.b(obj2);
                            return nucVar;
                        }
                        jmf.b(obj2);
                        if (!((cq9) obj4).a) {
                            tv4Var.a = this;
                            tv4Var.b = obj;
                            tv4Var.e = 2;
                            obj2 = ((bd3) i0cVar).invoke(obj, tv4Var);
                            break;
                        } else {
                            tv4Var.e = 1;
                            if (((jv4) obj3).c(obj, tv4Var) != t23Var) {
                                return nucVar;
                            }
                        }
                        return t23Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return nucVar;
                        }
                        ((cq9) this.b).a = true;
                        jv4 jv4Var = (jv4) this.c;
                        tv4Var.a = null;
                        tv4Var.b = null;
                        tv4Var.e = 3;
                        if (jv4Var.c(obj, tv4Var) != t23Var) {
                            return nucVar;
                        }
                        return t23Var;
                    }
                }
                tv4Var = new tv4(this, x13Var);
                obj2 = tv4Var.c;
                i = tv4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = gke.a((k23) obj4, obj, obj3, (nl1) i0cVar, x13Var);
                return a == t23Var ? a : nucVar;
        }
    }

    public uv4(cq9 cq9Var, jv4 jv4Var, bd3 bd3Var) {
        this.b = cq9Var;
        this.c = jv4Var;
        this.d = bd3Var;
    }
}
