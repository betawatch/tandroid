// default package

import java.io.Serializable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nd3 extends bzb implements a15 {
    public final /* synthetic */ byte a = 0;
    public byte b;
    public final /* synthetic */ rd3 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd3(fp9 fp9Var, rd3 rd3Var, dp9 dp9Var, v13 v13Var) {
        super(1, v13Var);
        this.e = fp9Var;
        this.c = rd3Var;
        this.f = dp9Var;
    }

    @Override // ki0
    public final v13 create(v13 v13Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        rd3 rd3Var = this.c;
        switch (b) {
            case 0:
                return new nd3((fp9) obj2, rd3Var, (dp9) obj, v13Var);
            default:
                return new nd3(rd3Var, (i23) obj2, (o15) obj, v13Var);
        }
    }

    @Override // a15
    public final Object invoke(Object obj) {
        byte b = this.a;
        etc etcVar = etc.a;
        v13 v13Var = (v13) obj;
        switch (b) {
        }
        return ((nd3) create(v13Var)).invokeSuspend(etcVar);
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
        fp9 fp9Var;
        dp9 dp9Var;
        nb3 nb3Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        r23 r23Var = r23.a;
        rd3 rd3Var = this.c;
        switch (b) {
            case 0:
                dp9 dp9Var2 = (dp9) obj3;
                fp9 fp9Var2 = (fp9) obj4;
                byte b2 = this.b;
                try {
                } catch (v23 unused) {
                    Object obj5 = fp9Var2.a;
                    this.d = dp9Var2;
                    this.b = (byte) 3;
                    obj = rd3Var.i(obj5, true, this);
                    if (obj == r23Var) {
                        return r23Var;
                    }
                }
                if (b2 == 0) {
                    blf.b(obj);
                    this.d = fp9Var2;
                    this.b = (byte) 1;
                    obj = ((wl4) rd3Var.j.getValue()).a(new ad3(3, (v13) null), this);
                    if (obj == r23Var) {
                        return r23Var;
                    }
                    fp9Var = fp9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            dp9Var = (dp9) ((Serializable) this.d);
                            blf.b(obj);
                            dp9Var.a = ((Number) obj).intValue();
                            return etc.a;
                        }
                        if (b2 != 3) {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        dp9Var2 = (dp9) ((Serializable) this.d);
                        blf.b(obj);
                        dp9Var2.a = ((Number) obj).intValue();
                        return etc.a;
                    }
                    fp9Var = (fp9) ((Serializable) this.d);
                    blf.b(obj);
                }
                fp9Var.a = obj;
                g46 c = rd3Var.c();
                this.d = dp9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == r23Var) {
                    return r23Var;
                }
                dp9Var = dp9Var2;
                dp9Var.a = ((Number) obj).intValue();
                return etc.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    blf.b(obj);
                    this.b = (byte) 1;
                    obj = rd3Var.h(true, this);
                    if (obj == r23Var) {
                        return r23Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                qac.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            blf.b(obj);
                            return obj6;
                        }
                        nb3Var = (nb3) this.d;
                        blf.b(obj);
                        obj2 = nb3Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == nb3Var.c) {
                            qac.g("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!n46.a(nb3Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (rd3Var.i(obj, true, this) == r23Var) {
                                return r23Var;
                            }
                        }
                        return obj;
                    }
                    blf.b(obj);
                }
                nb3Var = (nb3) obj;
                ll1 ll1Var = new ll1((o15) obj3, nb3Var, null, (byte) 4);
                this.d = nb3Var;
                this.b = (byte) 2;
                obj = the.c((i23) obj4, ll1Var, this);
                if (obj == r23Var) {
                    return r23Var;
                }
                obj2 = nb3Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == nb3Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd3(rd3 rd3Var, i23 i23Var, o15 o15Var, v13 v13Var) {
        super(1, v13Var);
        this.c = rd3Var;
        this.e = i23Var;
        this.f = o15Var;
    }
}
