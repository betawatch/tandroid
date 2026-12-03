// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
