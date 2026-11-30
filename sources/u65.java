// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class u65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ w65 c;
    public final /* synthetic */ fn7 d;

    public /* synthetic */ u65(boolean[] zArr, w65 w65Var, fn7 fn7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = w65Var;
        this.d = fn7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fn7 fn7Var = this.d;
        w65 w65Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!w65Var.m) {
                        fn7Var.dismiss();
                        break;
                    } else {
                        hl.e3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!w65Var.m) {
                        fn7Var.dismiss();
                        break;
                    } else {
                        hl.e3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
