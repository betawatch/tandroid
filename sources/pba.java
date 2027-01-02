// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class pba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qba b;

    public /* synthetic */ pba(qba qbaVar, byte b) {
        this.a = b;
        this.b = qbaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qba qbaVar = this.b;
        switch (b) {
            case 0:
                if (qbaVar.x) {
                    qbaVar.d();
                    break;
                }
                break;
            default:
                qbaVar.invalidateSelf();
                break;
        }
    }
}
