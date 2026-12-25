// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class r5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f6a b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ r5a(f6a f6aVar, Exception exc, byte b) {
        this.a = b;
        this.b = f6aVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        f6a f6aVar = this.b;
        switch (b) {
            case 0:
                f6aVar.l(exc);
                break;
            case 1:
                f6aVar.l(exc);
                break;
            case 2:
                f6aVar.l(exc);
                break;
            default:
                f6aVar.l(exc);
                break;
        }
    }
}
