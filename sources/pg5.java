// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class pg5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ rg5 c;
    public final /* synthetic */ gy7 d;

    public /* synthetic */ pg5(boolean[] zArr, rg5 rg5Var, gy7 gy7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = rg5Var;
        this.d = gy7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gy7 gy7Var = this.d;
        rg5 rg5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!rg5Var.m) {
                        gy7Var.dismiss();
                        break;
                    } else {
                        an.i3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!rg5Var.m) {
                        gy7Var.dismiss();
                        break;
                    } else {
                        an.i3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
