// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ca6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ja6 b;

    public /* synthetic */ ca6(ja6 ja6Var, byte b) {
        this.a = b;
        this.b = ja6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ja6 ja6Var = this.b;
        switch (b) {
            case 0:
                q11.u(ja6Var.getParentActivity(), fg6.M0(2131745829, null));
                break;
            case 1:
                ja6Var.r.d.requestFocus();
                ul.G3(ja6Var.r.d);
                break;
            default:
                ja6Var.r.d.clearFocus();
                ul.v1(ja6Var.r.d);
                break;
        }
    }
}
