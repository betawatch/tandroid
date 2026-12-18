// default package

import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class lc3 extends gyb implements xz4 {
    public final /* synthetic */ byte a = 0;
    public byte b;
    public final /* synthetic */ pc3 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc3(mo9 mo9Var, pc3 pc3Var, ko9 ko9Var, v03 v03Var) {
        super(1, v03Var);
        this.e = mo9Var;
        this.c = pc3Var;
        this.f = ko9Var;
    }

    @Override // jh0
    public final v03 create(v03 v03Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        pc3 pc3Var = this.c;
        switch (b) {
            case 0:
                return new lc3((mo9) obj2, pc3Var, (ko9) obj, v03Var);
            default:
                return new lc3(pc3Var, (i13) obj2, (l05) obj, v03Var);
        }
    }

    @Override // xz4
    public final Object invoke(Object obj) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        v03 v03Var = (v03) obj;
        switch (b) {
        }
        return ((lc3) create(v03Var)).invokeSuspend(fscVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        mo9 mo9Var;
        ko9 ko9Var;
        la3 la3Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        r13 r13Var = r13.a;
        pc3 pc3Var = this.c;
        switch (b) {
            case 0:
                ko9 ko9Var2 = (ko9) obj3;
                mo9 mo9Var2 = (mo9) obj4;
                byte b2 = this.b;
                try {
                } catch (v13 unused) {
                    Object obj5 = mo9Var2.a;
                    this.d = ko9Var2;
                    this.b = (byte) 3;
                    obj = pc3Var.i(obj5, true, this);
                    if (obj == r13Var) {
                        return r13Var;
                    }
                }
                if (b2 == 0) {
                    wjf.b(obj);
                    this.d = mo9Var2;
                    this.b = (byte) 1;
                    obj = ((uk4) pc3Var.j.getValue()).a(new yb3(3, (v03) null), this);
                    if (obj == r13Var) {
                        return r13Var;
                    }
                    mo9Var = mo9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            ko9Var = (ko9) ((Serializable) this.d);
                            wjf.b(obj);
                            ko9Var.a = ((Number) obj).intValue();
                            return fsc.a;
                        }
                        if (b2 != 3) {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ko9Var2 = (ko9) ((Serializable) this.d);
                        wjf.b(obj);
                        ko9Var2.a = ((Number) obj).intValue();
                        return fsc.a;
                    }
                    mo9Var = (mo9) ((Serializable) this.d);
                    wjf.b(obj);
                }
                mo9Var.a = obj;
                c36 c = pc3Var.c();
                this.d = ko9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == r13Var) {
                    return r13Var;
                }
                ko9Var = ko9Var2;
                ko9Var.a = ((Number) obj).intValue();
                return fsc.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    wjf.b(obj);
                    this.b = (byte) 1;
                    obj = pc3Var.h(true, this);
                    if (obj == r13Var) {
                        return r13Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                wzb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            wjf.b(obj);
                            return obj6;
                        }
                        la3Var = (la3) this.d;
                        wjf.b(obj);
                        obj2 = la3Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == la3Var.c) {
                            wzb.b("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!j36.a(la3Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (pc3Var.i(obj, true, this) == r13Var) {
                                return r13Var;
                            }
                        }
                        return obj;
                    }
                    wjf.b(obj);
                }
                la3Var = (la3) obj;
                ok1 ok1Var = new ok1((l05) obj3, la3Var, null, (byte) 4);
                this.d = la3Var;
                this.b = (byte) 2;
                obj = lge.c((i13) obj4, ok1Var, this);
                if (obj == r13Var) {
                    return r13Var;
                }
                obj2 = la3Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == la3Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc3(pc3 pc3Var, i13 i13Var, l05 l05Var, v03 v03Var) {
        super(1, v03Var);
        this.c = pc3Var;
        this.e = i13Var;
        this.f = l05Var;
    }
}
