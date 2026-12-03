// default package

import java.io.Serializable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ja3 extends tlb implements lu4 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final /* synthetic */ na3 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja3(yd9 yd9Var, na3 na3Var, wd9 wd9Var, wy2 wy2Var) {
        super(1, wy2Var);
        this.e = yd9Var;
        this.c = na3Var;
        this.f = wd9Var;
    }

    @Override // ng0
    public final wy2 create(wy2 wy2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        na3 na3Var = this.c;
        switch (b) {
            case 0:
                return new ja3((yd9) obj2, na3Var, (wd9) obj, wy2Var);
            default:
                return new ja3(na3Var, (jz2) obj2, (zu4) obj, wy2Var);
        }
    }

    @Override // lu4
    public final Object invoke(Object obj) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        wy2 wy2Var = (wy2) obj;
        switch (b) {
        }
        return ((ja3) create(wy2Var)).invokeSuspend(ffcVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        yd9 yd9Var;
        wd9 wd9Var;
        j83 j83Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        sz2 sz2Var = sz2.a;
        na3 na3Var = this.c;
        switch (b) {
            case 0:
                wd9 wd9Var2 = (wd9) obj3;
                yd9 yd9Var2 = (yd9) obj4;
                byte b2 = this.b;
                try {
                } catch (wz2 unused) {
                    Object obj5 = yd9Var2.a;
                    this.d = wd9Var2;
                    this.b = (byte) 3;
                    obj = na3Var.i(obj5, true, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                }
                if (b2 == 0) {
                    j4f.b(obj);
                    this.d = yd9Var2;
                    this.b = (byte) 1;
                    obj = ((wf4) na3Var.j.getValue()).a(new w93(3, (wy2) null), this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                    yd9Var = yd9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            wd9Var = (wd9) ((Serializable) this.d);
                            j4f.b(obj);
                            wd9Var.a = ((Number) obj).intValue();
                            return ffc.a;
                        }
                        if (b2 != 3) {
                            jnb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wd9Var2 = (wd9) ((Serializable) this.d);
                        j4f.b(obj);
                        wd9Var2.a = ((Number) obj).intValue();
                        return ffc.a;
                    }
                    yd9Var = (yd9) ((Serializable) this.d);
                    j4f.b(obj);
                }
                yd9Var.a = obj;
                hv5 c = na3Var.c();
                this.d = wd9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == sz2Var) {
                    return sz2Var;
                }
                wd9Var = wd9Var2;
                wd9Var.a = ((Number) obj).intValue();
                return ffc.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    j4f.b(obj);
                    this.b = (byte) 1;
                    obj = na3Var.h(true, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                jnb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            j4f.b(obj);
                            return obj6;
                        }
                        j83Var = (j83) this.d;
                        j4f.b(obj);
                        obj2 = j83Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == j83Var.c) {
                            jnb.g("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!ov5.a(j83Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (na3Var.i(obj, true, this) == sz2Var) {
                                return sz2Var;
                            }
                        }
                        return obj;
                    }
                    j4f.b(obj);
                }
                j83Var = (j83) obj;
                jj1 jj1Var = new jj1((zu4) obj3, j83Var, null, (byte) 4);
                this.d = j83Var;
                this.b = (byte) 2;
                obj = j1e.c((jz2) obj4, jj1Var, this);
                if (obj == sz2Var) {
                    return sz2Var;
                }
                obj2 = j83Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == j83Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja3(na3 na3Var, jz2 jz2Var, zu4 zu4Var, wy2 wy2Var) {
        super(1, wy2Var);
        this.c = na3Var;
        this.e = jz2Var;
        this.f = zu4Var;
    }
}
