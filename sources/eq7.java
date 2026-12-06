// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;

    public /* synthetic */ eq7(kq7 kq7Var, byte b) {
        this.a = b;
        this.b = kq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                ul.v1(kq7Var.h1);
                break;
            default:
                ul.G3(kq7Var.i1.getEditText());
                break;
        }
    }
}
