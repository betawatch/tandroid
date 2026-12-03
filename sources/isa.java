// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class isa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ psa b;

    public /* synthetic */ isa(psa psaVar, byte b) {
        this.a = b;
        this.b = psaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        psa psaVar = this.b;
        switch (b) {
            case 0:
                psaVar.F();
                break;
            default:
                psaVar.X();
                break;
        }
    }
}
