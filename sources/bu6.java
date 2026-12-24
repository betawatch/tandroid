// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ bu6(iu6 iu6Var, int i, byte b) {
        this.a = b;
        this.b = iu6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        iu6 iu6Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new bu6(iu6Var, i, (byte) 1));
                break;
            case 1:
                iu6Var.z(i);
                break;
            default:
                iu6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
