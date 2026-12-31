// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class idb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ neb b;

    public /* synthetic */ idb(neb nebVar, byte b) {
        this.a = b;
        this.b = nebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        neb nebVar = this.b;
        switch (b) {
            case 0:
                nebVar.j0(false);
                nebVar.i2 = null;
                break;
            default:
                nebVar.T();
                break;
        }
    }
}
