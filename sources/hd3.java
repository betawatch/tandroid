// default package

import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hd3 extends b0c implements w05 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final /* synthetic */ ld3 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd3(zp9 zp9Var, ld3 ld3Var, xp9 xp9Var, p13 p13Var) {
        super(1, p13Var);
        this.e = zp9Var;
        this.c = ld3Var;
        this.f = xp9Var;
    }

    @Override // hi0
    public final p13 create(p13 p13Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        ld3 ld3Var = this.c;
        switch (b) {
            case 0:
                return new hd3((zp9) obj2, ld3Var, (xp9) obj, p13Var);
            default:
                return new hd3(ld3Var, (c23) obj2, (k15) obj, p13Var);
        }
    }

    @Override // w05
    public final Object invoke(Object obj) {
        byte b = this.a;
        rde rdeVar = rde.a;
        p13 p13Var = (p13) obj;
        switch (b) {
        }
        return ((hd3) create(p13Var)).invokeSuspend(rdeVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zp9 zp9Var;
        xp9 xp9Var;
        hb3 hb3Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        l23 l23Var = l23.a;
        ld3 ld3Var = this.c;
        switch (b) {
            case 0:
                xp9 xp9Var2 = (xp9) obj3;
                zp9 zp9Var2 = (zp9) obj4;
                byte b2 = this.b;
                try {
                } catch (p23 unused) {
                    Object obj5 = zp9Var2.a;
                    this.d = xp9Var2;
                    this.b = (byte) 3;
                    obj = ld3Var.i(obj5, true, this);
                    if (obj == l23Var) {
                        return l23Var;
                    }
                }
                if (b2 == 0) {
                    q5h.b(obj);
                    this.d = zp9Var2;
                    this.b = (byte) 1;
                    obj = ((rl4) ld3Var.j.getValue()).a(new uc3(3, (p13) null), this);
                    if (obj == l23Var) {
                        return l23Var;
                    }
                    zp9Var = zp9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            xp9Var = (xp9) ((Serializable) this.d);
                            q5h.b(obj);
                            xp9Var.a = ((Number) obj).intValue();
                            return rde.a;
                        }
                        if (b2 != 3) {
                            dld.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        xp9Var2 = (xp9) ((Serializable) this.d);
                        q5h.b(obj);
                        xp9Var2.a = ((Number) obj).intValue();
                        return rde.a;
                    }
                    zp9Var = (zp9) ((Serializable) this.d);
                    q5h.b(obj);
                }
                zp9Var.a = obj;
                b46 c = ld3Var.c();
                this.d = xp9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == l23Var) {
                    return l23Var;
                }
                xp9Var = xp9Var2;
                xp9Var.a = ((Number) obj).intValue();
                return rde.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    q5h.b(obj);
                    this.b = (byte) 1;
                    obj = ld3Var.h(true, this);
                    if (obj == l23Var) {
                        return l23Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                dld.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            q5h.b(obj);
                            return obj6;
                        }
                        hb3Var = (hb3) this.d;
                        q5h.b(obj);
                        obj2 = hb3Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == hb3Var.c) {
                            dld.b("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!i46.a(hb3Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (ld3Var.i(obj, true, this) == l23Var) {
                                return l23Var;
                            }
                        }
                        return obj;
                    }
                    q5h.b(obj);
                }
                hb3Var = (hb3) obj;
                hl1 hl1Var = new hl1((k15) obj3, hb3Var, null, (byte) 4);
                this.d = hb3Var;
                this.b = (byte) 2;
                obj = i2g.c((c23) obj4, hl1Var, this);
                if (obj == l23Var) {
                    return l23Var;
                }
                obj2 = hb3Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == hb3Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd3(ld3 ld3Var, c23 c23Var, k15 k15Var, p13 p13Var) {
        super(1, p13Var);
        this.c = ld3Var;
        this.e = c23Var;
        this.f = k15Var;
    }
}
