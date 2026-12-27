// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nrd b;

    public /* synthetic */ ut4(nrd nrdVar, byte b) {
        this.a = b;
        this.b = nrdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nrd nrdVar = this.b;
        switch (b) {
            case 0:
                e38.e().k(e38.C4, nrdVar, Boolean.TRUE, null, -1);
                break;
            default:
                nrdVar.r();
                break;
        }
    }
}
