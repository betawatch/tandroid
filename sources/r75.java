// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class r75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ t75 c;
    public final /* synthetic */ fo7 d;

    public /* synthetic */ r75(boolean[] zArr, t75 t75Var, fo7 fo7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = t75Var;
        this.d = fo7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fo7 fo7Var = this.d;
        t75 t75Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!t75Var.m) {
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
                    if (!t75Var.m) {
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
