// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ udb b;

    public /* synthetic */ g98(udb udbVar, byte b) {
        this.a = b;
        this.b = udbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        udb udbVar = this.b;
        switch (b) {
            case 0:
                udbVar.dismiss();
                break;
            case 1:
                udbVar.dismiss();
                break;
            default:
                udbVar.onBackPressed();
                break;
        }
    }
}
