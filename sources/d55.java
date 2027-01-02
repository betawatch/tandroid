// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class d55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qjf b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ d55(qjf qjfVar, Exception exc, byte b) {
        this.a = b;
        this.b = qjfVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        qjf qjfVar = this.b;
        switch (b) {
            case 0:
                qjfVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                qjfVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                qjfVar.a(null, exc.getMessage());
                break;
            default:
                qjfVar.a(null, exc.getMessage());
                break;
        }
    }
}
