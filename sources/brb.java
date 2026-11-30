// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class brb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ drb b;
    public final /* synthetic */ crb c;

    public /* synthetic */ brb(drb drbVar, crb crbVar, byte b) {
        this.a = b;
        this.b = drbVar;
        this.c = crbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        crb crbVar = this.c;
        drb drbVar = this.b;
        switch (b) {
            case 0:
                drbVar.a(crbVar);
                break;
            case 1:
                drbVar.a(crbVar);
                break;
            default:
                drbVar.a(crbVar);
                break;
        }
    }
}
