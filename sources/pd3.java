// default package

import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pd3 extends i0c implements c15 {
    public final /* synthetic */ byte a = 0;
    public byte b;
    public final /* synthetic */ td3 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd3(fq9 fq9Var, td3 td3Var, dq9 dq9Var, x13 x13Var) {
        super(1, x13Var);
        this.e = fq9Var;
        this.c = td3Var;
        this.f = dq9Var;
    }

    @Override // ki0
    public final x13 create(x13 x13Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        td3 td3Var = this.c;
        switch (b) {
            case 0:
                return new pd3((fq9) obj2, td3Var, (dq9) obj, x13Var);
            default:
                return new pd3(td3Var, (k23) obj2, (q15) obj, x13Var);
        }
    }

    @Override // c15
    public final Object invoke(Object obj) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        x13 x13Var = (x13) obj;
        switch (b) {
        }
        return ((pd3) create(x13Var)).invokeSuspend(nucVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        fq9 fq9Var;
        dq9 dq9Var;
        pb3 pb3Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        t23 t23Var = t23.a;
        td3 td3Var = this.c;
        x13 x13Var = null;
        switch (b) {
            case 0:
                dq9 dq9Var2 = (dq9) obj3;
                fq9 fq9Var2 = (fq9) obj4;
                byte b2 = this.b;
                try {
                } catch (x23 unused) {
                    Object obj5 = fq9Var2.a;
                    this.d = dq9Var2;
                    this.b = (byte) 3;
                    obj = td3Var.i(obj5, true, this);
                    if (obj == t23Var) {
                        return t23Var;
                    }
                }
                if (b2 == 0) {
                    jmf.b(obj);
                    this.d = fq9Var2;
                    this.b = (byte) 1;
                    obj = ((yl4) td3Var.j.getValue()).a(new cd3(3, (x13) null), this);
                    if (obj == t23Var) {
                        return t23Var;
                    }
                    fq9Var = fq9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            dq9Var = (dq9) ((Serializable) this.d);
                            jmf.b(obj);
                            dq9Var.a = ((Number) obj).intValue();
                            return nuc.a;
                        }
                        if (b2 != 3) {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        dq9Var2 = (dq9) ((Serializable) this.d);
                        jmf.b(obj);
                        dq9Var2.a = ((Number) obj).intValue();
                        return nuc.a;
                    }
                    fq9Var = (fq9) ((Serializable) this.d);
                    jmf.b(obj);
                }
                fq9Var.a = obj;
                j46 c = td3Var.c();
                this.d = dq9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == t23Var) {
                    return t23Var;
                }
                dq9Var = dq9Var2;
                dq9Var.a = ((Number) obj).intValue();
                return nuc.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    jmf.b(obj);
                    this.b = (byte) 1;
                    obj = td3Var.h(true, this);
                    if (obj == t23Var) {
                        return t23Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                w5c.h("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            jmf.b(obj);
                            return obj6;
                        }
                        pb3Var = (pb3) this.d;
                        jmf.b(obj);
                        obj2 = pb3Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == pb3Var.c) {
                            w5c.h("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!q46.a(pb3Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (td3Var.i(obj, true, this) == t23Var) {
                                return t23Var;
                            }
                        }
                        return obj;
                    }
                    jmf.b(obj);
                }
                pb3Var = (pb3) obj;
                nl1 nl1Var = new nl1((q15) obj3, pb3Var, x13Var, (byte) 4);
                this.d = pb3Var;
                this.b = (byte) 2;
                obj = bje.c((k23) obj4, nl1Var, this);
                if (obj == t23Var) {
                    return t23Var;
                }
                obj2 = pb3Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == pb3Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd3(td3 td3Var, k23 k23Var, q15 q15Var, x13 x13Var) {
        super(1, x13Var);
        this.c = td3Var;
        this.e = k23Var;
        this.f = q15Var;
    }
}
