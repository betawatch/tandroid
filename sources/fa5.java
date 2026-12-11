// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class fa5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ha5 c;
    public final /* synthetic */ hq7 d;

    public /* synthetic */ fa5(boolean[] zArr, ha5 ha5Var, hq7 hq7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = ha5Var;
        this.d = hq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hq7 hq7Var = this.d;
        ha5 ha5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!ha5Var.m) {
                        hq7Var.dismiss();
                        break;
                    } else {
                        am.g3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!ha5Var.m) {
                        hq7Var.dismiss();
                        break;
                    } else {
                        am.g3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
