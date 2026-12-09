// default package

import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ta3 extends lob implements fv4 {
    public final /* synthetic */ byte a = 0;
    public byte b;
    public final /* synthetic */ xa3 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta3(sg9 sg9Var, xa3 xa3Var, qg9 qg9Var, gz2 gz2Var) {
        super(1, gz2Var);
        this.e = sg9Var;
        this.c = xa3Var;
        this.f = qg9Var;
    }

    @Override // yg0
    public final gz2 create(gz2 gz2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        xa3 xa3Var = this.c;
        switch (b) {
            case 0:
                return new ta3((sg9) obj2, xa3Var, (qg9) obj, gz2Var);
            default:
                return new ta3(xa3Var, (tz2) obj2, (tv4) obj, gz2Var);
        }
    }

    @Override // fv4
    public final Object invoke(Object obj) {
        byte b = this.a;
        whc whcVar = whc.a;
        gz2 gz2Var = (gz2) obj;
        switch (b) {
        }
        return ((ta3) create(gz2Var)).invokeSuspend(whcVar);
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
        sg9 sg9Var;
        qg9 qg9Var;
        t83 t83Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        c03 c03Var = c03.a;
        xa3 xa3Var = this.c;
        switch (b) {
            case 0:
                qg9 qg9Var2 = (qg9) obj3;
                sg9 sg9Var2 = (sg9) obj4;
                byte b2 = this.b;
                try {
                } catch (g03 unused) {
                    Object obj5 = sg9Var2.a;
                    this.d = qg9Var2;
                    this.b = (byte) 3;
                    obj = xa3Var.i(obj5, true, this);
                    if (obj == c03Var) {
                        return c03Var;
                    }
                }
                if (b2 == 0) {
                    f7f.b(obj);
                    this.d = sg9Var2;
                    this.b = (byte) 1;
                    obj = ((pg4) xa3Var.j.getValue()).a(new ga3(3, (gz2) null), this);
                    if (obj == c03Var) {
                        return c03Var;
                    }
                    sg9Var = sg9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            qg9Var = (qg9) ((Serializable) this.d);
                            f7f.b(obj);
                            qg9Var.a = ((Number) obj).intValue();
                            return whc.a;
                        }
                        if (b2 != 3) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        qg9Var2 = (qg9) ((Serializable) this.d);
                        f7f.b(obj);
                        qg9Var2.a = ((Number) obj).intValue();
                        return whc.a;
                    }
                    sg9Var = (sg9) ((Serializable) this.d);
                    f7f.b(obj);
                }
                sg9Var.a = obj;
                ax5 c = xa3Var.c();
                this.d = qg9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == c03Var) {
                    return c03Var;
                }
                qg9Var = qg9Var2;
                qg9Var.a = ((Number) obj).intValue();
                return whc.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    f7f.b(obj);
                    this.b = (byte) 1;
                    obj = xa3Var.h(true, this);
                    if (obj == c03Var) {
                        return c03Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                bqb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            f7f.b(obj);
                            return obj6;
                        }
                        t83Var = (t83) this.d;
                        f7f.b(obj);
                        obj2 = t83Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == t83Var.c) {
                            bqb.d("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!hx5.a(t83Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (xa3Var.i(obj, true, this) == c03Var) {
                                return c03Var;
                            }
                        }
                        return obj;
                    }
                    f7f.b(obj);
                }
                t83Var = (t83) obj;
                tj1 tj1Var = new tj1((tv4) obj3, t83Var, null, (byte) 4);
                this.d = t83Var;
                this.b = (byte) 2;
                obj = x3e.c((tz2) obj4, tj1Var, this);
                if (obj == c03Var) {
                    return c03Var;
                }
                obj2 = t83Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == t83Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta3(xa3 xa3Var, tz2 tz2Var, tv4 tv4Var, gz2 gz2Var) {
        super(1, gz2Var);
        this.c = xa3Var;
        this.e = tz2Var;
        this.f = tv4Var;
    }
}
