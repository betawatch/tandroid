// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uxa b;

    public /* synthetic */ sxa(uxa uxaVar, byte b) {
        this.a = b;
        this.b = uxaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        uxa uxaVar = this.b;
        switch (b) {
            case 0:
                uxaVar.post(new sxa(uxaVar, b2));
                break;
            default:
                uxaVar.f0.N0 = true;
                uxaVar.L.clear();
                uxaVar.M.clear();
                uxaVar.N.clear();
                uxaVar.invalidate();
                break;
        }
    }
}
