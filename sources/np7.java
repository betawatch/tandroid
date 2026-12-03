// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class np7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up7 b;

    public /* synthetic */ np7(up7 up7Var, byte b) {
        this.a = b;
        this.b = up7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        up7 up7Var = this.b;
        switch (b) {
            case 0:
                ol.u1(up7Var.h1);
                break;
            default:
                ol.F3(up7Var.i1.getEditText());
                break;
        }
    }
}
