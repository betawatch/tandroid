// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s9b b;

    public /* synthetic */ p9b(s9b s9bVar, byte b) {
        this.a = b;
        this.b = s9bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s9b s9bVar = this.b;
        switch (b) {
            case 0:
                s9bVar.u = false;
                s9bVar.w = true;
                lq7.f(s9bVar.c).k(lq7.A5, s9bVar, Boolean.FALSE);
                break;
            case 1:
                s9bVar.z = false;
                break;
            case 2:
                s9bVar.k.clear();
                s9bVar.d(true);
                break;
            default:
                lq7.f(s9bVar.c).k(lq7.A5, s9bVar);
                break;
        }
    }
}
