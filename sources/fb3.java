// default package

import java.io.Serializable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fb3 extends dqb implements tv4 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final /* synthetic */ jb3 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb3(ph9 ph9Var, jb3 jb3Var, nh9 nh9Var, qz2 qz2Var) {
        super(1, qz2Var);
        this.e = ph9Var;
        this.c = jb3Var;
        this.f = nh9Var;
    }

    @Override // yg0
    public final qz2 create(qz2 qz2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        jb3 jb3Var = this.c;
        switch (b) {
            case 0:
                return new fb3((ph9) obj2, jb3Var, (nh9) obj, qz2Var);
            default:
                return new fb3(jb3Var, (d03) obj2, (hw4) obj, qz2Var);
        }
    }

    @Override // tv4
    public final Object invoke(Object obj) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        qz2 qz2Var = (qz2) obj;
        switch (b) {
        }
        return ((fb3) create(qz2Var)).invokeSuspend(ojcVar);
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
        ph9 ph9Var;
        nh9 nh9Var;
        f93 f93Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        m03 m03Var = m03.a;
        jb3 jb3Var = this.c;
        switch (b) {
            case 0:
                nh9 nh9Var2 = (nh9) obj3;
                ph9 ph9Var2 = (ph9) obj4;
                byte b2 = this.b;
                try {
                } catch (q03 unused) {
                    Object obj5 = ph9Var2.a;
                    this.d = nh9Var2;
                    this.b = (byte) 3;
                    obj = jb3Var.i(obj5, true, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                }
                if (b2 == 0) {
                    c9f.b(obj);
                    this.d = ph9Var2;
                    this.b = (byte) 1;
                    obj = ((fh4) jb3Var.j.getValue()).a(new sa3(3, (qz2) null), this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                    ph9Var = ph9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            nh9Var = (nh9) ((Serializable) this.d);
                            c9f.b(obj);
                            nh9Var.a = ((Number) obj).intValue();
                            return ojc.a;
                        }
                        if (b2 != 3) {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        nh9Var2 = (nh9) ((Serializable) this.d);
                        c9f.b(obj);
                        nh9Var2.a = ((Number) obj).intValue();
                        return ojc.a;
                    }
                    ph9Var = (ph9) ((Serializable) this.d);
                    c9f.b(obj);
                }
                ph9Var.a = obj;
                xx5 c = jb3Var.c();
                this.d = nh9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == m03Var) {
                    return m03Var;
                }
                nh9Var = nh9Var2;
                nh9Var.a = ((Number) obj).intValue();
                return ojc.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    c9f.b(obj);
                    this.b = (byte) 1;
                    obj = jb3Var.h(true, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                trb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            c9f.b(obj);
                            return obj6;
                        }
                        f93Var = (f93) this.d;
                        c9f.b(obj);
                        obj2 = f93Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == f93Var.c) {
                            trb.b("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!ey5.a(f93Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (jb3Var.i(obj, true, this) == m03Var) {
                                return m03Var;
                            }
                        }
                        return obj;
                    }
                    c9f.b(obj);
                }
                f93Var = (f93) obj;
                uj1 uj1Var = new uj1((hw4) obj3, f93Var, null, (byte) 4);
                this.d = f93Var;
                this.b = (byte) 2;
                obj = u5e.c((d03) obj4, uj1Var, this);
                if (obj == m03Var) {
                    return m03Var;
                }
                obj2 = f93Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == f93Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb3(jb3 jb3Var, d03 d03Var, hw4 hw4Var, qz2 qz2Var) {
        super(1, qz2Var);
        this.c = jb3Var;
        this.e = d03Var;
        this.f = hw4Var;
    }
}
