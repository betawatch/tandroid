// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class h18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c28 b;
    public final /* synthetic */ zu9 c;

    public /* synthetic */ h18(c28 c28Var, zu9 zu9Var, byte b) {
        this.a = b;
        this.b = c28Var;
        this.c = zu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zu9 zu9Var = this.c;
        c28 c28Var = this.b;
        switch (b) {
            case 0:
                c28Var.E0(zu9Var, true);
                break;
            default:
                c28Var.D0(zu9Var);
                break;
        }
    }
}
