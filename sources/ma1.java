// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ma1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oa1 b;

    public /* synthetic */ ma1(oa1 oa1Var, byte b) {
        this.a = b;
        this.b = oa1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oa1 oa1Var = this.b;
        switch (b) {
            case 0:
                oa1Var.x = false;
                oa1Var.c();
                break;
            default:
                oa1Var.a.setVisibility(4);
                break;
        }
    }
}
