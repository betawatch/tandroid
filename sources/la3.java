// default package

import java.io.Serializable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class la3 extends lqb implements xw4 {
    public final /* synthetic */ byte a = 0;
    public byte b;
    public final /* synthetic */ pa3 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la3(mi9 mi9Var, pa3 pa3Var, ki9 ki9Var, wy2 wy2Var) {
        super(1, wy2Var);
        this.e = mi9Var;
        this.c = pa3Var;
        this.f = ki9Var;
    }

    @Override // oh0
    public final wy2 create(wy2 wy2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        pa3 pa3Var = this.c;
        switch (b) {
            case 0:
                return new la3((mi9) obj2, pa3Var, (ki9) obj, wy2Var);
            default:
                return new la3(pa3Var, (jz2) obj2, (lx4) obj, wy2Var);
        }
    }

    @Override // xw4
    public final Object invoke(Object obj) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        wy2 wy2Var = (wy2) obj;
        switch (b) {
        }
        return ((la3) create(wy2Var)).invokeSuspend(a8fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        mi9 mi9Var;
        ki9 ki9Var;
        l83 l83Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        sz2 sz2Var = sz2.a;
        pa3 pa3Var = this.c;
        wy2 wy2Var = null;
        switch (b) {
            case 0:
                ki9 ki9Var2 = (ki9) obj3;
                mi9 mi9Var2 = (mi9) obj4;
                byte b2 = this.b;
                try {
                } catch (wz2 unused) {
                    Object obj5 = mi9Var2.a;
                    this.d = ki9Var2;
                    this.b = (byte) 3;
                    obj = pa3Var.i(obj5, true, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                }
                if (b2 == 0) {
                    wzh.b(obj);
                    this.d = mi9Var2;
                    this.b = (byte) 1;
                    obj = ((zh4) pa3Var.j.getValue()).a(new y93(3, (wy2) null), this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                    mi9Var = mi9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            ki9Var = (ki9) ((Serializable) this.d);
                            wzh.b(obj);
                            ki9Var.a = ((Number) obj).intValue();
                            return a8f.a;
                        }
                        if (b2 != 3) {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ki9Var2 = (ki9) ((Serializable) this.d);
                        wzh.b(obj);
                        ki9Var2.a = ((Number) obj).intValue();
                        return a8f.a;
                    }
                    mi9Var = (mi9) ((Serializable) this.d);
                    wzh.b(obj);
                }
                mi9Var.a = obj;
                oy5 c = pa3Var.c();
                this.d = ki9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == sz2Var) {
                    return sz2Var;
                }
                ki9Var = ki9Var2;
                ki9Var.a = ((Number) obj).intValue();
                return a8f.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    wzh.b(obj);
                    this.b = (byte) 1;
                    obj = pa3Var.h(true, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                rfe.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            wzh.b(obj);
                            return obj6;
                        }
                        l83Var = (l83) this.d;
                        wzh.b(obj);
                        obj2 = l83Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == l83Var.c) {
                            rfe.b("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!vy5.a(l83Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (pa3Var.i(obj, true, this) == sz2Var) {
                                return sz2Var;
                            }
                        }
                        return obj;
                    }
                    wzh.b(obj);
                }
                l83Var = (l83) obj;
                xj1 xj1Var = new xj1((lx4) obj3, l83Var, wy2Var, (byte) 4);
                this.d = l83Var;
                this.b = (byte) 2;
                obj = uwg.c((jz2) obj4, xj1Var, this);
                if (obj == sz2Var) {
                    return sz2Var;
                }
                obj2 = l83Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == l83Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la3(pa3 pa3Var, jz2 jz2Var, lx4 lx4Var, wy2 wy2Var) {
        super(1, wy2Var);
        this.c = pa3Var;
        this.e = jz2Var;
        this.f = lx4Var;
    }
}
