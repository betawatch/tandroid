// default package

import java.io.Serializable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ka3 extends ulb implements nu4 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final /* synthetic */ oa3 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka3(zd9 zd9Var, oa3 oa3Var, xd9 xd9Var, xy2 xy2Var) {
        super(1, xy2Var);
        this.e = zd9Var;
        this.c = oa3Var;
        this.f = xd9Var;
    }

    @Override // og0
    public final xy2 create(xy2 xy2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        oa3 oa3Var = this.c;
        switch (b) {
            case 0:
                return new ka3((zd9) obj2, oa3Var, (xd9) obj, xy2Var);
            default:
                return new ka3(oa3Var, (kz2) obj2, (bv4) obj, xy2Var);
        }
    }

    @Override // nu4
    public final Object invoke(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        xy2 xy2Var = (xy2) obj;
        switch (b) {
        }
        return ((ka3) create(xy2Var)).invokeSuspend(gfcVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zd9 zd9Var;
        xd9 xd9Var;
        k83 k83Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        tz2 tz2Var = tz2.a;
        oa3 oa3Var = this.c;
        switch (b) {
            case 0:
                xd9 xd9Var2 = (xd9) obj3;
                zd9 zd9Var2 = (zd9) obj4;
                byte b2 = this.b;
                try {
                } catch (xz2 unused) {
                    Object obj5 = zd9Var2.a;
                    this.d = xd9Var2;
                    this.b = (byte) 3;
                    obj = oa3Var.i(obj5, true, this);
                    if (obj == tz2Var) {
                        return tz2Var;
                    }
                }
                if (b2 == 0) {
                    j4f.b(obj);
                    this.d = zd9Var2;
                    this.b = (byte) 1;
                    obj = ((yf4) oa3Var.j.getValue()).a(new x93(3, (xy2) null), this);
                    if (obj == tz2Var) {
                        return tz2Var;
                    }
                    zd9Var = zd9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            xd9Var = (xd9) ((Serializable) this.d);
                            j4f.b(obj);
                            xd9Var.a = ((Number) obj).intValue();
                            return gfc.a;
                        }
                        if (b2 != 3) {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        xd9Var2 = (xd9) ((Serializable) this.d);
                        j4f.b(obj);
                        xd9Var2.a = ((Number) obj).intValue();
                        return gfc.a;
                    }
                    zd9Var = (zd9) ((Serializable) this.d);
                    j4f.b(obj);
                }
                zd9Var.a = obj;
                jv5 c = oa3Var.c();
                this.d = xd9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == tz2Var) {
                    return tz2Var;
                }
                xd9Var = xd9Var2;
                xd9Var.a = ((Number) obj).intValue();
                return gfc.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    j4f.b(obj);
                    this.b = (byte) 1;
                    obj = oa3Var.h(true, this);
                    if (obj == tz2Var) {
                        return tz2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                knb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            j4f.b(obj);
                            return obj6;
                        }
                        k83Var = (k83) this.d;
                        j4f.b(obj);
                        obj2 = k83Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == k83Var.c) {
                            knb.g("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!qv5.a(k83Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (oa3Var.i(obj, true, this) == tz2Var) {
                                return tz2Var;
                            }
                        }
                        return obj;
                    }
                    j4f.b(obj);
                }
                k83Var = (k83) obj;
                kj1 kj1Var = new kj1((bv4) obj3, k83Var, null, (byte) 4);
                this.d = k83Var;
                this.b = (byte) 2;
                obj = j1e.c((kz2) obj4, kj1Var, this);
                if (obj == tz2Var) {
                    return tz2Var;
                }
                obj2 = k83Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == k83Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka3(oa3 oa3Var, kz2 kz2Var, bv4 bv4Var, xy2 xy2Var) {
        super(1, xy2Var);
        this.c = oa3Var;
        this.e = kz2Var;
        this.f = bv4Var;
    }
}
