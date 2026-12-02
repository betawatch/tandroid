// default package

import java.io.Serializable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class q93 extends blb implements st4 {
    public final /* synthetic */ byte a = 0;
    public byte b;
    public final /* synthetic */ u93 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q93(jd9 jd9Var, u93 u93Var, hd9 hd9Var, dy2 dy2Var) {
        super(1, dy2Var);
        this.e = jd9Var;
        this.c = u93Var;
        this.f = hd9Var;
    }

    @Override // ag0
    public final dy2 create(dy2 dy2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        u93 u93Var = this.c;
        switch (b) {
            case 0:
                return new q93((jd9) obj2, u93Var, (hd9) obj, dy2Var);
            default:
                return new q93(u93Var, (qy2) obj2, (gu4) obj, dy2Var);
        }
    }

    @Override // st4
    public final Object invoke(Object obj) {
        byte b = this.a;
        lec lecVar = lec.a;
        dy2 dy2Var = (dy2) obj;
        switch (b) {
        }
        return ((q93) create(dy2Var)).invokeSuspend(lecVar);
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
        jd9 jd9Var;
        hd9 hd9Var;
        q73 q73Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        zy2 zy2Var = zy2.a;
        u93 u93Var = this.c;
        switch (b) {
            case 0:
                hd9 hd9Var2 = (hd9) obj3;
                jd9 jd9Var2 = (jd9) obj4;
                byte b2 = this.b;
                try {
                } catch (dz2 unused) {
                    Object obj5 = jd9Var2.a;
                    this.d = hd9Var2;
                    this.b = (byte) 3;
                    obj = u93Var.i(obj5, true, this);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                }
                if (b2 == 0) {
                    m3f.b(obj);
                    this.d = jd9Var2;
                    this.b = (byte) 1;
                    obj = ((bf4) u93Var.j.getValue()).a(new d93(3, (dy2) null), this);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                    jd9Var = jd9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            hd9Var = (hd9) ((Serializable) this.d);
                            m3f.b(obj);
                            hd9Var.a = ((Number) obj).intValue();
                            return lec.a;
                        }
                        if (b2 != 3) {
                            rmb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hd9Var2 = (hd9) ((Serializable) this.d);
                        m3f.b(obj);
                        hd9Var2.a = ((Number) obj).intValue();
                        return lec.a;
                    }
                    jd9Var = (jd9) ((Serializable) this.d);
                    m3f.b(obj);
                }
                jd9Var.a = obj;
                nu5 c = u93Var.c();
                this.d = hd9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == zy2Var) {
                    return zy2Var;
                }
                hd9Var = hd9Var2;
                hd9Var.a = ((Number) obj).intValue();
                return lec.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    m3f.b(obj);
                    this.b = (byte) 1;
                    obj = u93Var.h(true, this);
                    if (obj == zy2Var) {
                        return zy2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                rmb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            m3f.b(obj);
                            return obj6;
                        }
                        q73Var = (q73) this.d;
                        m3f.b(obj);
                        obj2 = q73Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == q73Var.c) {
                            rmb.g("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!uu5.a(q73Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (u93Var.i(obj, true, this) == zy2Var) {
                                return zy2Var;
                            }
                        }
                        return obj;
                    }
                    m3f.b(obj);
                }
                q73Var = (q73) obj;
                wi1 wi1Var = new wi1((gu4) obj3, q73Var, null, (byte) 4);
                this.d = q73Var;
                this.b = (byte) 2;
                obj = k0e.c((qy2) obj4, wi1Var, this);
                if (obj == zy2Var) {
                    return zy2Var;
                }
                obj2 = q73Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == q73Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q93(u93 u93Var, qy2 qy2Var, gu4 gu4Var, dy2 dy2Var) {
        super(1, dy2Var);
        this.c = u93Var;
        this.e = qy2Var;
        this.f = gu4Var;
    }
}
