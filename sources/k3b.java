// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class k3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n3b b;

    public /* synthetic */ k3b(n3b n3bVar, byte b) {
        this.a = b;
        this.b = n3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n3b n3bVar = this.b;
        switch (b) {
            case 0:
                n3bVar.e();
                break;
            default:
                n3bVar.b();
                break;
        }
    }
}
