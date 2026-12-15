// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class i94 implements ue6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r94 b;

    public /* synthetic */ i94(r94 r94Var, byte b) {
        this.a = b;
        this.b = r94Var;
    }

    @Override // ue6
    public final void invoke(Object obj) {
        byte b = this.a;
        r94 r94Var = this.b;
        yo8 yo8Var = (yo8) obj;
        switch (b) {
            case 2:
                yo8Var.K(r94Var.P);
                break;
            default:
                yo8Var.C(r94Var.R);
                break;
        }
    }
}
