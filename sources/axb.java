// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class axb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ixb b;

    public /* synthetic */ axb(ixb ixbVar, byte b) {
        this.a = b;
        this.b = ixbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ixb ixbVar = this.b;
        switch (b) {
            case 0:
                ixbVar.b(false);
                break;
            case 1:
                ixbVar.c();
                break;
            default:
                ixbVar.b(false);
                break;
        }
    }
}
