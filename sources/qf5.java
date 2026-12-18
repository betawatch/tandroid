// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class qf5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ sf5 c;
    public final /* synthetic */ mx7 d;

    public /* synthetic */ qf5(boolean[] zArr, sf5 sf5Var, mx7 mx7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = sf5Var;
        this.d = mx7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mx7 mx7Var = this.d;
        sf5 sf5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!sf5Var.m) {
                        mx7Var.dismiss();
                        break;
                    } else {
                        cm.g3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!sf5Var.m) {
                        mx7Var.dismiss();
                        break;
                    } else {
                        cm.g3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
