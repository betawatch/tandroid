// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hq4 implements vp4 {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final hob d;

    public hq4(vp4 vp4Var, qz2 qz2Var) {
        this.b = qz2Var;
        this.c = crd.b(qz2Var);
        this.d = new rj1(vp4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // vp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, dz2 dz2Var) {
        gq4 gq4Var;
        Object obj2;
        int i;
        byte b = this.a;
        mhc mhcVar = mhc.a;
        zz2 zz2Var = zz2.a;
        hob hobVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (dz2Var instanceof gq4) {
                    gq4Var = (gq4) dz2Var;
                    int i2 = gq4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        gq4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = gq4Var.c;
                        i = gq4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = gq4Var.b;
                                    this = gq4Var.a;
                                    w6f.b(obj2);
                                } else if (i != 3) {
                                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            w6f.b(obj2);
                            return mhcVar;
                        }
                        w6f.b(obj2);
                        if (!((gg9) obj4).a) {
                            gq4Var.a = this;
                            gq4Var.b = obj;
                            gq4Var.e = 2;
                            obj2 = ((da3) hobVar).invoke(obj, gq4Var);
                            break;
                        } else {
                            gq4Var.e = 1;
                            if (((vp4) obj3).c(obj, gq4Var) != zz2Var) {
                                return mhcVar;
                            }
                        }
                        return zz2Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return mhcVar;
                        }
                        ((gg9) this.b).a = true;
                        vp4 vp4Var = (vp4) this.c;
                        gq4Var.a = null;
                        gq4Var.b = null;
                        gq4Var.e = 3;
                        if (vp4Var.c(obj, gq4Var) != zz2Var) {
                            return mhcVar;
                        }
                        return zz2Var;
                    }
                }
                gq4Var = new gq4(this, dz2Var);
                obj2 = gq4Var.c;
                i = gq4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = s4e.a((qz2) obj4, obj, obj3, (rj1) hobVar, dz2Var);
                return a == zz2Var ? a : mhcVar;
        }
    }

    public hq4(gg9 gg9Var, vp4 vp4Var, da3 da3Var) {
        this.b = gg9Var;
        this.c = vp4Var;
        this.d = da3Var;
    }
}
