// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j1b b;
    public final /* synthetic */ int c;

    public /* synthetic */ i1b(j1b j1bVar, int i, byte b) {
        this.a = b;
        this.b = j1bVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        j1b j1bVar = this.b;
        switch (b) {
            case 0:
                j1bVar.post(new i1b(j1bVar, i, b2));
                break;
            default:
                if (i == j1bVar.h) {
                    j1bVar.f = false;
                    j1bVar.d = true;
                    j1bVar.b();
                    break;
                }
                break;
        }
    }
}
