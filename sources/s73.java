// default package

import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class s73 extends sdb implements ns4 {
    public final /* synthetic */ byte a = 0;
    public byte b;
    public final /* synthetic */ w73 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s73(j99 j99Var, w73 w73Var, h99 h99Var, iw2 iw2Var) {
        super(1, iw2Var);
        this.e = j99Var;
        this.c = w73Var;
        this.f = h99Var;
    }

    @Override // hh0
    public final iw2 create(iw2 iw2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        w73 w73Var = this.c;
        switch (b) {
            case 0:
                return new s73((j99) obj2, w73Var, (h99) obj, iw2Var);
            default:
                return new s73(w73Var, (uw2) obj2, (bt4) obj, iw2Var);
        }
    }

    @Override // ns4
    public final Object invoke(Object obj) {
        byte b = this.a;
        egf egfVar = egf.a;
        iw2 iw2Var = (iw2) obj;
        switch (b) {
        }
        return ((s73) create(iw2Var)).invokeSuspend(egfVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        j99 j99Var;
        h99 h99Var;
        s53 s53Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        dx2 dx2Var = dx2.a;
        w73 w73Var = this.c;
        iw2 iw2Var = null;
        switch (b) {
            case 0:
                h99 h99Var2 = (h99) obj3;
                j99 j99Var2 = (j99) obj4;
                byte b2 = this.b;
                try {
                } catch (hx2 unused) {
                    Object obj5 = j99Var2.a;
                    this.d = h99Var2;
                    this.b = (byte) 3;
                    obj = w73Var.i(obj5, true, this);
                    if (obj == dx2Var) {
                        return dx2Var;
                    }
                }
                if (b2 == 0) {
                    d8i.b(obj);
                    this.d = j99Var2;
                    this.b = (byte) 1;
                    obj = ((ce4) w73Var.j.getValue()).a(new f73(3, (iw2) null), this);
                    if (obj == dx2Var) {
                        return dx2Var;
                    }
                    j99Var = j99Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            h99Var = (h99) ((Serializable) this.d);
                            d8i.b(obj);
                            h99Var.a = ((Number) obj).intValue();
                            return egf.a;
                        }
                        if (b2 != 3) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        h99Var2 = (h99) ((Serializable) this.d);
                        d8i.b(obj);
                        h99Var2.a = ((Number) obj).intValue();
                        return egf.a;
                    }
                    j99Var = (j99) ((Serializable) this.d);
                    d8i.b(obj);
                }
                j99Var.a = obj;
                ft5 c = w73Var.c();
                this.d = h99Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == dx2Var) {
                    return dx2Var;
                }
                h99Var = h99Var2;
                h99Var.a = ((Number) obj).intValue();
                return egf.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    d8i.b(obj);
                    this.b = (byte) 1;
                    obj = w73Var.h(true, this);
                    if (obj == dx2Var) {
                        return dx2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                fce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            d8i.b(obj);
                            return obj6;
                        }
                        s53Var = (s53) this.d;
                        d8i.b(obj);
                        obj2 = s53Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == s53Var.c) {
                            fce.b("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!mt5.a(s53Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (w73Var.i(obj, true, this) == dx2Var) {
                                return dx2Var;
                            }
                        }
                        return obj;
                    }
                    d8i.b(obj);
                }
                s53Var = (s53) obj;
                zi1 zi1Var = new zi1((bt4) obj3, s53Var, iw2Var, (byte) 4);
                this.d = s53Var;
                this.b = (byte) 2;
                obj = v4h.c((uw2) obj4, zi1Var, this);
                if (obj == dx2Var) {
                    return dx2Var;
                }
                obj2 = s53Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == s53Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s73(w73 w73Var, uw2 uw2Var, bt4 bt4Var, iw2 iw2Var) {
        super(1, iw2Var);
        this.c = w73Var;
        this.e = uw2Var;
        this.f = bt4Var;
    }
}
