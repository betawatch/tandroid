// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r0d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v0d b;

    public /* synthetic */ r0d(v0d v0dVar, byte b) {
        this.a = b;
        this.b = v0dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v0d v0dVar = this.b;
        switch (b) {
            case 0:
                v0dVar.i();
                break;
            default:
                Runnable runnable = v0dVar.d0;
                v0dVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
