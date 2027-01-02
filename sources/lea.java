// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yga b;
    public final /* synthetic */ int c;

    public /* synthetic */ lea(yga ygaVar, int i, byte b) {
        this.a = b;
        this.b = ygaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yga ygaVar = this.b;
        switch (b) {
            case 0:
                ygaVar.b1(i, ygaVar.c1, ygaVar.k1);
                break;
            case 1:
                ygaVar.u1(i, false);
                break;
            case 2:
                ygaVar.v1(i);
                break;
            case 3:
                ygaVar.c1(i, ygaVar.c1, ygaVar.k1);
                break;
            default:
                ygaVar.v1(i);
                break;
        }
    }
}
