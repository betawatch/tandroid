// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ht9 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ gs9(ht9 ht9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ht9Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.c2(this.c, this.d);
                break;
            default:
                this.b.o4(this.c, this.d);
                break;
        }
    }
}
