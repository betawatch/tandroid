// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w3a b;

    public /* synthetic */ v3a(w3a w3aVar, byte b) {
        this.a = b;
        this.b = w3aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w3a w3aVar = this.b;
        switch (b) {
            case 0:
                w3aVar.dismiss();
                break;
            default:
                w3aVar.b();
                break;
        }
    }
}
