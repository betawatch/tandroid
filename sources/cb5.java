// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class cb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ eb5 c;
    public final /* synthetic */ jr7 d;

    public /* synthetic */ cb5(boolean[] zArr, eb5 eb5Var, jr7 jr7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = eb5Var;
        this.d = jr7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jr7 jr7Var = this.d;
        eb5 eb5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!eb5Var.m) {
                        jr7Var.dismiss();
                        break;
                    } else {
                        bm.g3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!eb5Var.m) {
                        jr7Var.dismiss();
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
