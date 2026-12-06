// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class qyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ryc b;

    public /* synthetic */ qyc(ryc rycVar, byte b) {
        this.a = b;
        this.b = rycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ryc rycVar = this.b;
        switch (b) {
            case 0:
                ul.e3(new qyc(rycVar, (byte) 1));
                break;
            default:
                rycVar.a();
                break;
        }
    }
}
