// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class p8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8b b;

    public /* synthetic */ p8b(s8b s8bVar, byte b) {
        this.a = b;
        this.b = s8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s8b s8bVar = this.b;
        switch (b) {
            case 0:
                s8bVar.e();
                break;
            default:
                s8bVar.b();
                break;
        }
    }
}
