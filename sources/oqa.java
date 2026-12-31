// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class oqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qqa b;

    public /* synthetic */ oqa(qqa qqaVar, byte b) {
        this.a = b;
        this.b = qqaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qqa qqaVar = this.b;
        switch (b) {
            case 0:
                qqaVar.a1 = false;
                if (!qqaVar.X0 && qqaVar.Y0) {
                    qqaVar.y(true);
                    break;
                }
                break;
            case 1:
                qqaVar.a1 = false;
                break;
            case 2:
                qqaVar.X0 = false;
                if (!qqaVar.a1 && qqaVar.Y0) {
                    qqaVar.y(true);
                    break;
                }
                break;
            default:
                qqaVar.X0 = false;
                break;
        }
    }
}
