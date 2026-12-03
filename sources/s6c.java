// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s6c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j7c b;

    public /* synthetic */ s6c(j7c j7cVar, byte b) {
        this.a = b;
        this.b = j7cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j7c j7cVar = this.b;
        switch (b) {
            case 0:
                if (j7cVar.i()) {
                    j7cVar.j();
                    break;
                }
                break;
            default:
                z6c z6cVar = j7cVar.K;
                z6cVar.G1(true);
                x6c x6cVar = j7cVar.y;
                x6cVar.G1(true);
                j7cVar.N.a(true, true);
                ol.W3(x6cVar);
                ol.W3(z6cVar);
                break;
        }
    }
}
