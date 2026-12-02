// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
