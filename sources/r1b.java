// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ d25 c;

    public /* synthetic */ r1b(v4b v4bVar, d25 d25Var, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = d25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d25 d25Var = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                if (d25Var != null) {
                    d25Var.dismiss();
                    v4bVar.M0 = true;
                }
                v4bVar.dismiss();
                break;
            default:
                if (d25Var != null) {
                    d25Var.dismiss();
                    v4bVar.M0 = true;
                }
                v4bVar.dismiss();
                break;
        }
    }
}
