// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uqa b;

    public /* synthetic */ nx0(uqa uqaVar, byte b) {
        this.a = b;
        this.b = uqaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uqa uqaVar = this.b;
        switch (b) {
            case 0:
                uqaVar.a(true);
                break;
            case 1:
                uqaVar.a(true);
                break;
            case 2:
                if (!uqaVar.I && uqaVar.W) {
                    uqaVar.c();
                    break;
                }
                break;
            default:
                uqaVar.a(true);
                break;
        }
    }
}
