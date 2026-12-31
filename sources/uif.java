// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class uif implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ajf b;

    public /* synthetic */ uif(ajf ajfVar, byte b) {
        this.a = b;
        this.b = ajfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ajf ajfVar = this.b;
        switch (b) {
            case 0:
                ajfVar.S1.O(true);
                break;
            default:
                ajfVar.S1.O(false);
                break;
        }
    }
}
