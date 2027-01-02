// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class u0g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x0g b;

    public /* synthetic */ u0g(x0g x0gVar, byte b) {
        this.a = b;
        this.b = x0gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x0g x0gVar = this.b;
        switch (b) {
            case 0:
                x0gVar.i();
                break;
            default:
                Runnable runnable = x0gVar.g0;
                x0gVar.g0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
