// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nta b;
    public final /* synthetic */ int c;

    public /* synthetic */ mta(nta ntaVar, int i, byte b) {
        this.a = b;
        this.b = ntaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        nta ntaVar = this.b;
        switch (b) {
            case 0:
                ntaVar.post(new mta(ntaVar, i, b2));
                break;
            default:
                if (i == ntaVar.h) {
                    ntaVar.f = false;
                    ntaVar.d = true;
                    ntaVar.b();
                    break;
                }
                break;
        }
    }
}
