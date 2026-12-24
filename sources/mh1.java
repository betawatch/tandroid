// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh1 b;

    public /* synthetic */ mh1(nh1 nh1Var, byte b) {
        this.a = b;
        this.b = nh1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nh1 nh1Var = this.b;
        switch (b) {
            case 0:
                e71 e71Var = nh1Var.a;
                if (e71Var != null) {
                    e71Var.d.requestFocus();
                    cn.I3(nh1Var.a.d);
                    break;
                }
                break;
            default:
                nh1Var.g0();
                break;
        }
    }
}
