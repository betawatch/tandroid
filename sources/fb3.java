// default package

import java.io.Serializable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fb3 extends zpb implements sv4 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final /* synthetic */ jb3 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb3(oh9 oh9Var, jb3 jb3Var, mh9 mh9Var, qz2 qz2Var) {
        super(1, qz2Var);
        this.e = oh9Var;
        this.c = jb3Var;
        this.f = mh9Var;
    }

    @Override // yg0
    public final qz2 create(qz2 qz2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        jb3 jb3Var = this.c;
        switch (b) {
            case 0:
                return new fb3((oh9) obj2, jb3Var, (mh9) obj, qz2Var);
            default:
                return new fb3(jb3Var, (d03) obj2, (gw4) obj, qz2Var);
        }
    }

    @Override // sv4
    public final Object invoke(Object obj) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        qz2 qz2Var = (qz2) obj;
        switch (b) {
        }
        return ((fb3) create(qz2Var)).invokeSuspend(mjcVar);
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
        oh9 oh9Var;
        mh9 mh9Var;
        f93 f93Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        m03 m03Var = m03.a;
        jb3 jb3Var = this.c;
        switch (b) {
            case 0:
                mh9 mh9Var2 = (mh9) obj3;
                oh9 oh9Var2 = (oh9) obj4;
                byte b2 = this.b;
                try {
                } catch (q03 unused) {
                    Object obj5 = oh9Var2.a;
                    this.d = mh9Var2;
                    this.b = (byte) 3;
                    obj = jb3Var.i(obj5, true, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                }
                if (b2 == 0) {
                    a9f.b(obj);
                    this.d = oh9Var2;
                    this.b = (byte) 1;
                    obj = ((eh4) jb3Var.j.getValue()).a(new sa3(3, (qz2) null), this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                    oh9Var = oh9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            mh9Var = (mh9) ((Serializable) this.d);
                            a9f.b(obj);
                            mh9Var.a = ((Number) obj).intValue();
                            return mjc.a;
                        }
                        if (b2 != 3) {
                            prb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mh9Var2 = (mh9) ((Serializable) this.d);
                        a9f.b(obj);
                        mh9Var2.a = ((Number) obj).intValue();
                        return mjc.a;
                    }
                    oh9Var = (oh9) ((Serializable) this.d);
                    a9f.b(obj);
                }
                oh9Var.a = obj;
                wx5 c = jb3Var.c();
                this.d = mh9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == m03Var) {
                    return m03Var;
                }
                mh9Var = mh9Var2;
                mh9Var.a = ((Number) obj).intValue();
                return mjc.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    a9f.b(obj);
                    this.b = (byte) 1;
                    obj = jb3Var.h(true, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                prb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            a9f.b(obj);
                            return obj6;
                        }
                        f93Var = (f93) this.d;
                        a9f.b(obj);
                        obj2 = f93Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == f93Var.c) {
                            prb.b("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!dy5.a(f93Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (jb3Var.i(obj, true, this) == m03Var) {
                                return m03Var;
                            }
                        }
                        return obj;
                    }
                    a9f.b(obj);
                }
                f93Var = (f93) obj;
                uj1 uj1Var = new uj1((gw4) obj3, f93Var, null, (byte) 4);
                this.d = f93Var;
                this.b = (byte) 2;
                obj = s5e.c((d03) obj4, uj1Var, this);
                if (obj == m03Var) {
                    return m03Var;
                }
                obj2 = f93Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == f93Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb3(jb3 jb3Var, d03 d03Var, gw4 gw4Var, qz2 qz2Var) {
        super(1, qz2Var);
        this.c = jb3Var;
        this.e = d03Var;
        this.f = gw4Var;
    }
}
