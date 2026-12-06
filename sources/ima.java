// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ima implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kma b;

    public /* synthetic */ ima(kma kmaVar, byte b) {
        this.a = b;
        this.b = kmaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        kma kmaVar = this.b;
        switch (b) {
            case 0:
                kmaVar.post(new ima(kmaVar, b2));
                break;
            default:
                kmaVar.c0.N0 = true;
                kmaVar.I.clear();
                kmaVar.J.clear();
                kmaVar.K.clear();
                kmaVar.invalidate();
                break;
        }
    }
}
