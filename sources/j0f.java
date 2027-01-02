// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j0f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0f b;

    public /* synthetic */ j0f(p0f p0fVar, byte b) {
        this.a = b;
        this.b = p0fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p0f p0fVar = this.b;
        switch (b) {
            case 0:
                p0fVar.b(false);
                break;
            case 1:
                p0fVar.c();
                break;
            default:
                p0fVar.b(false);
                break;
        }
    }
}
