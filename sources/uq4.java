// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class uq4 implements iq4 {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final spb d;

    public uq4(iq4 iq4Var, d03 d03Var) {
        this.b = d03Var;
        this.c = usd.b(d03Var);
        this.d = new uj1(iq4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // iq4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, qz2 qz2Var) {
        tq4 tq4Var;
        Object obj2;
        int i;
        byte b = this.a;
        fjc fjcVar = fjc.a;
        m03 m03Var = m03.a;
        spb spbVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (qz2Var instanceof tq4) {
                    tq4Var = (tq4) qz2Var;
                    int i2 = tq4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        tq4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = tq4Var.c;
                        i = tq4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = tq4Var.b;
                                    this = tq4Var.a;
                                    q8f.b(obj2);
                                } else if (i != 3) {
                                    irb.b("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            q8f.b(obj2);
                            return fjcVar;
                        }
                        q8f.b(obj2);
                        if (!((ih9) obj4).a) {
                            tq4Var.a = this;
                            tq4Var.b = obj;
                            tq4Var.e = 2;
                            obj2 = ((ra3) spbVar).invoke(obj, tq4Var);
                            break;
                        } else {
                            tq4Var.e = 1;
                            if (((iq4) obj3).c(obj, tq4Var) != m03Var) {
                                return fjcVar;
                            }
                        }
                        return m03Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return fjcVar;
                        }
                        ((ih9) this.b).a = true;
                        iq4 iq4Var = (iq4) this.c;
                        tq4Var.a = null;
                        tq4Var.b = null;
                        tq4Var.e = 3;
                        if (iq4Var.c(obj, tq4Var) != m03Var) {
                            return fjcVar;
                        }
                        return m03Var;
                    }
                }
                tq4Var = new tq4(this, qz2Var);
                obj2 = tq4Var.c;
                i = tq4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = k6e.a((d03) obj4, obj, obj3, (uj1) spbVar, qz2Var);
                return a == m03Var ? a : fjcVar;
        }
    }

    public uq4(ih9 ih9Var, iq4 iq4Var, ra3 ra3Var) {
        this.b = ih9Var;
        this.c = iq4Var;
        this.d = ra3Var;
    }
}
