// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class rg5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ tg5 c;
    public final /* synthetic */ uy7 d;

    public /* synthetic */ rg5(boolean[] zArr, tg5 tg5Var, uy7 uy7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = tg5Var;
        this.d = uy7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uy7 uy7Var = this.d;
        tg5 tg5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!tg5Var.m) {
                        uy7Var.dismiss();
                        break;
                    } else {
                        an.i3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!tg5Var.m) {
                        uy7Var.dismiss();
                        break;
                    } else {
                        an.i3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
