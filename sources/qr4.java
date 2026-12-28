// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qr4 implements fr4 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final dob d;

    public qr4(fr4 fr4Var, hz2 hz2Var) {
        this.b = hz2Var;
        this.c = wfg.b(hz2Var);
        this.d = new wj1(fr4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // fr4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, uy2 uy2Var) {
        pr4 pr4Var;
        Object obj2;
        int i;
        byte b = this.a;
        j4f j4fVar = j4f.a;
        qz2 qz2Var = qz2.a;
        dob dobVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (uy2Var instanceof pr4) {
                    pr4Var = (pr4) uy2Var;
                    int i2 = pr4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        pr4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = pr4Var.c;
                        i = pr4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = pr4Var.b;
                                    this = pr4Var.a;
                                    gwh.b(obj2);
                                } else if (i != 3) {
                                    vce.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            gwh.b(obj2);
                            return j4fVar;
                        }
                        gwh.b(obj2);
                        if (!((rg9) obj4).a) {
                            pr4Var.a = this;
                            pr4Var.b = obj;
                            pr4Var.e = 2;
                            obj2 = ((w93) dobVar).invoke(obj, pr4Var);
                            break;
                        } else {
                            pr4Var.e = 1;
                            if (((fr4) obj3).c(obj, pr4Var) != qz2Var) {
                                return j4fVar;
                            }
                        }
                        return qz2Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return j4fVar;
                        }
                        ((rg9) this.b).a = true;
                        fr4 fr4Var = (fr4) this.c;
                        pr4Var.a = null;
                        pr4Var.b = null;
                        pr4Var.e = 3;
                        if (fr4Var.c(obj, pr4Var) != qz2Var) {
                            return j4fVar;
                        }
                        return qz2Var;
                    }
                }
                pr4Var = new pr4(this, uy2Var);
                obj2 = pr4Var.c;
                i = pr4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = dvg.a((hz2) obj4, obj, obj3, (wj1) dobVar, uy2Var);
                return a == qz2Var ? a : j4fVar;
        }
    }

    public qr4(rg9 rg9Var, fr4 fr4Var, w93 w93Var) {
        this.b = rg9Var;
        this.c = fr4Var;
        this.d = w93Var;
    }
}
