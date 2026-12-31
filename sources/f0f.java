// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class f0f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l0f b;

    public /* synthetic */ f0f(l0f l0fVar, byte b) {
        this.a = b;
        this.b = l0fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l0f l0fVar = this.b;
        switch (b) {
            case 0:
                l0fVar.b(false);
                break;
            case 1:
                l0fVar.c();
                break;
            default:
                l0fVar.b(false);
                break;
        }
    }
}
