// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj9 b;

    public /* synthetic */ gj9(jj9 jj9Var, byte b) {
        this.a = b;
        this.b = jj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jj9 jj9Var = this.b;
        switch (b) {
            case 0:
                int i = jj9Var.a;
                kj9 kj9Var = jj9Var.w;
                if (i != 0) {
                    kj9Var.onBackPressed();
                    break;
                } else {
                    kj9Var.dismiss();
                    break;
                }
            default:
                am.H3(jj9Var.n.d);
                break;
        }
    }
}
