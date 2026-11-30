// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class sm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm4 b;

    public /* synthetic */ sm4(zm4 zm4Var, byte b) {
        this.a = b;
        this.b = zm4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zm4 zm4Var = this.b;
        switch (b) {
            case 0:
                zm4Var.t();
                if (zm4Var.b.i()) {
                    hl.e3(this, 500L);
                    break;
                }
                break;
            default:
                if (!zm4Var.b.G()) {
                    zm4Var.x = false;
                    zm4Var.q(false);
                    zm4Var.z = false;
                    break;
                } else {
                    hl.e3(this, 1500L);
                    break;
                }
        }
    }
}
