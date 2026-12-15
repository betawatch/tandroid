// default package

import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fb3 extends spb implements qv4 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final /* synthetic */ jb3 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb3(lh9 lh9Var, jb3 jb3Var, jh9 jh9Var, qz2 qz2Var) {
        super(1, qz2Var);
        this.e = lh9Var;
        this.c = jb3Var;
        this.f = jh9Var;
    }

    @Override // yg0
    public final qz2 create(qz2 qz2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        jb3 jb3Var = this.c;
        switch (b) {
            case 0:
                return new fb3((lh9) obj2, jb3Var, (jh9) obj, qz2Var);
            default:
                return new fb3(jb3Var, (d03) obj2, (ew4) obj, qz2Var);
        }
    }

    @Override // qv4
    public final Object invoke(Object obj) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        qz2 qz2Var = (qz2) obj;
        switch (b) {
        }
        return ((fb3) create(qz2Var)).invokeSuspend(fjcVar);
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
        lh9 lh9Var;
        jh9 jh9Var;
        f93 f93Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        m03 m03Var = m03.a;
        jb3 jb3Var = this.c;
        switch (b) {
            case 0:
                jh9 jh9Var2 = (jh9) obj3;
                lh9 lh9Var2 = (lh9) obj4;
                byte b2 = this.b;
                try {
                } catch (q03 unused) {
                    Object obj5 = lh9Var2.a;
                    this.d = jh9Var2;
                    this.b = (byte) 3;
                    obj = jb3Var.i(obj5, true, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                }
                if (b2 == 0) {
                    q8f.b(obj);
                    this.d = lh9Var2;
                    this.b = (byte) 1;
                    obj = ((ch4) jb3Var.j.getValue()).a(new sa3(3, (qz2) null), this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                    lh9Var = lh9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            jh9Var = (jh9) ((Serializable) this.d);
                            q8f.b(obj);
                            jh9Var.a = ((Number) obj).intValue();
                            return fjc.a;
                        }
                        if (b2 != 3) {
                            irb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        jh9Var2 = (jh9) ((Serializable) this.d);
                        q8f.b(obj);
                        jh9Var2.a = ((Number) obj).intValue();
                        return fjc.a;
                    }
                    lh9Var = (lh9) ((Serializable) this.d);
                    q8f.b(obj);
                }
                lh9Var.a = obj;
                ux5 c = jb3Var.c();
                this.d = jh9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == m03Var) {
                    return m03Var;
                }
                jh9Var = jh9Var2;
                jh9Var.a = ((Number) obj).intValue();
                return fjc.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    q8f.b(obj);
                    this.b = (byte) 1;
                    obj = jb3Var.h(true, this);
                    if (obj == m03Var) {
                        return m03Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                irb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            q8f.b(obj);
                            return obj6;
                        }
                        f93Var = (f93) this.d;
                        q8f.b(obj);
                        obj2 = f93Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == f93Var.c) {
                            irb.b("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!by5.a(f93Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (jb3Var.i(obj, true, this) == m03Var) {
                                return m03Var;
                            }
                        }
                        return obj;
                    }
                    q8f.b(obj);
                }
                f93Var = (f93) obj;
                uj1 uj1Var = new uj1((ew4) obj3, f93Var, null, (byte) 4);
                this.d = f93Var;
                this.b = (byte) 2;
                obj = i5e.c((d03) obj4, uj1Var, this);
                if (obj == m03Var) {
                    return m03Var;
                }
                obj2 = f93Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == f93Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb3(jb3 jb3Var, d03 d03Var, ew4 ew4Var, qz2 qz2Var) {
        super(1, qz2Var);
        this.c = jb3Var;
        this.e = d03Var;
        this.f = ew4Var;
    }
}
