// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o82 b;
    public final /* synthetic */ int c;

    public /* synthetic */ s72(o82 o82Var, int i, byte b) {
        this.a = b;
        this.b = o82Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        o82 o82Var = this.b;
        switch (b) {
            case 0:
                o82Var.v0(i, null);
                break;
            case 1:
                o82Var.r0(i);
                break;
            default:
                o82Var.v0(i, null);
                break;
        }
    }
}
