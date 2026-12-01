// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class s75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ u75 c;
    public final /* synthetic */ fo7 d;

    public /* synthetic */ s75(boolean[] zArr, u75 u75Var, fo7 fo7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = u75Var;
        this.d = fo7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fo7 fo7Var = this.d;
        u75 u75Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!u75Var.m) {
                        fo7Var.dismiss();
                        break;
                    } else {
                        gl.e3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!u75Var.m) {
                        fo7Var.dismiss();
                        break;
                    } else {
                        gl.e3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
