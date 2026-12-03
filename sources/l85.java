// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class l85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ n85 c;
    public final /* synthetic */ uo7 d;

    public /* synthetic */ l85(boolean[] zArr, n85 n85Var, uo7 uo7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = n85Var;
        this.d = uo7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uo7 uo7Var = this.d;
        n85 n85Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!n85Var.m) {
                        uo7Var.dismiss();
                        break;
                    } else {
                        ol.e3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!n85Var.m) {
                        uo7Var.dismiss();
                        break;
                    } else {
                        ol.e3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
