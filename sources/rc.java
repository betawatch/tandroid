// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class rc implements j96, ct2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ rc(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // ct2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        ej8 ej8Var = (ej8) obj;
        switch (b) {
            case 3:
                ej8Var.c(f);
                break;
            default:
                ej8Var.R(f);
                break;
        }
    }

    @Override // j96
    public final void invoke(Object obj) {
        ((ri8) obj).r(this.b);
    }
}
