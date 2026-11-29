// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ arb b;

    public /* synthetic */ jm4(arb arbVar, byte b) {
        this.a = b;
        this.b = arbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        arb arbVar = this.b;
        switch (b) {
            case 0:
                op7.e().k(op7.w4, arbVar, Boolean.TRUE, null, -1);
                break;
            default:
                arbVar.r();
                break;
        }
    }
}
