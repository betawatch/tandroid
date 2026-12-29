// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce0 implements pv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ce0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // pv2
    public final void accept(Object obj) {
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                de0 de0Var = (de0) obj3;
                zd0 zd0Var = (zd0) obj2;
                ee0[] ee0VarArr = zd0Var.i;
                yd0 yd0Var = zd0Var.j;
                if (!de0Var.I) {
                    if (!(obj instanceof l2d)) {
                        if (obj instanceof dxb) {
                            de0Var.a(zd0.a((bxb) yd0Var.c, (dxb) obj, ee0VarArr));
                            break;
                        }
                    } else {
                        de0Var.a(zd0.c((k2d) yd0Var.c, (l2d) obj, ee0VarArr));
                        break;
                    }
                }
                break;
            case 1:
                ubf ubfVar = (ubf) obj2;
                if (((fk0) obj3).a == 0) {
                    nm.h3(new gp0(ubfVar, b2));
                    break;
                }
                break;
            case 2:
                rp0 rp0Var = (rp0) obj2;
                if (((fk0) obj3).a == 0) {
                    nm.h3(new qz(rp0Var, (byte) 19));
                    break;
                }
                break;
            case 3:
                ((wkb) obj3).p0((fh8) obj2, (Integer) obj);
                break;
            case 4:
                b15 b15Var = (b15) obj2;
                int i = ((fk0) obj3).a;
                z = i == 0;
                nm.h3(new kz6((Object) b15Var, z, (Object) (z ? null : ck0.i(i)), (byte) 28));
                break;
            default:
                kg2 kg2Var = (kg2) obj2;
                int i2 = ((fk0) obj3).a;
                z = i2 == 0;
                nm.h3(new kz6((Object) kg2Var, z, (Object) (z ? null : ck0.i(i2)), (byte) 29));
                break;
        }
    }
}
