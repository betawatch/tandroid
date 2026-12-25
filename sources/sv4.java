// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sv4 implements hv4 {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final bzb d;

    public sv4(hv4 hv4Var, i23 i23Var) {
        this.b = i23Var;
        this.c = y4e.b(i23Var);
        this.d = new ll1(hv4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // hv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, v13 v13Var) {
        rv4 rv4Var;
        Object obj2;
        int i;
        byte b = this.a;
        etc etcVar = etc.a;
        r23 r23Var = r23.a;
        bzb bzbVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (v13Var instanceof rv4) {
                    rv4Var = (rv4) v13Var;
                    int i2 = rv4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        rv4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = rv4Var.c;
                        i = rv4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = rv4Var.b;
                                    this = rv4Var.a;
                                    blf.b(obj2);
                                } else if (i != 3) {
                                    qac.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            blf.b(obj2);
                            return etcVar;
                        }
                        blf.b(obj2);
                        if (!((cp9) obj4).a) {
                            rv4Var.a = this;
                            rv4Var.b = obj;
                            rv4Var.e = 2;
                            obj2 = ((zc3) bzbVar).invoke(obj, rv4Var);
                            break;
                        } else {
                            rv4Var.e = 1;
                            if (((hv4) obj3).c(obj, rv4Var) != r23Var) {
                                return etcVar;
                            }
                        }
                        return r23Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return etcVar;
                        }
                        ((cp9) this.b).a = true;
                        hv4 hv4Var = (hv4) this.c;
                        rv4Var.a = null;
                        rv4Var.b = null;
                        rv4Var.e = 3;
                        if (hv4Var.c(obj, rv4Var) != r23Var) {
                            return etcVar;
                        }
                        return r23Var;
                    }
                }
                rv4Var = new rv4(this, v13Var);
                obj2 = rv4Var.c;
                i = rv4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = yie.a((i23) obj4, obj, obj3, (ll1) bzbVar, v13Var);
                return a == r23Var ? a : etcVar;
        }
    }

    public sv4(cp9 cp9Var, hv4 hv4Var, zc3 zc3Var) {
        this.b = cp9Var;
        this.c = hv4Var;
        this.d = zc3Var;
    }
}
