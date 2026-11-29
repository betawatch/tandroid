// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lz4 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ jz4(lz4 lz4Var, boolean z, byte b) {
        this.a = b;
        this.b = lz4Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        lz4 lz4Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    lz4Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    lz4Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
