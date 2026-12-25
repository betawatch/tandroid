// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class bc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc8 b;
    public final /* synthetic */ r6a c;

    public /* synthetic */ bc8(xc8 xc8Var, r6a r6aVar, byte b) {
        this.a = b;
        this.b = xc8Var;
        this.c = r6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r6a r6aVar = this.c;
        xc8 xc8Var = this.b;
        switch (b) {
            case 0:
                xc8Var.x0(r6aVar, true);
                break;
            default:
                xc8Var.v0(r6aVar);
                break;
        }
    }
}
