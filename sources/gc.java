// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hc b;

    public /* synthetic */ gc(hc hcVar, byte b) {
        this.a = b;
        this.b = hcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hc hcVar = this.b;
        switch (b) {
            case 0:
                hcVar.invalidateSelf();
                break;
            case 1:
            default:
                hcVar.a();
                break;
        }
    }
}
