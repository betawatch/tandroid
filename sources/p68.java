// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l78 b;
    public final /* synthetic */ k0a c;

    public /* synthetic */ p68(l78 l78Var, k0a k0aVar, byte b) {
        this.a = b;
        this.b = l78Var;
        this.c = k0aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k0a k0aVar = this.c;
        l78 l78Var = this.b;
        switch (b) {
            case 0:
                l78Var.x0(k0aVar, true);
                break;
            default:
                l78Var.v0(k0aVar);
                break;
        }
    }
}
