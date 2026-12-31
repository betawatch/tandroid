// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hy0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yoa b;

    public /* synthetic */ hy0(yoa yoaVar, byte b) {
        this.a = b;
        this.b = yoaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yoa yoaVar = this.b;
        switch (b) {
            case 0:
                yoaVar.a(true);
                break;
            case 1:
                yoaVar.a(true);
                break;
            case 2:
                yoaVar.a(true);
                break;
            case 3:
                if (!yoaVar.L && yoaVar.c0) {
                    yoaVar.e();
                    break;
                }
                break;
            default:
                yoaVar.a(true);
                break;
        }
    }
}
