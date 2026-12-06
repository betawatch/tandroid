// default package

import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class oa3 extends pnb implements av4 {
    public final /* synthetic */ byte a = 0;
    public byte b;
    public final /* synthetic */ sa3 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa3(of9 of9Var, sa3 sa3Var, mf9 mf9Var, bz2 bz2Var) {
        super(1, bz2Var);
        this.e = of9Var;
        this.c = sa3Var;
        this.f = mf9Var;
    }

    @Override // tg0
    public final bz2 create(bz2 bz2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        sa3 sa3Var = this.c;
        switch (b) {
            case 0:
                return new oa3((of9) obj2, sa3Var, (mf9) obj, bz2Var);
            default:
                return new oa3(sa3Var, (oz2) obj2, (ov4) obj, bz2Var);
        }
    }

    @Override // av4
    public final Object invoke(Object obj) {
        byte b = this.a;
        chc chcVar = chc.a;
        bz2 bz2Var = (bz2) obj;
        switch (b) {
        }
        return ((oa3) create(bz2Var)).invokeSuspend(chcVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // tg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        of9 of9Var;
        mf9 mf9Var;
        o83 o83Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        xz2 xz2Var = xz2.a;
        sa3 sa3Var = this.c;
        switch (b) {
            case 0:
                mf9 mf9Var2 = (mf9) obj3;
                of9 of9Var2 = (of9) obj4;
                byte b2 = this.b;
                try {
                } catch (b03 unused) {
                    Object obj5 = of9Var2.a;
                    this.d = mf9Var2;
                    this.b = (byte) 3;
                    obj = sa3Var.i(obj5, true, this);
                    if (obj == xz2Var) {
                        return xz2Var;
                    }
                }
                if (b2 == 0) {
                    i6f.b(obj);
                    this.d = of9Var2;
                    this.b = (byte) 1;
                    obj = ((lg4) sa3Var.j.getValue()).a(new ba3(3, (bz2) null), this);
                    if (obj == xz2Var) {
                        return xz2Var;
                    }
                    of9Var = of9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            mf9Var = (mf9) ((Serializable) this.d);
                            i6f.b(obj);
                            mf9Var.a = ((Number) obj).intValue();
                            return chc.a;
                        }
                        if (b2 != 3) {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mf9Var2 = (mf9) ((Serializable) this.d);
                        i6f.b(obj);
                        mf9Var2.a = ((Number) obj).intValue();
                        return chc.a;
                    }
                    of9Var = (of9) ((Serializable) this.d);
                    i6f.b(obj);
                }
                of9Var.a = obj;
                wv5 c = sa3Var.c();
                this.d = mf9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == xz2Var) {
                    return xz2Var;
                }
                mf9Var = mf9Var2;
                mf9Var.a = ((Number) obj).intValue();
                return chc.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    i6f.b(obj);
                    this.b = (byte) 1;
                    obj = sa3Var.h(true, this);
                    if (obj == xz2Var) {
                        return xz2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                fpb.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            i6f.b(obj);
                            return obj6;
                        }
                        o83Var = (o83) this.d;
                        i6f.b(obj);
                        obj2 = o83Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == o83Var.c) {
                            fpb.c("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!dw5.a(o83Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (sa3Var.i(obj, true, this) == xz2Var) {
                                return xz2Var;
                            }
                        }
                        return obj;
                    }
                    i6f.b(obj);
                }
                o83Var = (o83) obj;
                pj1 pj1Var = new pj1((ov4) obj3, o83Var, null, (byte) 4);
                this.d = o83Var;
                this.b = (byte) 2;
                obj = e3e.c((oz2) obj4, pj1Var, this);
                if (obj == xz2Var) {
                    return xz2Var;
                }
                obj2 = o83Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == o83Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa3(sa3 sa3Var, oz2 oz2Var, ov4 ov4Var, bz2 bz2Var) {
        super(1, bz2Var);
        this.c = sa3Var;
        this.e = oz2Var;
        this.f = ov4Var;
    }
}
