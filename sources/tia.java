// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ via b;

    public /* synthetic */ tia(via viaVar, byte b) {
        this.a = b;
        this.b = viaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        via viaVar = this.b;
        switch (b) {
            case 0:
                viaVar.post(new tia(viaVar, b2));
                break;
            default:
                viaVar.c0.N0 = true;
                viaVar.I.clear();
                viaVar.J.clear();
                viaVar.K.clear();
                viaVar.invalidate();
                break;
        }
    }
}
