// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class k84 implements zb6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t84 b;

    public /* synthetic */ k84(t84 t84Var, byte b) {
        this.a = b;
        this.b = t84Var;
    }

    @Override // zb6
    public final void invoke(Object obj) {
        byte b = this.a;
        t84 t84Var = this.b;
        hl8 hl8Var = (hl8) obj;
        switch (b) {
            case 2:
                hl8Var.K(t84Var.P);
                break;
            default:
                hl8Var.C(t84Var.R);
                break;
        }
    }
}
