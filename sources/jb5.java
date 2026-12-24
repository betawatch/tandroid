// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class jb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ lb5 c;
    public final /* synthetic */ ls7 d;

    public /* synthetic */ jb5(boolean[] zArr, lb5 lb5Var, ls7 ls7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = lb5Var;
        this.d = ls7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ls7 ls7Var = this.d;
        lb5 lb5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!lb5Var.m) {
                        ls7Var.dismiss();
                        break;
                    } else {
                        bm.h3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!lb5Var.m) {
                        ls7Var.dismiss();
                        break;
                    } else {
                        bm.h3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
