// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qu4 implements eu4 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final gyb d;

    public qu4(eu4 eu4Var, i13 i13Var) {
        this.b = i13Var;
        this.c = r3e.b(i13Var);
        this.d = new ok1(eu4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // eu4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, v03 v03Var) {
        pu4 pu4Var;
        Object obj2;
        int i;
        byte b = this.a;
        fsc fscVar = fsc.a;
        r13 r13Var = r13.a;
        gyb gybVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (v03Var instanceof pu4) {
                    pu4Var = (pu4) v03Var;
                    int i2 = pu4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        pu4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = pu4Var.c;
                        i = pu4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = pu4Var.b;
                                    this = pu4Var.a;
                                    wjf.b(obj2);
                                } else if (i != 3) {
                                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            wjf.b(obj2);
                            return fscVar;
                        }
                        wjf.b(obj2);
                        if (!((jo9) obj4).a) {
                            pu4Var.a = this;
                            pu4Var.b = obj;
                            pu4Var.e = 2;
                            obj2 = ((xb3) gybVar).invoke(obj, pu4Var);
                            break;
                        } else {
                            pu4Var.e = 1;
                            if (((eu4) obj3).c(obj, pu4Var) != r13Var) {
                                return fscVar;
                            }
                        }
                        return r13Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return fscVar;
                        }
                        ((jo9) this.b).a = true;
                        eu4 eu4Var = (eu4) this.c;
                        pu4Var.a = null;
                        pu4Var.b = null;
                        pu4Var.e = 3;
                        if (eu4Var.c(obj, pu4Var) != r13Var) {
                            return fscVar;
                        }
                        return r13Var;
                    }
                }
                pu4Var = new pu4(this, v03Var);
                obj2 = pu4Var.c;
                i = pu4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = qhe.a((i13) obj4, obj, obj3, (ok1) gybVar, v03Var);
                return a == r13Var ? a : fscVar;
        }
    }

    public qu4(jo9 jo9Var, eu4 eu4Var, xb3 xb3Var) {
        this.b = jo9Var;
        this.c = eu4Var;
        this.d = xb3Var;
    }
}
