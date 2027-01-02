// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class tm9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk8 b;

    public /* synthetic */ tm9(dk8 dk8Var, byte b) {
        this.a = b;
        this.b = dk8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        dk8 dk8Var = this.b;
        switch (b) {
            case 0:
                ((bp9) dk8Var.b).i.post(new ro9(dk8Var, exc, (byte) 0));
                break;
            default:
                ((bp9) dk8Var.b).i.post(new ro9(dk8Var, exc, (byte) 1));
                break;
        }
    }
}
