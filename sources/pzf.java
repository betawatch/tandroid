// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class pzf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qzf b;

    public /* synthetic */ pzf(qzf qzfVar, byte b) {
        this.a = b;
        this.b = qzfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qzf qzfVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new pzf(qzfVar, (byte) 1));
                break;
            default:
                qzfVar.a();
                break;
        }
    }
}
