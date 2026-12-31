// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class g5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h5a b;

    public /* synthetic */ g5a(h5a h5aVar, byte b) {
        this.a = b;
        this.b = h5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h5a h5aVar = this.b;
        switch (b) {
            case 0:
                h5aVar.dismiss();
                break;
            default:
                h5aVar.b();
                break;
        }
    }
}
