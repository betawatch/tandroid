// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ su7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ pt7(su7 su7Var, int i, byte b) {
        this.a = b;
        this.b = su7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nu7 nu7Var;
        byte b = this.a;
        int i = this.c;
        su7 su7Var = this.b;
        switch (b) {
            case 0:
                su7Var.X1(i);
                break;
            case 1:
                if (!su7Var.h && (nu7Var = su7Var.b[i].h) != null) {
                    nu7Var.post(new pt7(su7Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                su7Var.A1(i);
                break;
            case 3:
                su7Var.C1(i);
                su7Var.A1(i);
                su7Var.X1(i);
                break;
            default:
                su7Var.C1(i);
                su7Var.A1(i);
                su7Var.f2();
                su7Var.c2(i, false);
                break;
        }
    }
}
