// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class co4 implements pn4 {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final vjb d;

    public co4(pn4 pn4Var, xx2 xx2Var) {
        this.b = xx2Var;
        this.c = smd.b(xx2Var);
        this.d = new ki1(pn4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // pn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, kx2 kx2Var) {
        bo4 bo4Var;
        Object obj2;
        int i;
        byte b = this.a;
        edc edcVar = edc.a;
        gy2 gy2Var = gy2.a;
        vjb vjbVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (kx2Var instanceof bo4) {
                    bo4Var = (bo4) kx2Var;
                    int i2 = bo4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        bo4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = bo4Var.c;
                        i = bo4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = bo4Var.b;
                                    this = bo4Var.a;
                                    e2f.b(obj2);
                                } else if (i != 3) {
                                    llb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            e2f.b(obj2);
                            return edcVar;
                        }
                        e2f.b(obj2);
                        if (!((bc9) obj4).a) {
                            bo4Var.a = this;
                            bo4Var.b = obj;
                            bo4Var.e = 2;
                            obj2 = ((i83) vjbVar).invoke(obj, bo4Var);
                            break;
                        } else {
                            bo4Var.e = 1;
                            if (((pn4) obj3).c(obj, bo4Var) != gy2Var) {
                                return edcVar;
                            }
                        }
                        return gy2Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return edcVar;
                        }
                        ((bc9) this.b).a = true;
                        pn4 pn4Var = (pn4) this.c;
                        bo4Var.a = null;
                        bo4Var.b = null;
                        bo4Var.e = 3;
                        if (pn4Var.c(obj, bo4Var) != gy2Var) {
                            return edcVar;
                        }
                        return gy2Var;
                    }
                }
                bo4Var = new bo4(this, kx2Var);
                obj2 = bo4Var.c;
                i = bo4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = d0e.a((xx2) obj4, obj, obj3, (ki1) vjbVar, kx2Var);
                return a == gy2Var ? a : edcVar;
        }
    }

    public co4(bc9 bc9Var, pn4 pn4Var, i83 i83Var) {
        this.b = bc9Var;
        this.c = pn4Var;
        this.d = i83Var;
    }
}
