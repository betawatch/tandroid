// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class m85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ o85 c;
    public final /* synthetic */ vo7 d;

    public /* synthetic */ m85(boolean[] zArr, o85 o85Var, vo7 vo7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = o85Var;
        this.d = vo7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vo7 vo7Var = this.d;
        o85 o85Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!o85Var.m) {
                        vo7Var.dismiss();
                        break;
                    } else {
                        ol.e3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!o85Var.m) {
                        vo7Var.dismiss();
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
