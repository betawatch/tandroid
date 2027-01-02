// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class u4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6a b;
    public final /* synthetic */ k8d c;
    public final /* synthetic */ a9c d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ u4a(u6a u6aVar, k8d k8dVar, a9c a9cVar, boolean z, byte b) {
        this.a = b;
        this.b = u6aVar;
        this.c = k8dVar;
        this.d = a9cVar;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        a9c a9cVar = this.d;
        k8d k8dVar = this.c;
        u6a u6aVar = this.b;
        switch (b) {
            case 0:
                u6aVar.getMessagesController().d4(k8dVar, false);
                pm.h3(new d5a(u6aVar, a9cVar, z, (byte) 0));
                break;
            default:
                u6aVar.getMessagesController().d4(k8dVar, false);
                pm.h3(new d5a(u6aVar, a9cVar, z, (byte) 1));
                break;
        }
    }
}
