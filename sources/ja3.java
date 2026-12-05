// default package

import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ja3 extends hnb implements vu4 {
    public final /* synthetic */ byte a = 0;
    public byte b;
    public final /* synthetic */ na3 c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja3(ef9 ef9Var, na3 na3Var, cf9 cf9Var, wy2 wy2Var) {
        super(1, wy2Var);
        this.e = ef9Var;
        this.c = na3Var;
        this.f = cf9Var;
    }

    @Override // og0
    public final wy2 create(wy2 wy2Var) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        na3 na3Var = this.c;
        switch (b) {
            case 0:
                return new ja3((ef9) obj2, na3Var, (cf9) obj, wy2Var);
            default:
                return new ja3(na3Var, (jz2) obj2, (jv4) obj, wy2Var);
        }
    }

    @Override // vu4
    public final Object invoke(Object obj) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        wy2 wy2Var = (wy2) obj;
        switch (b) {
        }
        return ((ja3) create(wy2Var)).invokeSuspend(vgcVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ef9 ef9Var;
        cf9 cf9Var;
        j83 j83Var;
        Object obj2;
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        sz2 sz2Var = sz2.a;
        na3 na3Var = this.c;
        switch (b) {
            case 0:
                cf9 cf9Var2 = (cf9) obj3;
                ef9 ef9Var2 = (ef9) obj4;
                byte b2 = this.b;
                try {
                } catch (wz2 unused) {
                    Object obj5 = ef9Var2.a;
                    this.d = cf9Var2;
                    this.b = (byte) 3;
                    obj = na3Var.i(obj5, true, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                }
                if (b2 == 0) {
                    e6f.b(obj);
                    this.d = ef9Var2;
                    this.b = (byte) 1;
                    obj = ((hg4) na3Var.j.getValue()).a(new w93(3, (wy2) null), this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                    ef9Var = ef9Var2;
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            cf9Var = (cf9) ((Serializable) this.d);
                            e6f.b(obj);
                            cf9Var.a = ((Number) obj).intValue();
                            return vgc.a;
                        }
                        if (b2 != 3) {
                            xob.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        cf9Var2 = (cf9) ((Serializable) this.d);
                        e6f.b(obj);
                        cf9Var2.a = ((Number) obj).intValue();
                        return vgc.a;
                    }
                    ef9Var = (ef9) ((Serializable) this.d);
                    e6f.b(obj);
                }
                ef9Var.a = obj;
                rv5 c = na3Var.c();
                this.d = cf9Var2;
                this.b = (byte) 2;
                obj = c.b(this);
                if (obj == sz2Var) {
                    return sz2Var;
                }
                cf9Var = cf9Var2;
                cf9Var.a = ((Number) obj).intValue();
                return vgc.a;
            default:
                byte b3 = this.b;
                if (b3 == 0) {
                    e6f.b(obj);
                    this.b = (byte) 1;
                    obj = na3Var.h(true, this);
                    if (obj == sz2Var) {
                        return sz2Var;
                    }
                } else {
                    if (b3 != 1) {
                        if (b3 != 2) {
                            if (b3 != 3) {
                                xob.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = this.d;
                            e6f.b(obj);
                            return obj6;
                        }
                        j83Var = (j83) this.d;
                        e6f.b(obj);
                        obj2 = j83Var.b;
                        if ((obj2 == null ? obj2.hashCode() : 0) == j83Var.c) {
                            xob.c("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                            return null;
                        }
                        if (!yv5.a(j83Var.b, obj)) {
                            this.d = obj;
                            this.b = (byte) 3;
                            if (na3Var.i(obj, true, this) == sz2Var) {
                                return sz2Var;
                            }
                        }
                        return obj;
                    }
                    e6f.b(obj);
                }
                j83Var = (j83) obj;
                jj1 jj1Var = new jj1((jv4) obj3, j83Var, null, (byte) 4);
                this.d = j83Var;
                this.b = (byte) 2;
                obj = z2e.c((jz2) obj4, jj1Var, this);
                if (obj == sz2Var) {
                    return sz2Var;
                }
                obj2 = j83Var.b;
                if ((obj2 == null ? obj2.hashCode() : 0) == j83Var.c) {
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja3(na3 na3Var, jz2 jz2Var, jv4 jv4Var, wy2 wy2Var) {
        super(1, wy2Var);
        this.c = na3Var;
        this.e = jz2Var;
        this.f = jv4Var;
    }
}
