// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z9b b;

    public /* synthetic */ c9b(z9b z9bVar, byte b) {
        this.a = b;
        this.b = z9bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z9b z9bVar = this.b;
        switch (b) {
            case 0:
                z9bVar.s = true;
                z9bVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                z9bVar.R = false;
                z9bVar.S = null;
                break;
        }
    }
}
