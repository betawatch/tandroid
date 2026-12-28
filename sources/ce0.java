// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce0 implements ov2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ce0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ov2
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
                    if (!(obj instanceof rzc)) {
                        if (obj instanceof vub) {
                            de0Var.a(zd0.a((tub) yd0Var.c, (vub) obj, ee0VarArr));
                            break;
                        }
                    } else {
                        de0Var.a(zd0.c((qzc) yd0Var.c, (rzc) obj, ee0VarArr));
                        break;
                    }
                }
                break;
            case 1:
                d8f d8fVar = (d8f) obj2;
                if (((fk0) obj3).a == 0) {
                    nm.h3(new gp0(d8fVar, b2));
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
                ((bjb) obj3).p0((nf8) obj2, (Integer) obj);
                break;
            case 4:
                a15 a15Var = (a15) obj2;
                int i = ((fk0) obj3).a;
                z = i == 0;
                nm.h3(new dy6((Object) a15Var, z, (Object) (z ? null : ck0.i(i)), (byte) 28));
                break;
            default:
                jg2 jg2Var = (jg2) obj2;
                int i2 = ((fk0) obj3).a;
                z = i2 == 0;
                nm.h3(new dy6((Object) jg2Var, z, (Object) (z ? null : ck0.i(i2)), (byte) 29));
                break;
        }
    }
}
