// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class eaf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qjf b;
    public final /* synthetic */ String c;

    public /* synthetic */ eaf(qjf qjfVar, String str, byte b) {
        this.a = b;
        this.b = qjfVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        qjf qjfVar = this.b;
        switch (b) {
            case 0:
                qjfVar.a(str, Boolean.FALSE);
                break;
            case 1:
                qjfVar.a(null, str);
                break;
            case 2:
                qjfVar.a(null, str);
                break;
            default:
                qjfVar.a(null, str);
                break;
        }
    }
}
