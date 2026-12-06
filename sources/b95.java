// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class b95 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ d95 c;
    public final /* synthetic */ mp7 d;

    public /* synthetic */ b95(boolean[] zArr, d95 d95Var, mp7 mp7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = d95Var;
        this.d = mp7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mp7 mp7Var = this.d;
        d95 d95Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!d95Var.m) {
                        mp7Var.dismiss();
                        break;
                    } else {
                        ul.f3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!d95Var.m) {
                        mp7Var.dismiss();
                        break;
                    } else {
                        ul.f3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
