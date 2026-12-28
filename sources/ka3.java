// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ka3 extends dob implements ww4 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final /* synthetic */ oa3 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka3(ug9 ug9Var, oa3 oa3Var, sg9 sg9Var, uy2 uy2Var) {
        super(1, uy2Var);
        this.e = ug9Var;
        this.c = oa3Var;
        this.f = sg9Var;
    }

    @Override // oh0
    public final uy2 create(uy2 uy2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        oa3 oa3Var = this.c;
        switch (b) {
            case 0:
                return new ka3((ug9) obj2, oa3Var, (sg9) obj, uy2Var);
            default:
                return new ka3(oa3Var, (hz2) obj2, (kx4) obj, uy2Var);
        }
    }

    @Override // ww4
    public final Object invoke(Object obj) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        uy2 uy2Var = (uy2) obj;
        switch (b) {
        }
        return ((ka3) create(uy2Var)).invokeSuspend(j4fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ug9 ug9Var;
        sg9 sg9Var;
        k83 k83Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        qz2 qz2Var = qz2.a;
        oa3 oa3Var = this.c;
        uy2 uy2Var = null;
        switch (b) {
            case 0:
                sg9 sg9Var2 = (sg9) obj3;
                ug9 ug9Var2 = (ug9) obj4;
                byte b2 = this.b;
                try {
                } catch (uz2 unused) {
                    Object obj5 = ug9Var2.a;
                    this.d = sg9Var2;
                    this.b = (byte) 3;
                    obj = oa3Var.i(obj5, true, this);
                    if (obj == qz2Var) {
                        return qz2Var;
                    }
                }
                if (b2 == 0) {
                    gwh.b(obj);
                    this.d = ug9Var2;
                    this.b = (byte) 1;
                    obj = ((yh4) oa3Var.j.getValue()).a(new x93(3, (uy2) null), this);
                    if (obj == qz2Var) {
                        return qz2Var;
                    }
                    ug9Var = ug9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            sg9Var = (sg9) ((Serializable) this.d);
                            gwh.b(obj);
                            sg9Var.a = ((Number) obj).intValue();
                            return j4f.a;
                        }
                        if (b2 != 3) {
                            vce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        sg9Var2 = (sg9) ((Serializable) this.d);
                        gwh.b(obj);
                        sg9Var2.a = ((Number) obj).intValue();
                        return j4f.a;
                    }
                    ug9Var = (ug9) ((Serializable) this.d);
                    gwh.b(obj);
                }
                ug9Var.a = obj;
                ny5 c = oa3Var.c();
                this.d = sg9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == qz2Var) {
                    return qz2Var;
                }
                sg9Var = sg9Var2;
                sg9Var.a = ((Number) obj).intValue();
                return j4f.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    gwh.b(obj);
                    this.b = (byte) 1;
                    obj = oa3Var.h(true, this);
                    if (obj == qz2Var) {
                        return qz2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                vce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            gwh.b(obj);
                            return obj6;
                        }
                        k83Var = (k83) this.d;
                        gwh.b(obj);
                        obj2 = k83Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == k83Var.c) {
                            vce.b("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!uy5.a(k83Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (oa3Var.i(obj, true, this) == qz2Var) {
                                return qz2Var;
                            }
                        }
                        return obj;
                    }
                    gwh.b(obj);
                }
                k83Var = (k83) obj;
                wj1 wj1Var = new wj1((kx4) obj3, k83Var, uy2Var, (byte) 4);
                this.d = k83Var;
                this.b = (byte) 2;
                obj = atg.c((hz2) obj4, wj1Var, this);
                if (obj == qz2Var) {
                    return qz2Var;
                }
                obj2 = k83Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == k83Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka3(oa3 oa3Var, hz2 hz2Var, kx4 kx4Var, uy2 uy2Var) {
        super(1, uy2Var);
        this.c = oa3Var;
        this.e = hz2Var;
        this.f = kx4Var;
    }
}
