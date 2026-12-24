// default package

import java.io.Serializable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ab3 extends lsb implements aw4 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final /* synthetic */ eb3 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab3(mj9 mj9Var, eb3 eb3Var, kj9 kj9Var, nz2 nz2Var) {
        super(1, nz2Var);
        this.e = mj9Var;
        this.c = eb3Var;
        this.f = kj9Var;
    }

    @Override // yg0
    public final nz2 create(nz2 nz2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        eb3 eb3Var = this.c;
        switch (b) {
            case 0:
                return new ab3((mj9) obj2, eb3Var, (kj9) obj, nz2Var);
            default:
                return new ab3(eb3Var, (a03) obj2, (ow4) obj, nz2Var);
        }
    }

    @Override // aw4
    public final Object invoke(Object obj) {
        byte b = this.a;
        emc emcVar = emc.a;
        nz2 nz2Var = (nz2) obj;
        switch (b) {
        }
        return ((ab3) create(nz2Var)).invokeSuspend(emcVar);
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
        mj9 mj9Var;
        kj9 kj9Var;
        a93 a93Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        j03 j03Var = j03.a;
        eb3 eb3Var = this.c;
        switch (b) {
            case 0:
                kj9 kj9Var2 = (kj9) obj3;
                mj9 mj9Var2 = (mj9) obj4;
                byte b2 = this.b;
                try {
                } catch (n03 unused) {
                    Object obj5 = mj9Var2.a;
                    this.d = kj9Var2;
                    this.b = (byte) 3;
                    obj = eb3Var.i(obj5, true, this);
                    if (obj == j03Var) {
                        return j03Var;
                    }
                }
                if (b2 == 0) {
                    jcf.b(obj);
                    this.d = mj9Var2;
                    this.b = (byte) 1;
                    obj = ((ch4) eb3Var.j.getValue()).a(new na3(3, (nz2) null), this);
                    if (obj == j03Var) {
                        return j03Var;
                    }
                    mj9Var = mj9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            kj9Var = (kj9) ((Serializable) this.d);
                            jcf.b(obj);
                            kj9Var.a = ((Number) obj).intValue();
                            return emc.a;
                        }
                        if (b2 != 3) {
                            cub.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kj9Var2 = (kj9) ((Serializable) this.d);
                        jcf.b(obj);
                        kj9Var2.a = ((Number) obj).intValue();
                        return emc.a;
                    }
                    mj9Var = (mj9) ((Serializable) this.d);
                    jcf.b(obj);
                }
                mj9Var.a = obj;
                ky5 c = eb3Var.c();
                this.d = kj9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == j03Var) {
                    return j03Var;
                }
                kj9Var = kj9Var2;
                kj9Var.a = ((Number) obj).intValue();
                return emc.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    jcf.b(obj);
                    this.b = (byte) 1;
                    obj = eb3Var.h(true, this);
                    if (obj == j03Var) {
                        return j03Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                cub.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            jcf.b(obj);
                            return obj6;
                        }
                        a93Var = (a93) this.d;
                        jcf.b(obj);
                        obj2 = a93Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == a93Var.c) {
                            cub.b("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!ry5.a(a93Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (eb3Var.i(obj, true, this) == j03Var) {
                                return j03Var;
                            }
                        }
                        return obj;
                    }
                    jcf.b(obj);
                }
                a93Var = (a93) obj;
                rj1 rj1Var = new rj1((ow4) obj3, a93Var, null, (byte) 4);
                this.d = a93Var;
                this.b = (byte) 2;
                obj = y8e.c((a03) obj4, rj1Var, this);
                if (obj == j03Var) {
                    return j03Var;
                }
                obj2 = a93Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == a93Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab3(eb3 eb3Var, a03 a03Var, ow4 ow4Var, nz2 nz2Var) {
        super(1, nz2Var);
        this.c = eb3Var;
        this.e = a03Var;
        this.f = ow4Var;
    }
}
