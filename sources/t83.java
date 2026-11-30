// default package

import java.io.Serializable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class t83 extends oib implements rs4 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final /* synthetic */ x83 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t83(xa9 xa9Var, x83 x83Var, va9 va9Var, ix2 ix2Var) {
        super(1, ix2Var);
        this.e = xa9Var;
        this.c = x83Var;
        this.f = va9Var;
    }

    @Override // qf0
    public final ix2 create(ix2 ix2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        x83 x83Var = this.c;
        switch (b) {
            case 0:
                return new t83((xa9) obj2, x83Var, (va9) obj, ix2Var);
            default:
                return new t83(x83Var, (vx2) obj2, (ft4) obj, ix2Var);
        }
    }

    @Override // rs4
    public final Object invoke(Object obj) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        ix2 ix2Var = (ix2) obj;
        switch (b) {
        }
        return ((t83) create(ix2Var)).invokeSuspend(xbcVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        xa9 xa9Var;
        va9 va9Var;
        t63 t63Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        ey2 ey2Var = ey2.a;
        x83 x83Var = this.c;
        switch (b) {
            case 0:
                va9 va9Var2 = (va9) obj3;
                xa9 xa9Var2 = (xa9) obj4;
                byte b2 = this.b;
                try {
                } catch (iy2 unused) {
                    Object obj5 = xa9Var2.a;
                    this.d = va9Var2;
                    this.b = (byte) 3;
                    obj = x83Var.i(obj5, true, this);
                    if (obj == ey2Var) {
                        return ey2Var;
                    }
                }
                if (b2 == 0) {
                    k0f.b(obj);
                    this.d = xa9Var2;
                    this.b = (byte) 1;
                    obj = ((ae4) x83Var.j.getValue()).a(new g83(3, (ix2) null), this);
                    if (obj == ey2Var) {
                        return ey2Var;
                    }
                    xa9Var = xa9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            va9Var = (va9) ((Serializable) this.d);
                            k0f.b(obj);
                            va9Var.a = ((Number) obj).intValue();
                            return xbc.a;
                        }
                        if (b2 != 3) {
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        va9Var2 = (va9) ((Serializable) this.d);
                        k0f.b(obj);
                        va9Var2.a = ((Number) obj).intValue();
                        return xbc.a;
                    }
                    xa9Var = (xa9) ((Serializable) this.d);
                    k0f.b(obj);
                }
                xa9Var.a = obj;
                ns5 c = x83Var.c();
                this.d = va9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == ey2Var) {
                    return ey2Var;
                }
                va9Var = va9Var2;
                va9Var.a = ((Number) obj).intValue();
                return xbc.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    k0f.b(obj);
                    this.b = (byte) 1;
                    obj = x83Var.h(true, this);
                    if (obj == ey2Var) {
                        return ey2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                wtb.i("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            k0f.b(obj);
                            return obj6;
                        }
                        t63Var = (t63) this.d;
                        k0f.b(obj);
                        obj2 = t63Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == t63Var.c) {
                            wtb.i("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!us5.a(t63Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (x83Var.i(obj, true, this) == ey2Var) {
                                return ey2Var;
                            }
                        }
                        return obj;
                    }
                    k0f.b(obj);
                }
                t63Var = (t63) obj;
                ki1 ki1Var = new ki1((ft4) obj3, t63Var, null, (byte) 4);
                this.d = t63Var;
                this.b = (byte) 2;
                obj = cxd.c((vx2) obj4, ki1Var, this);
                if (obj == ey2Var) {
                    return ey2Var;
                }
                obj2 = t63Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == t63Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t83(x83 x83Var, vx2 vx2Var, ft4 ft4Var, ix2 ix2Var) {
        super(1, ix2Var);
        this.c = x83Var;
        this.e = vx2Var;
        this.f = ft4Var;
    }
}
