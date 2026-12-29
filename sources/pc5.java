// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class pc5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ rc5 c;
    public final /* synthetic */ ts7 d;

    public /* synthetic */ pc5(boolean[] zArr, rc5 rc5Var, ts7 ts7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = rc5Var;
        this.d = ts7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ts7 ts7Var = this.d;
        rc5 rc5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!rc5Var.m) {
                        ts7Var.dismiss();
                        break;
                    } else {
                        nm.i3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!rc5Var.m) {
                        ts7Var.dismiss();
                        break;
                    } else {
                        nm.i3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
