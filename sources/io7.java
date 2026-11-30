// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ io7(ep7 ep7Var, int i, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ap7 ap7Var;
        byte b = this.a;
        int i = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                if (!ep7Var.h && (ap7Var = ep7Var.b[i].f) != null) {
                    ap7Var.post(new io7(ep7Var, i, (byte) 2));
                    break;
                }
                break;
            case 1:
                ep7Var.O0(i);
                ep7Var.M0(i);
                break;
            default:
                ep7Var.M0(i);
                break;
        }
    }
}
