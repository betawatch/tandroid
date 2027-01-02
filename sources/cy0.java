// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cy0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bka b;

    public /* synthetic */ cy0(bka bkaVar, byte b) {
        this.a = b;
        this.b = bkaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bka bkaVar = this.b;
        switch (b) {
            case 0:
                bkaVar.a(true);
                break;
            case 1:
                bkaVar.a(true);
                break;
            case 2:
                bkaVar.a(true);
                break;
            case 3:
                if (!bkaVar.L && bkaVar.c0) {
                    bkaVar.e();
                    break;
                }
                break;
            default:
                bkaVar.a(true);
                break;
        }
    }
}
