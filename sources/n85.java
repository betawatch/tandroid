// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class n85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ p85 c;
    public final /* synthetic */ vo7 d;

    public /* synthetic */ n85(boolean[] zArr, p85 p85Var, vo7 vo7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = p85Var;
        this.d = vo7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vo7 vo7Var = this.d;
        p85 p85Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!p85Var.m) {
                        vo7Var.dismiss();
                        break;
                    } else {
                        pl.f3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!p85Var.m) {
                        vo7Var.dismiss();
                        break;
                    } else {
                        pl.f3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
