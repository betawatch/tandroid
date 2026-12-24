// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dya b;

    public /* synthetic */ bya(dya dyaVar, byte b) {
        this.a = b;
        this.b = dyaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        dya dyaVar = this.b;
        switch (b) {
            case 0:
                dyaVar.post(new bya(dyaVar, b2));
                break;
            default:
                dyaVar.f0.N0 = true;
                dyaVar.L.clear();
                dyaVar.M.clear();
                dyaVar.N.clear();
                dyaVar.invalidate();
                break;
        }
    }
}
