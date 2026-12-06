// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ska extends qp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ qla d;

    public /* synthetic */ ska(qla qlaVar, byte b) {
        this.c = b;
        this.d = qlaVar;
    }

    @Override // qp
    public final int i(int i) {
        byte b = this.c;
        qla qlaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return qlaVar.y1.J;
                }
                return 1;
            case 1:
                nla nlaVar = qlaVar.D1;
                return (i == nlaVar.x || i == nlaVar.y || i == nlaVar.E || i == nlaVar.G || nlaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return qlaVar.z1.J;
                }
                return 1;
        }
    }
}
