// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ls7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ls7(nt7 nt7Var, int i, byte b) {
        this.a = b;
        this.b = nt7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        it7 it7Var;
        byte b = this.a;
        int i = this.c;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                nt7Var.X1(i);
                break;
            case 1:
                if (!nt7Var.h && (it7Var = nt7Var.b[i].g) != null) {
                    it7Var.post(new ls7(nt7Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                nt7Var.C1(i);
                break;
            case 3:
                nt7Var.E1(i);
                nt7Var.C1(i);
                nt7Var.X1(i);
                break;
            default:
                nt7Var.E1(i);
                nt7Var.C1(i);
                nt7Var.f2();
                nt7Var.c2(i, false);
                break;
        }
    }
}
