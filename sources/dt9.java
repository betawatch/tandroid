// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ft9 b;

    public /* synthetic */ dt9(ft9 ft9Var, byte b) {
        this.a = b;
        this.b = ft9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ft9 ft9Var = this.b;
        switch (b) {
            case 0:
                int i = ft9Var.a;
                gt9 gt9Var = ft9Var.w;
                if (i != 0) {
                    gt9Var.onBackPressed();
                    break;
                } else {
                    gt9Var.dismiss();
                    break;
                }
            default:
                cn.I3(ft9Var.n.d);
                break;
        }
    }
}
