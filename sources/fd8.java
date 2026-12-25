// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd8 b;
    public final /* synthetic */ tz c;

    public /* synthetic */ fd8(hd8 hd8Var, tz tzVar, byte b) {
        this.a = b;
        this.b = hd8Var;
        this.c = tzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tz tzVar = this.c;
        hd8 hd8Var = this.b;
        switch (b) {
            case 0:
                hd8Var.p(tzVar, true);
                break;
            default:
                hd8Var.f.f(new fd8(hd8Var, tzVar, (byte) 0));
                break;
        }
    }
}
