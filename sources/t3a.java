// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class t3a {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap8 b;

    public /* synthetic */ t3a(ap8 ap8Var, byte b) {
        this.a = b;
        this.b = ap8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        ap8 ap8Var = this.b;
        switch (b) {
            case 0:
                ((f6a) ap8Var.b).i.post(new u5a(ap8Var, exc, (byte) 0));
                break;
            default:
                ((f6a) ap8Var.b).i.post(new u5a(ap8Var, exc, (byte) 1));
                break;
        }
    }
}
