// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class m65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ o65 c;
    public final /* synthetic */ ym7 d;

    public /* synthetic */ m65(boolean[] zArr, o65 o65Var, ym7 ym7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = o65Var;
        this.d = ym7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ym7 ym7Var = this.d;
        o65 o65Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!o65Var.m) {
                        ym7Var.dismiss();
                        break;
                    } else {
                        hm.d3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!o65Var.m) {
                        ym7Var.dismiss();
                        break;
                    } else {
                        hm.d3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
