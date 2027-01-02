// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sd b;

    public /* synthetic */ rd(sd sdVar, byte b) {
        this.a = b;
        this.b = sdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sd sdVar = this.b;
        switch (b) {
            case 0:
                sdVar.invalidateSelf();
                break;
            case 1:
            default:
                sdVar.a();
                break;
        }
    }
}
