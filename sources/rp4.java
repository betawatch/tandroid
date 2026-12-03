// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class rp4 implements gp4 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final ulb d;

    public rp4(gp4 gp4Var, jz2 jz2Var) {
        this.b = jz2Var;
        this.c = xod.b(jz2Var);
        this.d = new jj1(gp4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // gp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, wy2 wy2Var) {
        qp4 qp4Var;
        Object obj2;
        int i;
        byte b = this.a;
        gfc gfcVar = gfc.a;
        sz2 sz2Var = sz2.a;
        ulb ulbVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (wy2Var instanceof qp4) {
                    qp4Var = (qp4) wy2Var;
                    int i2 = qp4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        qp4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = qp4Var.c;
                        i = qp4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = qp4Var.b;
                                    this = qp4Var.a;
                                    k4f.b(obj2);
                                } else if (i != 3) {
                                    knb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            k4f.b(obj2);
                            return gfcVar;
                        }
                        k4f.b(obj2);
                        if (!((wd9) obj4).a) {
                            qp4Var.a = this;
                            qp4Var.b = obj;
                            qp4Var.e = 2;
                            obj2 = ((v93) ulbVar).invoke(obj, qp4Var);
                            break;
                        } else {
                            qp4Var.e = 1;
                            if (((gp4) obj3).c(obj, qp4Var) != sz2Var) {
                                return gfcVar;
                            }
                        }
                        return sz2Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return gfcVar;
                        }
                        ((wd9) this.b).a = true;
                        gp4 gp4Var = (gp4) this.c;
                        qp4Var.a = null;
                        qp4Var.b = null;
                        qp4Var.e = 3;
                        if (gp4Var.c(obj, qp4Var) != sz2Var) {
                            return gfcVar;
                        }
                        return sz2Var;
                    }
                }
                qp4Var = new qp4(this, wy2Var);
                obj2 = qp4Var.c;
                i = qp4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = m2e.a((jz2) obj4, obj, obj3, (jj1) ulbVar, wy2Var);
                return a == sz2Var ? a : gfcVar;
        }
    }

    public rp4(wd9 wd9Var, gp4 gp4Var, v93 v93Var) {
        this.b = wd9Var;
        this.c = gp4Var;
        this.d = v93Var;
    }
}
