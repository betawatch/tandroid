// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy9 b;
    public final /* synthetic */ ey9 c;

    public /* synthetic */ sx9(iy9 iy9Var, ey9 ey9Var, Exception exc) {
        this.a = (byte) 2;
        this.b = iy9Var;
        this.c = ey9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                iy9 iy9Var = this.b;
                ey9 ey9Var = this.c;
                ((pub) iy9Var.e).c(ey9Var.a);
                return;
            case 1:
                iy9 iy9Var2 = this.b;
                ey9 ey9Var2 = this.c;
                ((pub) iy9Var2.e).c(ey9Var2.a);
                return;
            default:
                iy9 iy9Var3 = this.b;
                ey9 ey9Var3 = this.c;
                fy9 fy9Var = iy9Var3.e;
                long j = ey9Var3.a;
                pub pubVar = (pub) fy9Var;
                synchronized (pubVar) {
                    pubVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ sx9(iy9 iy9Var, ey9 ey9Var, int i, byte b) {
        this.a = b;
        this.b = iy9Var;
        this.c = ey9Var;
    }
}
