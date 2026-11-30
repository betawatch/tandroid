// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class r55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ t55 c;
    public final /* synthetic */ dm7 d;

    public /* synthetic */ r55(boolean[] zArr, t55 t55Var, dm7 dm7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = t55Var;
        this.d = dm7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dm7 dm7Var = this.d;
        t55 t55Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!t55Var.m) {
                        dm7Var.dismiss();
                        break;
                    } else {
                        gl.e3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!t55Var.m) {
                        dm7Var.dismiss();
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
