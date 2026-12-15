// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh5 b;

    public /* synthetic */ jh5(kh5 kh5Var, byte b) {
        this.a = b;
        this.b = kh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kh5 kh5Var = this.b;
        switch (b) {
            case 0:
                int width = kh5Var.getWidth();
                int height = kh5Var.getHeight();
                if (kh5Var.w && !kh5Var.y && width > 0 && height > 0 && !kh5Var.a.isEmpty() && kh5Var.F > 0.0f && kh5Var.b() && Math.abs(Math.log((width / height) / kh5Var.F)) > 0.06d) {
                    kh5Var.f(true);
                    break;
                }
                break;
            default:
                if (kh5Var.y) {
                    kh5Var.g();
                    kh5Var.post(new jh5(kh5Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
