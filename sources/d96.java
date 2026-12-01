// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i96 b;

    public /* synthetic */ d96(i96 i96Var, byte b) {
        this.a = b;
        this.b = i96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                i96Var.b();
                break;
            default:
                i96Var.c();
                break;
        }
    }
}
