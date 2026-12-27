// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kge implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sge b;

    public /* synthetic */ kge(sge sgeVar, byte b) {
        this.a = b;
        this.b = sgeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sge sgeVar = this.b;
        switch (b) {
            case 0:
                sgeVar.S1.O(true);
                break;
            default:
                sgeVar.S1.O(false);
                break;
        }
    }
}
