// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class s4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6a b;
    public final /* synthetic */ k8d c;

    public /* synthetic */ s4a(u6a u6aVar, k8d k8dVar, byte b) {
        this.a = b;
        this.b = u6aVar;
        this.c = k8dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k8d k8dVar = this.c;
        u6a u6aVar = this.b;
        switch (b) {
            case 0:
                u6aVar.getMessagesController().d4(k8dVar, false);
                break;
            default:
                u6aVar.getMessagesController().d4(k8dVar, false);
                break;
        }
    }
}
