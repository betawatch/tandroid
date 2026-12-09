// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jq4 implements xp4 {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;
    public final lob d;

    public jq4(xp4 xp4Var, tz2 tz2Var) {
        this.b = tz2Var;
        this.c = jrd.b(tz2Var);
        this.d = new tj1(xp4Var, null, (byte) 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r13 != r2) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    @Override // xp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, gz2 gz2Var) {
        iq4 iq4Var;
        Object obj2;
        int i;
        byte b = this.a;
        whc whcVar = whc.a;
        c03 c03Var = c03.a;
        lob lobVar = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                if (gz2Var instanceof iq4) {
                    iq4Var = (iq4) gz2Var;
                    int i2 = iq4Var.e;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        iq4Var.e = i2 - TLObject.FLAG_31;
                        obj2 = iq4Var.c;
                        i = iq4Var.e;
                        if (i == 0) {
                            if (i != 1) {
                                if (i == 2) {
                                    obj = iq4Var.b;
                                    this = iq4Var.a;
                                    f7f.b(obj2);
                                } else if (i != 3) {
                                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            f7f.b(obj2);
                            return whcVar;
                        }
                        f7f.b(obj2);
                        if (!((pg9) obj4).a) {
                            iq4Var.a = this;
                            iq4Var.b = obj;
                            iq4Var.e = 2;
                            obj2 = ((fa3) lobVar).invoke(obj, iq4Var);
                            break;
                        } else {
                            iq4Var.e = 1;
                            if (((xp4) obj3).c(obj, iq4Var) != c03Var) {
                                return whcVar;
                            }
                        }
                        return c03Var;
                        if (!((Boolean) obj2).booleanValue()) {
                            return whcVar;
                        }
                        ((pg9) this.b).a = true;
                        xp4 xp4Var = (xp4) this.c;
                        iq4Var.a = null;
                        iq4Var.b = null;
                        iq4Var.e = 3;
                        if (xp4Var.c(obj, iq4Var) != c03Var) {
                            return whcVar;
                        }
                        return c03Var;
                    }
                }
                iq4Var = new iq4(this, gz2Var);
                obj2 = iq4Var.c;
                i = iq4Var.e;
                if (i == 0) {
                }
                if (!((Boolean) obj2).booleanValue()) {
                }
            default:
                Object a = z4e.a((tz2) obj4, obj, obj3, (tj1) lobVar, gz2Var);
                return a == c03Var ? a : whcVar;
        }
    }

    public jq4(pg9 pg9Var, xp4 xp4Var, fa3 fa3Var) {
        this.b = pg9Var;
        this.c = xp4Var;
        this.d = fa3Var;
    }
}
