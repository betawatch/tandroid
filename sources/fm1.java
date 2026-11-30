// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dy9 b;

    public /* synthetic */ fm1(dy9 dy9Var, byte b) {
        this.a = b;
        this.b = dy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dy9 dy9Var = this.b;
        switch (b) {
            case 0:
                if (!dy9Var.N) {
                    dy9Var.N = true;
                    dy9Var.a(new fm1(dy9Var, (byte) 2), false);
                    dy9Var.s.invalidate();
                    break;
                }
                break;
            case 1:
                dy9Var.dismiss();
                break;
            case 2:
                dy9Var.getClass();
                hl.d3(new fm1(dy9Var, (byte) 4));
                break;
            case 3:
                hl.d3(new fm1(dy9Var, (byte) 5));
                break;
            case 4:
                dy9Var.c();
                break;
            default:
                dy9Var.b();
                break;
        }
    }
}
