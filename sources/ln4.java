// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ln4 implements an4 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final sdb d;

    public ln4(an4 an4Var, uw2 uw2Var) {
        this.b = uw2Var;
        this.c = arg.b(uw2Var);
        this.d = new zi1(an4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // an4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, iw2 iw2Var) {
        kn4 kn4Var;
        Object obj2;
        int i;
        byte b = this.a;
        egf egfVar = egf.a;
        dx2 dx2Var = dx2.a;
        sdb sdbVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (iw2Var instanceof kn4) {
                    kn4Var = (kn4) iw2Var;
                    int i2 = kn4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        kn4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = kn4Var.c;
                        i = kn4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = kn4Var.b;
                                    this = kn4Var.a;
                                    d8i.b(obj2);
                                } else if (i != 3) {
                                    fce.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            d8i.b(obj2);
                            return egfVar;
                        }
                        d8i.b(obj2);
                        if (!((g99) obj4).a) {
                            kn4Var.a = this;
                            kn4Var.b = obj;
                            kn4Var.e = 2;
                            obj2 = ((e73) sdbVar).invoke(obj, kn4Var);
                            break;
                        } else {
                            kn4Var.e = 1;
                            if (((an4) obj3).c(obj, kn4Var) != dx2Var) {
                                return egfVar;
                            }
                        }
                        return dx2Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return egfVar;
                        }
                        ((g99) this.b).a = true;
                        an4 an4Var = (an4) this.c;
                        kn4Var.a = null;
                        kn4Var.b = null;
                        kn4Var.e = 3;
                        if (an4Var.c(obj, kn4Var) != dx2Var) {
                            return egfVar;
                        }
                        return dx2Var;
                    }
                }
                kn4Var = new kn4(this, iw2Var);
                obj2 = kn4Var.c;
                i = kn4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = vch.a((uw2) obj4, obj, obj3, (zi1) sdbVar, iw2Var);
                return a == dx2Var ? a : egfVar;
        }
    }

    public ln4(g99 g99Var, an4 an4Var, e73 e73Var) {
        this.b = g99Var;
        this.c = an4Var;
        this.d = e73Var;
    }
}
