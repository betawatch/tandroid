// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h1d b;

    public /* synthetic */ g1d(h1d h1dVar, byte b) {
        this.a = b;
        this.b = h1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h1d h1dVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new g1d(h1dVar, (byte) 1));
                break;
            default:
                h1dVar.a();
                break;
        }
    }
}
