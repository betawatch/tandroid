// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fue implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hue b;
    public final /* synthetic */ gue c;

    public /* synthetic */ fue(hue hueVar, gue gueVar, byte b) {
        this.a = b;
        this.b = hueVar;
        this.c = gueVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gue gueVar = this.c;
        hue hueVar = this.b;
        switch (b) {
            case 0:
                hueVar.a(gueVar);
                break;
            case 1:
                hueVar.a(gueVar);
                break;
            default:
                hueVar.a(gueVar);
                break;
        }
    }
}
