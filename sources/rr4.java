// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rr4 implements gr4 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final lqb d;

    public rr4(gr4 gr4Var, jz2 jz2Var) {
        this.b = jz2Var;
        this.c = ojg.b(jz2Var);
        this.d = new xj1(gr4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // gr4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, wy2 wy2Var) {
        qr4 qr4Var;
        Object obj2;
        int i;
        byte b = this.a;
        a8f a8fVar = a8f.a;
        sz2 sz2Var = sz2.a;
        lqb lqbVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (wy2Var instanceof qr4) {
                    qr4Var = (qr4) wy2Var;
                    int i2 = qr4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        qr4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = qr4Var.c;
                        i = qr4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = qr4Var.b;
                                    this = qr4Var.a;
                                    wzh.b(obj2);
                                } else if (i != 3) {
                                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            wzh.b(obj2);
                            return a8fVar;
                        }
                        wzh.b(obj2);
                        if (!((ji9) obj4).a) {
                            qr4Var.a = this;
                            qr4Var.b = obj;
                            qr4Var.e = 2;
                            obj2 = ((x93) lqbVar).invoke(obj, qr4Var);
                            break;
                        } else {
                            qr4Var.e = 1;
                            if (((gr4) obj3).c(obj, qr4Var) != sz2Var) {
                                return a8fVar;
                            }
                        }
                        return sz2Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return a8fVar;
                        }
                        ((ji9) this.b).a = true;
                        gr4 gr4Var = (gr4) this.c;
                        qr4Var.a = null;
                        qr4Var.b = null;
                        qr4Var.e = 3;
                        if (gr4Var.c(obj, qr4Var) != sz2Var) {
                            return a8fVar;
                        }
                        return sz2Var;
                    }
                }
                qr4Var = new qr4(this, wy2Var);
                obj2 = qr4Var.c;
                i = qr4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = gyg.a((jz2) obj4, obj, obj3, (xj1) lqbVar, wy2Var);
                return a == sz2Var ? a : a8fVar;
        }
    }

    public rr4(ji9 ji9Var, gr4 gr4Var, x93 x93Var) {
        this.b = ji9Var;
        this.c = gr4Var;
        this.d = x93Var;
    }
}
