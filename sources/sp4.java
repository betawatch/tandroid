// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class sp4 implements hp4 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final ulb d;

    public sp4(hp4 hp4Var, kz2 kz2Var) {
        this.b = kz2Var;
        this.c = wod.b(kz2Var);
        this.d = new kj1(hp4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // hp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, xy2 xy2Var) {
        rp4 rp4Var;
        Object obj2;
        int i;
        byte b = this.a;
        gfc gfcVar = gfc.a;
        tz2 tz2Var = tz2.a;
        ulb ulbVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (xy2Var instanceof rp4) {
                    rp4Var = (rp4) xy2Var;
                    int i2 = rp4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        rp4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = rp4Var.c;
                        i = rp4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = rp4Var.b;
                                    this = rp4Var.a;
                                    j4f.b(obj2);
                                } else if (i != 3) {
                                    knb.g("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            j4f.b(obj2);
                            return gfcVar;
                        }
                        j4f.b(obj2);
                        if (!((wd9) obj4).a) {
                            rp4Var.a = this;
                            rp4Var.b = obj;
                            rp4Var.e = 2;
                            obj2 = ((w93) ulbVar).invoke(obj, rp4Var);
                            break;
                        } else {
                            rp4Var.e = 1;
                            if (((hp4) obj3).c(obj, rp4Var) != tz2Var) {
                                return gfcVar;
                            }
                        }
                        return tz2Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return gfcVar;
                        }
                        ((wd9) this.b).a = true;
                        hp4 hp4Var = (hp4) this.c;
                        rp4Var.a = null;
                        rp4Var.b = null;
                        rp4Var.e = 3;
                        if (hp4Var.c(obj, rp4Var) != tz2Var) {
                            return gfcVar;
                        }
                        return tz2Var;
                    }
                }
                rp4Var = new rp4(this, xy2Var);
                obj2 = rp4Var.c;
                i = rp4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = l2e.a((kz2) obj4, obj, obj3, (kj1) ulbVar, xy2Var);
                return a == tz2Var ? a : gfcVar;
        }
    }

    public sp4(wd9 wd9Var, hp4 hp4Var, w93 w93Var) {
        this.b = wd9Var;
        this.c = hp4Var;
        this.d = w93Var;
    }
}
