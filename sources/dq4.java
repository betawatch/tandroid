// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dq4 implements rp4 {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final pnb d;

    public dq4(rp4 rp4Var, oz2 oz2Var) {
        this.b = oz2Var;
        this.c = qqd.b(oz2Var);
        this.d = new pj1(rp4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // rp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, bz2 bz2Var) {
        cq4 cq4Var;
        Object obj2;
        int i;
        byte b = this.a;
        chc chcVar = chc.a;
        xz2 xz2Var = xz2.a;
        pnb pnbVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (bz2Var instanceof cq4) {
                    cq4Var = (cq4) bz2Var;
                    int i2 = cq4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        cq4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = cq4Var.c;
                        i = cq4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = cq4Var.b;
                                    this = cq4Var.a;
                                    i6f.b(obj2);
                                } else if (i != 3) {
                                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            i6f.b(obj2);
                            return chcVar;
                        }
                        i6f.b(obj2);
                        if (!((lf9) obj4).a) {
                            cq4Var.a = this;
                            cq4Var.b = obj;
                            cq4Var.e = 2;
                            obj2 = ((aa3) pnbVar).invoke(obj, cq4Var);
                            break;
                        } else {
                            cq4Var.e = 1;
                            if (((rp4) obj3).c(obj, cq4Var) != xz2Var) {
                                return chcVar;
                            }
                        }
                        return xz2Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return chcVar;
                        }
                        ((lf9) this.b).a = true;
                        rp4 rp4Var = (rp4) this.c;
                        cq4Var.a = null;
                        cq4Var.b = null;
                        cq4Var.e = 3;
                        if (rp4Var.c(obj, cq4Var) != xz2Var) {
                            return chcVar;
                        }
                        return xz2Var;
                    }
                }
                cq4Var = new cq4(this, bz2Var);
                obj2 = cq4Var.c;
                i = cq4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = g4e.a((oz2) obj4, obj, obj3, (pj1) pnbVar, bz2Var);
                return a == xz2Var ? a : chcVar;
        }
    }

    public dq4(lf9 lf9Var, rp4 rp4Var, aa3 aa3Var) {
        this.b = lf9Var;
        this.c = rp4Var;
        this.d = aa3Var;
    }
}
