// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class aq4 implements pp4 {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final hnb d;

    public aq4(pp4 pp4Var, jz2 jz2Var) {
        this.b = jz2Var;
        this.c = mqd.b(jz2Var);
        this.d = new jj1(pp4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // pp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, wy2 wy2Var) {
        zp4 zp4Var;
        Object obj2;
        int i;
        byte b = this.a;
        vgc vgcVar = vgc.a;
        sz2 sz2Var = sz2.a;
        hnb hnbVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (wy2Var instanceof zp4) {
                    zp4Var = (zp4) wy2Var;
                    int i2 = zp4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        zp4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = zp4Var.c;
                        i = zp4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = zp4Var.b;
                                    this = zp4Var.a;
                                    e6f.b(obj2);
                                } else if (i != 3) {
                                    xob.c("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            e6f.b(obj2);
                            return vgcVar;
                        }
                        e6f.b(obj2);
                        if (!((bf9) obj4).a) {
                            zp4Var.a = this;
                            zp4Var.b = obj;
                            zp4Var.e = 2;
                            obj2 = ((v93) hnbVar).invoke(obj, zp4Var);
                            break;
                        } else {
                            zp4Var.e = 1;
                            if (((pp4) obj3).c(obj, zp4Var) != sz2Var) {
                                return vgcVar;
                            }
                        }
                        return sz2Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return vgcVar;
                        }
                        ((bf9) this.b).a = true;
                        pp4 pp4Var = (pp4) this.c;
                        zp4Var.a = null;
                        zp4Var.b = null;
                        zp4Var.e = 3;
                        if (pp4Var.c(obj, zp4Var) != sz2Var) {
                            return vgcVar;
                        }
                        return sz2Var;
                    }
                }
                zp4Var = new zp4(this, wy2Var);
                obj2 = zp4Var.c;
                i = zp4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = b4e.a((jz2) obj4, obj, obj3, (jj1) hnbVar, wy2Var);
                return a == sz2Var ? a : vgcVar;
        }
    }

    public aq4(bf9 bf9Var, pp4 pp4Var, v93 v93Var) {
        this.b = bf9Var;
        this.c = pp4Var;
        this.d = v93Var;
    }
}
