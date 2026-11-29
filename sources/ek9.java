// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ek9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hl9 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ ek9(hl9 hl9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = hl9Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.W1(this.c, this.d);
                break;
            default:
                this.b.i4(this.c, this.d);
                break;
        }
    }
}
