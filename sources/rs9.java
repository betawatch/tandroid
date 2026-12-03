// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class rs9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yc9 b;

    public /* synthetic */ rs9(yc9 yc9Var, byte b) {
        this.a = b;
        this.b = yc9Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        yc9 yc9Var = this.b;
        switch (b) {
            case 0:
                ((tu9) yc9Var.b).i.post(new ju9(yc9Var, exc, (byte) 0));
                break;
            default:
                ((tu9) yc9Var.b).i.post(new ju9(yc9Var, exc, (byte) 1));
                break;
        }
    }
}
