// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class sla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ula b;

    public /* synthetic */ sla(ula ulaVar, byte b) {
        this.a = b;
        this.b = ulaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ula ulaVar = this.b;
        switch (b) {
            case 0:
                ulaVar.a1 = false;
                if (!ulaVar.X0 && ulaVar.Y0) {
                    ulaVar.y(true);
                    break;
                }
                break;
            case 1:
                ulaVar.a1 = false;
                break;
            case 2:
                ulaVar.X0 = false;
                if (!ulaVar.a1 && ulaVar.Y0) {
                    ulaVar.y(true);
                    break;
                }
                break;
            default:
                ulaVar.X0 = false;
                break;
        }
    }
}
