// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ga5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ia5 c;
    public final /* synthetic */ uq7 d;

    public /* synthetic */ ga5(boolean[] zArr, ia5 ia5Var, uq7 uq7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = ia5Var;
        this.d = uq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uq7 uq7Var = this.d;
        ia5 ia5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!ia5Var.m) {
                        uq7Var.dismiss();
                        break;
                    } else {
                        bm.g3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!ia5Var.m) {
                        uq7Var.dismiss();
                        break;
                    } else {
                        bm.g3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
