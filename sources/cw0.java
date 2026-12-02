// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cw0 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv3 b;

    public /* synthetic */ cw0(zv3 zv3Var, byte b) {
        this.a = b;
        this.b = zv3Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        zv3 zv3Var = this.b;
        switch (b) {
            case 0:
                ol.u1(zv3Var);
                ol.e3((Runnable) obj, 80L);
                break;
            default:
                zv3Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
