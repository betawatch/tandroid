// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cf1 implements omf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w05 b;

    public /* synthetic */ cf1(w05 w05Var, byte b) {
        this.a = b;
        this.b = w05Var;
    }

    @Override // omf
    public final void run() {
        byte b = this.a;
        w05 w05Var = this.b;
        switch (b) {
            case 0:
                w05Var.flush();
                break;
            default:
                w05Var.b();
                break;
        }
    }
}
