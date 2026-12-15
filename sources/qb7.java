// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zb7 b;

    public /* synthetic */ qb7(zb7 zb7Var, byte b) {
        this.a = b;
        this.b = zb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zb7 zb7Var = this.b;
        switch (b) {
            case 0:
                boolean z = zb7Var.d0.d.r;
                cv cvVar = zb7Var.f;
                if (!z) {
                    cvVar.C0(cvVar.computeVerticalScrollRange() - (cvVar.computeVerticalScrollExtent() + cvVar.computeVerticalScrollOffset()), uv7.Y3, cd2.V);
                    break;
                } else {
                    cvVar.C0(-cvVar.computeVerticalScrollOffset(), uv7.Y3, cd2.V);
                    break;
                }
            default:
                zb7Var.g(true, false);
                break;
        }
    }
}
