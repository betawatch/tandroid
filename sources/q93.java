// default package

import java.io.Serializable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class q93 extends alb implements tt4 {
    public final /* synthetic */ byte a = 0;
    public byte b;
    public final /* synthetic */ u93 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q93(id9 id9Var, u93 u93Var, gd9 gd9Var, dy2 dy2Var) {
        super(1, dy2Var);
        this.e = id9Var;
        this.c = u93Var;
        this.f = gd9Var;
    }

    @Override // ag0
    public final dy2 create(dy2 dy2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        u93 u93Var = this.c;
        switch (b) {
            case 0:
                return new q93((id9) obj2, u93Var, (gd9) obj, dy2Var);
            default:
                return new q93(u93Var, (qy2) obj2, (hu4) obj, dy2Var);
        }
    }

    @Override // tt4
    public final Object invoke(Object obj) {
        byte b = this.a;
        jec jecVar = jec.a;
        dy2 dy2Var = (dy2) obj;
        switch (b) {
        }
        return ((q93) create(dy2Var)).invokeSuspend(jecVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        id9 id9Var;
        gd9 gd9Var;
        q73 q73Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        zy2 zy2Var = zy2.a;
        u93 u93Var = this.c;
        switch (b) {
            case 0:
                gd9 gd9Var2 = (gd9) obj3;
                id9 id9Var2 = (id9) obj4;
                byte b2 = this.b;
                try {
                } catch (dz2 unused) {
                    Object obj5 = id9Var2.a;
                    this.d = gd9Var2;
                    this.b = (byte) 3;
                    obj = u93Var.i(obj5, true, this);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                }
                if (b2 == 0) {
                    l3f.b(obj);
                    this.d = id9Var2;
                    this.b = (byte) 1;
                    obj = ((cf4) u93Var.j.getValue()).a(new d93(3, (dy2) null), this);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                    id9Var = id9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            gd9Var = (gd9) ((Serializable) this.d);
                            l3f.b(obj);
                            gd9Var.a = ((Number) obj).intValue();
                            return jec.a;
                        }
                        if (b2 != 3) {
                            qmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        gd9Var2 = (gd9) ((Serializable) this.d);
                        l3f.b(obj);
                        gd9Var2.a = ((Number) obj).intValue();
                        return jec.a;
                    }
                    id9Var = (id9) ((Serializable) this.d);
                    l3f.b(obj);
                }
                id9Var.a = obj;
                ou5 c = u93Var.c();
                this.d = gd9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == zy2Var) {
                    return zy2Var;
                }
                gd9Var = gd9Var2;
                gd9Var.a = ((Number) obj).intValue();
                return jec.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    l3f.b(obj);
                    this.b = (byte) 1;
                    obj = u93Var.h(true, this);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                qmb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            l3f.b(obj);
                            return obj6;
                        }
                        q73Var = (q73) this.d;
                        l3f.b(obj);
                        obj2 = q73Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == q73Var.c) {
                            qmb.g("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!vu5.a(q73Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (u93Var.i(obj, true, this) == zy2Var) {
                                return zy2Var;
                            }
                        }
                        return obj;
                    }
                    l3f.b(obj);
                }
                q73Var = (q73) obj;
                wi1 wi1Var = new wi1((hu4) obj3, q73Var, null, (byte) 4);
                this.d = q73Var;
                this.b = (byte) 2;
                obj = j0e.c((qy2) obj4, wi1Var, this);
                if (obj == zy2Var) {
                    return zy2Var;
                }
                obj2 = q73Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == q73Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q93(u93 u93Var, qy2 qy2Var, hu4 hu4Var, dy2 dy2Var) {
        super(1, dy2Var);
        this.c = u93Var;
        this.e = qy2Var;
        this.f = hu4Var;
    }
}
