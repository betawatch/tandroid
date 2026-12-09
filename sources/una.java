// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class una implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kra b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ una(kra kraVar, boolean z, byte b) {
        this.a = b;
        this.b = kraVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        kra kraVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    kraVar.p0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    kraVar.t0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
