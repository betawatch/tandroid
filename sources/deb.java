// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class deb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qeb b;

    public /* synthetic */ deb(qeb qebVar, byte b) {
        this.a = b;
        this.b = qebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qeb qebVar = this.b;
        switch (b) {
            case 0:
                qebVar.j1.f();
                break;
            case 1:
                qebVar.j1.f();
                break;
            case 2:
                qebVar.dismiss();
                qy6.d0(qebVar.a).i2(qebVar.getContext(), qebVar.I1, 1, qebVar.B1, false, false);
                break;
            case 3:
                mj7.s1(qebVar.a).I3("stickers", qebVar.B1, 1, null);
                break;
            default:
                qebVar.dismiss();
                qy6.d0(qebVar.a).i2(qebVar.getContext(), qebVar.I1, 1, qebVar.B1, false, false);
                break;
        }
    }
}
