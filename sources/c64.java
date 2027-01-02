// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class c64 implements j96 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m64 b;

    public /* synthetic */ c64(m64 m64Var, byte b) {
        this.a = b;
        this.b = m64Var;
    }

    @Override // j96
    public final void invoke(Object obj) {
        byte b = this.a;
        m64 m64Var = this.b;
        ri8 ri8Var = (ri8) obj;
        switch (b) {
            case 2:
                ri8Var.L(m64Var.P);
                break;
            default:
                ri8Var.C(m64Var.R);
                break;
        }
    }
}
