// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m4d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n4d b;

    public /* synthetic */ m4d(n4d n4dVar, byte b) {
        this.a = b;
        this.b = n4dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n4d n4dVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new m4d(n4dVar, (byte) 1));
                break;
            default:
                n4dVar.a();
                break;
        }
    }
}
