// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ lr7(ms7 ms7Var, int i, byte b) {
        this.a = b;
        this.b = ms7Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hs7 hs7Var;
        byte b = this.a;
        int i = this.c;
        ms7 ms7Var = this.b;
        switch (b) {
            case 0:
                ms7Var.Y1(i);
                break;
            case 1:
                if (!ms7Var.h && (hs7Var = ms7Var.b[i].g) != null) {
                    hs7Var.post(new lr7(ms7Var, i, (byte) 2));
                    break;
                }
                break;
            case 2:
                ms7Var.D1(i);
                break;
            case 3:
                ms7Var.F1(i);
                ms7Var.D1(i);
                ms7Var.Y1(i);
                break;
            default:
                ms7Var.F1(i);
                ms7Var.D1(i);
                ms7Var.g2();
                ms7Var.d2(i, false);
                break;
        }
    }
}
