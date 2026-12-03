// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d00 b;

    public /* synthetic */ tz(d00 d00Var, byte b) {
        this.a = b;
        this.b = d00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d00 d00Var = this.b;
        switch (b) {
            case 0:
                d00Var.onBackPressed();
                break;
            default:
                d00Var.V0();
                break;
        }
    }
}
