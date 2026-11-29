// default package

import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class s93 extends yib implements ws4 {
    public final /* synthetic */ byte a = 0;
    public byte b;
    public final /* synthetic */ w93 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s93(hb9 hb9Var, w93 w93Var, fb9 fb9Var, fy2 fy2Var) {
        super(1, fy2Var);
        this.e = hb9Var;
        this.c = w93Var;
        this.f = fb9Var;
    }

    @Override // qg0
    public final fy2 create(fy2 fy2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        w93 w93Var = this.c;
        switch (b) {
            case 0:
                return new s93((hb9) obj2, w93Var, (fb9) obj, fy2Var);
            default:
                return new s93(w93Var, (sy2) obj2, (kt4) obj, fy2Var);
        }
    }

    @Override // ws4
    public final Object invoke(Object obj) {
        byte b = this.a;
        icc iccVar = icc.a;
        fy2 fy2Var = (fy2) obj;
        switch (b) {
        }
        return ((s93) create(fy2Var)).invokeSuspend(iccVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        hb9 hb9Var;
        fb9 fb9Var;
        s73 s73Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        bz2 bz2Var = bz2.a;
        w93 w93Var = this.c;
        switch (b) {
            case 0:
                fb9 fb9Var2 = (fb9) obj3;
                hb9 hb9Var2 = (hb9) obj4;
                byte b2 = this.b;
                try {
                } catch (fz2 unused) {
                    Object obj5 = hb9Var2.a;
                    this.d = fb9Var2;
                    this.b = (byte) 3;
                    obj = w93Var.i(obj5, true, this);
                    if (obj == bz2Var) {
                        return bz2Var;
                    }
                }
                if (b2 == 0) {
                    w0f.b(obj);
                    this.d = hb9Var2;
                    this.b = (byte) 1;
                    obj = ((he4) w93Var.j.getValue()).a(new f93(3, (fy2) null), this);
                    if (obj == bz2Var) {
                        return bz2Var;
                    }
                    hb9Var = hb9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            fb9Var = (fb9) ((Serializable) this.d);
                            w0f.b(obj);
                            fb9Var.a = ((Number) obj).intValue();
                            return icc.a;
                        }
                        if (b2 != 3) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fb9Var2 = (fb9) ((Serializable) this.d);
                        w0f.b(obj);
                        fb9Var2.a = ((Number) obj).intValue();
                        return icc.a;
                    }
                    hb9Var = (hb9) ((Serializable) this.d);
                    w0f.b(obj);
                }
                hb9Var.a = obj;
                it5 c = w93Var.c();
                this.d = fb9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == bz2Var) {
                    return bz2Var;
                }
                fb9Var = fb9Var2;
                fb9Var.a = ((Number) obj).intValue();
                return icc.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    w0f.b(obj);
                    this.b = (byte) 1;
                    obj = w93Var.h(true, this);
                    if (obj == bz2Var) {
                        return bz2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                okb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            w0f.b(obj);
                            return obj6;
                        }
                        s73Var = (s73) this.d;
                        w0f.b(obj);
                        obj2 = s73Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == s73Var.c) {
                            okb.g("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!pt5.a(s73Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (w93Var.i(obj, true, this) == bz2Var) {
                                return bz2Var;
                            }
                        }
                        return obj;
                    }
                    w0f.b(obj);
                }
                s73Var = (s73) obj;
                ij1 ij1Var = new ij1((kt4) obj3, s73Var, null, (byte) 4);
                this.d = s73Var;
                this.b = (byte) 2;
                obj = vxd.c((sy2) obj4, ij1Var, this);
                if (obj == bz2Var) {
                    return bz2Var;
                }
                obj2 = s73Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == s73Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s93(w93 w93Var, sy2 sy2Var, kt4 kt4Var, fy2 fy2Var) {
        super(1, fy2Var);
        this.c = w93Var;
        this.e = sy2Var;
        this.f = kt4Var;
    }
}
