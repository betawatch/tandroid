// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s4c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j5c b;

    public /* synthetic */ s4c(j5c j5cVar, byte b) {
        this.a = b;
        this.b = j5cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j5c j5cVar = this.b;
        switch (b) {
            case 0:
                if (j5cVar.i()) {
                    j5cVar.j();
                    break;
                }
                break;
            default:
                z4c z4cVar = j5cVar.K;
                z4cVar.C1(true);
                x4c x4cVar = j5cVar.y;
                x4cVar.C1(true);
                j5cVar.N.a(true, true);
                hl.W3(x4cVar);
                hl.W3(z4cVar);
                break;
        }
    }
}
