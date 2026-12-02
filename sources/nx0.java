// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
