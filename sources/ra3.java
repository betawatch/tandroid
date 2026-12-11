// default package

import java.io.Serializable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ra3 extends hob implements dv4 {
    public final /* synthetic */ byte a = 0;
    public byte b;
    public final /* synthetic */ va3 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra3(jg9 jg9Var, va3 va3Var, hg9 hg9Var, dz2 dz2Var) {
        super(1, dz2Var);
        this.e = jg9Var;
        this.c = va3Var;
        this.f = hg9Var;
    }

    @Override // yg0
    public final dz2 create(dz2 dz2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        va3 va3Var = this.c;
        switch (b) {
            case 0:
                return new ra3((jg9) obj2, va3Var, (hg9) obj, dz2Var);
            default:
                return new ra3(va3Var, (qz2) obj2, (rv4) obj, dz2Var);
        }
    }

    @Override // dv4
    public final Object invoke(Object obj) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        dz2 dz2Var = (dz2) obj;
        switch (b) {
        }
        return ((ra3) create(dz2Var)).invokeSuspend(mhcVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        jg9 jg9Var;
        hg9 hg9Var;
        r83 r83Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        zz2 zz2Var = zz2.a;
        va3 va3Var = this.c;
        switch (b) {
            case 0:
                hg9 hg9Var2 = (hg9) obj3;
                jg9 jg9Var2 = (jg9) obj4;
                byte b2 = this.b;
                try {
                } catch (d03 unused) {
                    Object obj5 = jg9Var2.a;
                    this.d = hg9Var2;
                    this.b = (byte) 3;
                    obj = va3Var.i(obj5, true, this);
                    if (obj == zz2Var) {
                        return zz2Var;
                    }
                }
                if (b2 == 0) {
                    w6f.b(obj);
                    this.d = jg9Var2;
                    this.b = (byte) 1;
                    obj = ((og4) va3Var.j.getValue()).a(new ea3(3, (dz2) null), this);
                    if (obj == zz2Var) {
                        return zz2Var;
                    }
                    jg9Var = jg9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            hg9Var = (hg9) ((Serializable) this.d);
                            w6f.b(obj);
                            hg9Var.a = ((Number) obj).intValue();
                            return mhc.a;
                        }
                        if (b2 != 3) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hg9Var2 = (hg9) ((Serializable) this.d);
                        w6f.b(obj);
                        hg9Var2.a = ((Number) obj).intValue();
                        return mhc.a;
                    }
                    jg9Var = (jg9) ((Serializable) this.d);
                    w6f.b(obj);
                }
                jg9Var.a = obj;
                yw5 c = va3Var.c();
                this.d = hg9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == zz2Var) {
                    return zz2Var;
                }
                hg9Var = hg9Var2;
                hg9Var.a = ((Number) obj).intValue();
                return mhc.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    w6f.b(obj);
                    this.b = (byte) 1;
                    obj = va3Var.h(true, this);
                    if (obj == zz2Var) {
                        return zz2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                xpb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            w6f.b(obj);
                            return obj6;
                        }
                        r83Var = (r83) this.d;
                        w6f.b(obj);
                        obj2 = r83Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == r83Var.c) {
                            xpb.d("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!fx5.a(r83Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (va3Var.i(obj, true, this) == zz2Var) {
                                return zz2Var;
                            }
                        }
                        return obj;
                    }
                    w6f.b(obj);
                }
                r83Var = (r83) obj;
                rj1 rj1Var = new rj1((rv4) obj3, r83Var, null, (byte) 4);
                this.d = r83Var;
                this.b = (byte) 2;
                obj = q3e.c((qz2) obj4, rj1Var, this);
                if (obj == zz2Var) {
                    return zz2Var;
                }
                obj2 = r83Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == r83Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra3(va3 va3Var, qz2 qz2Var, rv4 rv4Var, dz2 dz2Var) {
        super(1, dz2Var);
        this.c = va3Var;
        this.e = qz2Var;
        this.f = rv4Var;
    }
}
