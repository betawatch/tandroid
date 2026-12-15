// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ns7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ns7(pt7 pt7Var, int i, byte b) {
        this.a = b;
        this.b = pt7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kt7 kt7Var;
        byte b = this.a;
        int i = this.c;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                pt7Var.X1(i);
                break;
            case 1:
                if (!pt7Var.h && (kt7Var = pt7Var.b[i].g) != null) {
                    kt7Var.post(new ns7(pt7Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                pt7Var.C1(i);
                break;
            case 3:
                pt7Var.E1(i);
                pt7Var.C1(i);
                pt7Var.X1(i);
                break;
            default:
                pt7Var.E1(i);
                pt7Var.C1(i);
                pt7Var.f2();
                pt7Var.c2(i, false);
                break;
        }
    }
}
