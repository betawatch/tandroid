// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bo4 implements qn4 {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final yib d;

    public bo4(qn4 qn4Var, sy2 sy2Var) {
        this.b = sy2Var;
        this.c = lld.b(sy2Var);
        this.d = new ij1(qn4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // qn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, fy2 fy2Var) {
        ao4 ao4Var;
        Object obj2;
        int i;
        byte b = this.a;
        icc iccVar = icc.a;
        bz2 bz2Var = bz2.a;
        yib yibVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (fy2Var instanceof ao4) {
                    ao4Var = (ao4) fy2Var;
                    int i2 = ao4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        ao4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = ao4Var.c;
                        i = ao4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = ao4Var.b;
                                    this = ao4Var.a;
                                    w0f.b(obj2);
                                } else if (i != 3) {
                                    okb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            w0f.b(obj2);
                            return iccVar;
                        }
                        w0f.b(obj2);
                        if (!((eb9) obj4).a) {
                            ao4Var.a = this;
                            ao4Var.b = obj;
                            ao4Var.e = 2;
                            obj2 = ((e93) yibVar).invoke(obj, ao4Var);
                            break;
                        } else {
                            ao4Var.e = 1;
                            if (((qn4) obj3).c(obj, ao4Var) != bz2Var) {
                                return iccVar;
                            }
                        }
                        return bz2Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return iccVar;
                        }
                        ((eb9) this.b).a = true;
                        qn4 qn4Var = (qn4) this.c;
                        ao4Var.a = null;
                        ao4Var.b = null;
                        ao4Var.e = 3;
                        if (qn4Var.c(obj, ao4Var) != bz2Var) {
                            return iccVar;
                        }
                        return bz2Var;
                    }
                }
                ao4Var = new ao4(this, fy2Var);
                obj2 = ao4Var.c;
                i = ao4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = wyd.a((sy2) obj4, obj, obj3, (ij1) yibVar, fy2Var);
                return a == bz2Var ? a : iccVar;
        }
    }

    public bo4(eb9 eb9Var, qn4 qn4Var, e93 e93Var) {
        this.b = eb9Var;
        this.c = qn4Var;
        this.d = e93Var;
    }
}
